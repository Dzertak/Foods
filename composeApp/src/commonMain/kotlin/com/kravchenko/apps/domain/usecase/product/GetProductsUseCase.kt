package com.kravchenko.apps.domain.usecase.product

import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.repository.ProductRepository
import com.kravchenko.apps.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Flow<Resource<List<Product>>> =
        repository.getProducts()
}