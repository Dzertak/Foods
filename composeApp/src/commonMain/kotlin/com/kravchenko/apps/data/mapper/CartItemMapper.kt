package ui.theme.com.kravchenko.apps.data.mapper

import com.kravchenko.apps.domain.model.cart.CartItem
import ui.theme.com.kravchenko.apps.data.dto.CartItemDto

fun CartItem.toDto(): CartItemDto =
    CartItemDto(
        productId = productId,
        name = name,
        price = finalPrice,
        options = selectedOptions.map { it.name }
    )