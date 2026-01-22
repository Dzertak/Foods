package com.kravchenko.apps.domain.repository

import com.kravchenko.apps.domain.model.cart.Cart
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProducts(): Flow<Resource<List<Product>>>

    suspend fun getProduct(id: String): Product

    suspend fun sendOrder(cart: Cart)
}