package com.kravchenko.apps.ui

import com.kravchenko.apps.domain.model.product.OptionItem
import com.kravchenko.apps.domain.model.product.Product

sealed interface MainIntent {
    object LoadProducts : MainIntent
    data class OpenProductConfig(val productId: String) : MainIntent
    object OpenCart : MainIntent
    object BackToProductList : MainIntent

    object OpenProductList : MainIntent
    data class AddProductToCart(val product: Product) : MainIntent



}