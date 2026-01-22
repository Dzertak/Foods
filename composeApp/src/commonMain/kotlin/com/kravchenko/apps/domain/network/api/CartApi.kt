package ui.theme.com.kravchenko.apps.domain.network.api

import com.kravchenko.apps.domain.model.cart.CartItem
import kotlinx.coroutines.flow.Flow
import ui.theme.com.kravchenko.apps.data.dto.CartItemDto
import ui.theme.com.kravchenko.apps.data.network.response.CheckoutResponseDto

interface CartApi {
    suspend fun checkout(items: List<CartItemDto>): CheckoutResponseDto
}
