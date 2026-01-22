package com.kravchenko.apps.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class NavigationComponent {
    var currentScreen by mutableStateOf<Screen>(Screen.ProductList)
        private set

    fun navigate(screen: Screen) {
        currentScreen = screen
    }

    fun back() {
        currentScreen = Screen.ProductList
    }
}