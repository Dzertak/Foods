package com.kravchenko.apps.data.repository

import com.kravchenko.apps.domain.model.cart.Cart
import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.repository.CartRepository
import com.kravchenko.apps.domain.utils.Resource
import io.ktor.client.HttpClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import ui.theme.com.kravchenko.apps.data.mapper.toDto
import ui.theme.com.kravchenko.apps.domain.network.api.CartApi

class CartRepositoryImpl(
    private val cartApi: CartApi
) : CartRepository {

    private val _cart = MutableStateFlow(Cart(emptyList()))
    override val cartFlow: StateFlow<Cart> = _cart

    override suspend fun addItem(item: CartItem) {
        _cart.update { current ->
            current.copy(
                items = current.items + item
            )
        }
    }

    override suspend fun clear() {
        _cart.value = Cart(emptyList())
    }

    override suspend fun removeItem(itemId: String) {
        _cart.update { current ->
            current.copy(
                items = current.items.filterNot { it.id == itemId }
            )
        }
    }

    override suspend fun checkout(
        items: List<CartItem>
    ): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading)
        try {
            cartApi.checkout(items.map { it.toDto() })
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e))
        }
    }
}
