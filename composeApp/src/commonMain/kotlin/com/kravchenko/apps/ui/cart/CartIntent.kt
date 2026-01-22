package com.kravchenko.apps.ui.cart

import com.kravchenko.apps.domain.model.cart.CartItem

sealed class CartIntent {
    data class RemoveItem(val itemId: String) : CartIntent()
    data class OpenItemConfig(val itemId: String) : CartIntent()
    object Checkout : CartIntent()
}
