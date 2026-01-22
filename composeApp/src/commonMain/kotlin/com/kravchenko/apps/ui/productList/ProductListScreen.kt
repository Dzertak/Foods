package com.kravchenko.apps.ui.productList

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kravchenko.apps.domain.model.product.ConfigurableProduct
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.utils.Resource
import com.kravchenko.apps.ui.MainIntent
import com.kravchenko.apps.ui.MainUiState
import kotlinx.coroutines.launch

@Composable
fun ProductListScreen(
    state: MainUiState,
    onIntent: (MainIntent) -> Unit
) {
    val flyingProductOffset = remember { Animatable(0f) }
    var showFlyingProduct by remember { mutableStateOf(false) }
    var flyingProductIcon by remember { mutableStateOf<@Composable (() -> Unit)?>(null) }

    val scope = rememberCoroutineScope()

    when (val result = state.products) {
        Resource.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }

        is Resource.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Something went wrong",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        is Resource.Success -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(result.data) { product ->
                    ProductItem(
                        product = product,
                        onClick = {
                            if (product is ConfigurableProduct) {
                                onIntent(MainIntent.OpenProductConfig(product.id))
                            } else {
                                onIntent(MainIntent.AddProductToCart(product))

                                flyingProductIcon = { Text("🍔") }
                                showFlyingProduct = true
                                scope.launch {
                                    flyingProductOffset.snapTo(0f)
                                    flyingProductOffset.animateTo(1f, tween(600))
                                    showFlyingProduct = false
                                }
                            }
                        }
                    )
                }
            }
        }
    }

    if (showFlyingProduct && flyingProductIcon != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .offset(y = (flyingProductOffset.value * 300).dp)
                    .size(48.dp),
                contentAlignment = Alignment.Center
            ) {
                flyingProductIcon?.invoke()
            }
        }
    }
}
