package com.kravchenko.apps.domain.network.api

import com.kravchenko.apps.domain.model.cart.Cart

interface ProductApi {
    suspend fun sendOrder(cart: Cart)
}