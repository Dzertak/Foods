package com.kravchenko.apps.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.model.product.ConfigurableProduct
import com.kravchenko.apps.domain.model.product.OptionItem
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.repository.CartRepository
import com.kravchenko.apps.domain.usecase.product.AddProductToCartUseCase
import com.kravchenko.apps.domain.usecase.product.GetProductsUseCase
import com.kravchenko.apps.domain.utils.Resource
import com.kravchenko.apps.navigation.Screen
import com.kravchenko.apps.ui.cart.CartIntent
import com.kravchenko.apps.ui.productDetails.ProductConfigState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ui.theme.com.kravchenko.apps.domain.usecase.cart.CheckoutCartUseCase
import ui.theme.com.kravchenko.apps.domain.usecase.cart.GetCartItemsUseCase
import ui.theme.com.kravchenko.apps.domain.usecase.cart.RemoveCartItemUseCase
import ui.theme.com.kravchenko.apps.ui.productDetails.ProductConfigIntent

class MainViewModel(
    private val getProducts: GetProductsUseCase,
    private val addToCart: AddProductToCartUseCase,
    private val removeCartItem: RemoveCartItemUseCase,
    private val getCartItems: GetCartItemsUseCase,
    private val checkoutUseCase: CheckoutCartUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state

    private val _event = MutableSharedFlow<UiEvent>()
    val event = _event.asSharedFlow()

    init {
        observeCartItems()
        loadProducts()
    }

    // ===============================
    // Main intents
    // ===============================
    fun handleMainIntent(intent: MainIntent) {
        when (intent) {

            MainIntent.LoadProducts ->
                loadProducts()

            is MainIntent.OpenProductConfig -> {
                val product = (state.value.products as? Resource.Success)
                    ?.data
                    ?.firstOrNull { it.id == intent.productId } ?: return

                if (product is ConfigurableProduct) {
                    openProductConfig(product.id)
                } else {
                    addSimpleProductToCart(product)
                }
            }

            MainIntent.OpenCart ->
                navigate(Screen.Cart)
            MainIntent.OpenProductList -> navigate(Screen.ProductList)
            MainIntent.BackToProductList ->
                backToProductList()

            is MainIntent.AddProductToCart -> {
                addSimpleProductToCart(intent.product)
            }
        }
    }

    // ===============================
    // Product config intents
    // ===============================
    fun handleProductConfigIntent(intent: ProductConfigIntent) {
        val current = _state.value.configState ?: return

        when (intent) {
            is ProductConfigIntent.ToggleMenu -> {
                val newIsMenu = !current.isMenu
                val selectedDrink = if (!newIsMenu) null else current.selectedDrink

                recalculate(current, current.selectedOptions, current.selectedMultiple, newIsMenu, selectedDrink)
            }

            is ProductConfigIntent.SelectDrink -> {
                recalculate(current, current.selectedOptions, current.selectedMultiple, current.isMenu, intent.drink)
            }

            is ProductConfigIntent.SelectSingleOption -> {
                val updatedSingles = current.selectedOptions + (intent.optionTitle to intent.item)
                recalculate(current, updatedSingles, current.selectedMultiple, current.isMenu, current.selectedDrink)
            }

            is ProductConfigIntent.ToggleMultipleOption -> {
                val selectedSet = current.selectedMultiple[intent.optionTitle]?.toMutableSet() ?: mutableSetOf()
                if (selectedSet.contains(intent.item)) selectedSet.remove(intent.item) else selectedSet.add(intent.item)
                val updatedMultiples = current.selectedMultiple + (intent.optionTitle to selectedSet)
                recalculate(current, current.selectedOptions, updatedMultiples, current.isMenu, current.selectedDrink)
            }

            is ProductConfigIntent.SelectOrderType -> {
                val selectedDrink = if (!intent.isMenu) null else current.selectedDrink
                recalculate(current, current.selectedOptions, current.selectedMultiple, intent.isMenu, selectedDrink)
            }

            is ProductConfigIntent.AddToCart -> {
                addConfiguredProductToCart()
            }

            is ProductConfigIntent.Back -> {
                backToProductList()
            }

            else -> {}
        }
    }


    // ===============================
    // Loading
    // ===============================
    private fun loadProducts() {
        viewModelScope.launch {
            getProducts()
                .onEach { resource ->
                    _state.update { it.copy(products = resource) }
                }
                .launchIn(this)
        }
    }

    // ===============================
    // Navigation
    // ===============================
    private fun navigate(screen: Screen) {
        _state.update { it.copy(currentScreen = screen) }
    }

    private fun backToProductList() {
        _state.update {
            it.copy(
                currentScreen = Screen.ProductList,
                configState = null
            )
        }
    }

    // ===============================
    // Product config
    // ===============================
    private fun openProductConfig(productId: String) {
        val product = (state.value.products as? Resource.Success)
            ?.data
            ?.filterIsInstance<ConfigurableProduct>()
            ?.firstOrNull { it.id == productId }
            ?: return

        _state.update {
            it.copy(
                currentScreen = Screen.ProductConfig(productId),
                configState = ProductConfigState(product)
            )
        }
    }


    private fun recalculate(
        config: ProductConfigState,
        singles: Map<String, OptionItem>,
        multiples: Map<String, Set<OptionItem>>,
        isMenu: Boolean,
        selectedDrink: OptionItem? = null
    ) {
        val optionsPrice =
            singles.values.sumOf { it.priceDelta } +
                    multiples.values.flatten().sumOf { it.priceDelta } +
                    (selectedDrink?.priceDelta ?: 0.0)

        var total = config.product.price + optionsPrice
        if (isMenu) total *= 0.9

        val error = validateMenu(config.copy(selectedOptions = singles, selectedMultiple = multiples, isMenu = isMenu, selectedDrink = selectedDrink))

        _state.update {
            it.copy(
                configState = config.copy(
                    selectedOptions = singles,
                    selectedMultiple = multiples,
                    isMenu = isMenu,
                    selectedDrink = selectedDrink,
                    totalPrice = total,
                    validationError = error
                )
            )
        }
    }

    private fun addConfiguredProductToCart() {
        val config = state.value.configState ?: return

        viewModelScope.launch {
            val selectedItems =
                config.selectedOptions.values +
                        config.selectedMultiple.values.flatten()

            val cartItem = CartItem(
                productId = config.product.id,
                name = config.product.name,
                basePrice = config.product.price,
                imageUrl = config.product.imageUrl,
                selectedOptions = selectedItems,
                isMenu = config.isMenu,
                finalPrice = config.totalPrice
            )

            addToCart(cartItem)

            backToProductList()
        }
    }

    private fun addSimpleProductToCart(product: Product) {
        viewModelScope.launch {
            val cartItem = CartItem(
                productId = product.id,
                name = product.name,
                basePrice = product.price,
                imageUrl = product.imageUrl,
                selectedOptions = emptyList(),
                isMenu = false,
                finalPrice = product.price
            )
            addToCart(cartItem)
        }
    }


    // ===============================
    // Cart observing
    // ===============================
    private fun observeCartItems() {
        getCartItems()
            .onEach { items ->
                val updatedCart = _state.value.cart.copy(items = items)
                _state.update { it.copy(cart = updatedCart) }
            }
            .launchIn(viewModelScope)
    }

    fun handleCartIntent(intent: CartIntent) {
        when (intent) {

            is CartIntent.RemoveItem -> {
                viewModelScope.launch {
                    removeCartItem.invoke(intent.itemId)
                }
            }

            is CartIntent.OpenItemConfig -> {
                openCartItemConfig(intent.itemId)
            }

            CartIntent.Checkout -> {
                viewModelScope.launch {
                    val items = state.value.cart.items

                    checkoutUseCase(items).collect { result ->
                        when (result) {
                            is Resource.Loading -> {
                                _state.update { it.copy(isLoading = true) }
                            }

                            is Resource.Success -> {
                                _event.emit(UiEvent.ShowSuccessDialog)

                                _state.update {
                                    it.copy(
                                        cart = it.cart.copy(items = emptyList()),
                                        isLoading = false,
                                        currentScreen = Screen.ProductList
                                    )
                                }
                            }

                            is Resource.Error -> {
                                _state.update { it.copy(isLoading = false) }
                                _event.emit(
                                    UiEvent.ShowErrorDialog(
                                        result.throwable.message ?: "Unknown error"
                                    )
                                )
                            }
                        }
                    }
                }
            }

        }
    }

    private fun openCartItemConfig(itemId: String) {
        val cartItem = state.value.cart.items
            .firstOrNull { it.id == itemId }
            ?: return

        val product = (state.value.products as? Resource.Success)
            ?.data
            ?.firstOrNull { it.id == cartItem.productId }
                as? ConfigurableProduct
            ?: return

        val configState = ProductConfigState(
            product = product,
            totalPrice = cartItem.finalPrice
        )

        _state.update {
            it.copy(
                currentScreen = Screen.ProductConfig(product.id),
                configState = configState
            )
        }
    }

    sealed class UiEvent {
        object ShowSuccessDialog : UiEvent()
        data class ShowErrorDialog(val message: String) : UiEvent()
    }

    private fun validateMenu(config: ProductConfigState): String? {
        return if (config.isMenu && config.selectedDrink == null) {
            "Please select a drink to complete the menu"
        } else null
    }

    private fun toggleMenu() {
        val config = state.value.configState ?: return
        val newIsMenu = !config.isMenu

        // Сброс выбранного напитка при включении меню
        val selectedDrink = if (!newIsMenu) null else config.selectedDrink

        recalculate(config, config.selectedOptions, config.selectedMultiple, newIsMenu, selectedDrink)
    }

    private fun selectDrink(intent: ProductConfigIntent.SelectDrink) {
        val config = state.value.configState ?: return
        recalculate(config, config.selectedOptions, config.selectedMultiple, config.isMenu, intent.drink)
    }
}


