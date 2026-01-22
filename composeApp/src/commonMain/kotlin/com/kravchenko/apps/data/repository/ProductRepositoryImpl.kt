package com.kravchenko.apps.data.repository

import com.kravchenko.apps.domain.model.cart.Cart
import com.kravchenko.apps.domain.model.product.ConfigurableProduct
import com.kravchenko.apps.domain.model.product.OptionItem
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.model.product.SimpleProduct
import com.kravchenko.apps.domain.model.product.SingleChoiceOption
import com.kravchenko.apps.domain.network.api.ProductApi
import com.kravchenko.apps.domain.repository.ProductRepository
import com.kravchenko.apps.domain.utils.Resource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class ProductRepositoryImpl(
): ProductRepository {
    override suspend fun getProducts(): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading)
        delay(500)
        emit(
            Resource.Success(
                listOf(
                    SimpleProduct(
                        id = "cola",
                        name = "Coca Cola",
                        price = 2.5,
                        description = "Cold drink",
                        imageUrl = "https://via.placeholder.com/150"
                    ),
                    ConfigurableProduct(
                        id = "burger",
                        name = "Burger",
                        price = 5.0,
                        description = "Juicy beef burger",
                        imageUrl = "https://via.placeholder.com/150",
                        options = listOf(
                            SingleChoiceOption(
                                title = "Pan",
                                choices = listOf(
                                    OptionItem(id = "White", name = "white", priceDelta = 0.0),
                                    OptionItem(id = "Roasted", name = "Roasted", priceDelta = 1.5),
                                )
                            ),
                        )
                    )
                )
            )
        )
    }.catch {
        emit(Resource.Error(it))
    }

    override suspend fun getProduct(id: String): Product {
        TODO("Not yet implemented")
    }

    override suspend fun sendOrder(cart: Cart) {
        TODO("Not yet implemented")
    }
}