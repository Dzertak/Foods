package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.Serializable

@Serializable
sealed class Product {
    abstract val id: String
    abstract val name: String
    abstract val price: Double
    abstract val imageUrl: String
    abstract val description: String
    val hasConfig: Boolean
        get() = this is ConfigurableProduct
}
