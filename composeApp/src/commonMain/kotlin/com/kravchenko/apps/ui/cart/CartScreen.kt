package com.kravchenko.apps.ui.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.ui.MainUiState
import com.kravchenko.apps.ui.utils.ext.format

@Composable
fun CartScreen(
    state: MainUiState,
    onIntent: (CartIntent) -> Unit
) {
    val cartItems = state.cart.items
    val totalPrice = cartItems.sumOf { it.finalPrice }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(8.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(
                items = cartItems,
                key = { it.id }
            ) { item ->
                CartItemCard(
                    item = item,
                    onIntent = onIntent
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Button(
            onClick = { onIntent(CartIntent.Checkout) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Pay (${totalPrice.format(2)}$)", fontSize = 18.sp)
        }
    }
}

@Composable
fun CartItemCard(
    item: CartItem,
    onIntent: (CartIntent) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (item.selectedOptions.isNotEmpty()) {
                        Column(
                            modifier = Modifier.padding(start = 8.dp)
                        ) {
                            item.selectedOptions.forEach { option ->
                                Text(
                                    text = "- ${option.name} (+${option.priceDelta.format(2)}$)",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "${item.finalPrice.format(2)}$",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row {
                        Text(
                            text = "Edit",
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier
                                .clickable { onIntent(CartIntent.OpenItemConfig(item.id)) }
                                .padding(end = 8.dp)
                        )
                        Text(
                            text = "Delete",
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.clickable {
                                onIntent(CartIntent.RemoveItem(item.id))
                            }
                        )
                    }
                }
            }
        }
    }
}
