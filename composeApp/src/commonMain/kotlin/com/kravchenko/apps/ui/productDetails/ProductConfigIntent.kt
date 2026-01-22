package ui.theme.com.kravchenko.apps.ui.productDetails


import com.kravchenko.apps.domain.model.product.OptionItem

sealed class ProductConfigIntent {

    data class SelectSingleOption(
        val optionTitle: String,
        val item: OptionItem
    ) : ProductConfigIntent()

    data class ToggleMultipleOption(
        val optionTitle: String,
        val item: OptionItem
    ) : ProductConfigIntent()

    data class SelectOrderType(val isMenu: Boolean) : ProductConfigIntent()
    data class SelectDrink(val drink: OptionItem) : ProductConfigIntent()

    object AddToCart : ProductConfigIntent()
    object Back : ProductConfigIntent()

    object ToggleMenu : ProductConfigIntent()
}