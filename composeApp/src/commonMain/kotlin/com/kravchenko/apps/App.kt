package com.kravchenko.apps

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kravchenko.apps.navigation.NavigationComponent
import com.kravchenko.apps.navigation.Screen
import com.kravchenko.apps.ui.MainIntent
import com.kravchenko.apps.ui.MainViewModel
import com.kravchenko.apps.ui.cart.CartScreen
import com.kravchenko.apps.ui.productList.ProductListScreen
import com.kravchenko.apps.ui.productDetails.ProductConfigScreen
import com.kravchenko.apps.ui.utils.ext.format
import org.koin.compose.koinInject
import ui.theme.FoodsTheme

@Composable
fun App() {
    FoodsTheme {
        val navigation = remember { NavigationComponent() }
        val mainViewModel: MainViewModel = koinInject()
        val uiState by mainViewModel.state.collectAsState()

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                when (uiState.currentScreen) {
                    Screen.ProductList -> ProductListScreen(
                        state = uiState,
                        onIntent = mainViewModel::handleMainIntent
                    )

                    is Screen.ProductConfig -> uiState.configState?.let {
                        ProductConfigScreen(
                            state = it,
                            onIntent = mainViewModel::handleProductConfigIntent
                        )
                    }

                    Screen.Cart -> CartScreen(
                        state = uiState,
                        onIntent = mainViewModel::handleCartIntent
                    )
                }
            }

            val cartTotal = uiState.cart.items.sumOf { it.finalPrice }

            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                NavigationBarItem(
                    selected = uiState.currentScreen is Screen.ProductList,
                    onClick = {
                        mainViewModel.handleMainIntent(MainIntent.OpenProductList)
                    },
                    icon = {},
                    label = { Text("Products") }
                )

                NavigationBarItem(
                    selected = uiState.currentScreen is Screen.Cart,
                    onClick = {
                        mainViewModel.handleMainIntent(MainIntent.OpenCart)
                    },
                    icon = {},
                    label = { Text("Cart (${cartTotal.format(2)}$)") }
                )
            }
        }
    }
}
