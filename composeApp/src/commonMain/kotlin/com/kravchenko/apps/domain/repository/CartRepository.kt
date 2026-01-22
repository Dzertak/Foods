package com.kravchenko.apps.domain.repository

import com.kravchenko.apps.domain.model.cart.Cart
import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface CartRepository {
    val cartFlow: StateFlow<Cart>

    suspend fun addItem(item: CartItem)
    suspend fun clear()
    suspend fun removeItem(itemId: String)

    suspend fun checkout(items: List<CartItem>) : Flow<Resource<Unit>>
}