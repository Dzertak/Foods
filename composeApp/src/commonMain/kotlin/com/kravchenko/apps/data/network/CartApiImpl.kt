package ui.theme.com.kravchenko.apps.data.network

import com.kravchenko.apps.domain.model.cart.CartItem
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ui.theme.com.kravchenko.apps.data.dto.CartItemDto
import ui.theme.com.kravchenko.apps.data.network.response.CheckoutResponseDto
import ui.theme.com.kravchenko.apps.domain.network.api.CartApi

class CartApiImpl(
    private val client: HttpClient
) : CartApi {
    override suspend fun checkout(
        items: List<CartItemDto>
    ): CheckoutResponseDto {
        return try {
            client.post("/api/orders") {
                setBody(items)
            }.body<CheckoutResponseDto>()
        } catch (e: Exception) {
            // НИКОГДА не глотаем ошибку
            throw e
        }
    }

}