package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.Serializable

@Serializable
sealed class ProductOption {
    abstract val title: String
}
