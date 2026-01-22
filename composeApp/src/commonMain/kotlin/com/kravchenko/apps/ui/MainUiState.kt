package com.kravchenko.apps.ui

import com.kravchenko.apps.domain.model.cart.Cart
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.utils.Resource
import com.kravchenko.apps.navigation.Screen
import com.kravchenko.apps.ui.productDetails.ProductConfigState

data class MainUiState(
    val products: Resource<List<Product>> = Resource.Loading,
    val cart: Cart = Cart(emptyList()),
    val currentScreen: Screen = Screen.ProductList,
    val configState: ProductConfigState? = null,
    val isLoading: Boolean = false
)