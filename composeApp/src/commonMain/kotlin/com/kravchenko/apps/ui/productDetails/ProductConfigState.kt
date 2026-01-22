package com.kravchenko.apps.ui.productDetails

import com.kravchenko.apps.domain.model.product.ConfigurableProduct
import com.kravchenko.apps.domain.model.product.OptionItem
import com.kravchenko.apps.domain.model.product.Product

data class ProductConfigState(
    val product: ConfigurableProduct,
    val selectedOptions: Map<String, OptionItem> = emptyMap(),
    val selectedMultiple: Map<String, Set<OptionItem>> = emptyMap(),
    val selectedDrink: OptionItem? = null,
    val isMenu: Boolean = false,
    val totalPrice: Double = product.price,
    val validationError: String? = null
)

