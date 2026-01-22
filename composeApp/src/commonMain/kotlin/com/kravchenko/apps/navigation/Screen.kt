package com.kravchenko.apps.navigation

sealed class Screen {
    object ProductList : Screen()
    data class ProductConfig(val productId: String) : Screen()
    object Cart : Screen()
}