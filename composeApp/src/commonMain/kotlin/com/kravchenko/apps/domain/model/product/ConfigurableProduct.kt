package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("configurable")
data class ConfigurableProduct(
    override val id: String,
    override val name: String,
    override val price: Double,
    override val imageUrl: String,
    override val description: String,
    val options: List<ProductOption>,
) : Product()