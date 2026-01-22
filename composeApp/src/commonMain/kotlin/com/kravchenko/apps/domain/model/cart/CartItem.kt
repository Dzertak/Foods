package com.kravchenko.apps.domain.model.cart

import com.kravchenko.apps.domain.model.product.OptionItem
import com.kravchenko.apps.domain.model.product.Product
import kotlinx.serialization.Serializable
import kotlin.time.Clock

@Serializable
data class CartItem(
    val id: String = Clock.System.now().toEpochMilliseconds().toString(),
    val productId: String,
    val name: String,
    val basePrice: Double,
    val imageUrl: String,
    val selectedOptions: List<OptionItem>,
    val isMenu: Boolean,
    val finalPrice: Double
)
