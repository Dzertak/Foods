package com.kravchenko.apps.domain.usecase.product

import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.repository.CartRepository

class AddProductToCartUseCase(
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(item: CartItem) {
        cartRepository.addItem(item)
    }
}