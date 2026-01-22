package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.Serializable

@Serializable
data class OptionItem(
    val id: String,
    val name: String,
    val priceDelta: Double = 0.0
)
