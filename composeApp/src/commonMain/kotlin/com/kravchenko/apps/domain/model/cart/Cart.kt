package com.kravchenko.apps.domain.model.cart

import kotlinx.serialization.Serializable

@Serializable
data class Cart(
    val items: List<CartItem>
) {
    val totalPrice: Double
        get() = items.sumOf { it.finalPrice }
}
