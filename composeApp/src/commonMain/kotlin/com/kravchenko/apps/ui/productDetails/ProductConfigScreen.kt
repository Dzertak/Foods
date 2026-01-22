package com.kravchenko.apps.ui.productDetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.kravchenko.apps.domain.model.product.*
import com.kravchenko.apps.ui.utils.ext.format
import foods.composeapp.generated.resources.Res
import foods.composeapp.generated.resources.ic_burger
import org.jetbrains.compose.resources.painterResource
import ui.theme.com.kravchenko.apps.ui.productDetails.ProductConfigIntent

@Composable
fun ProductConfigScreen(
    state: ProductConfigState,
    onIntent: (ProductConfigIntent) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ---------------- Image ----------------
        Image(
            painter = painterResource(
                if (state.isMenu) Res.drawable.ic_burger else Res.drawable.ic_burger
            ),
            contentDescription = state.product.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentScale = ContentScale.Inside
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ---------------- Title + Price ----------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = state.product.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "$${state.totalPrice.format(2)}",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ---------------- Description ----------------
        Text(
            text = state.product.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )


        Spacer(modifier = Modifier.height(24.dp))

        // Карточка "Make it a menu"
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable { onIntent(ProductConfigIntent.ToggleMenu) },
            colors = CardDefaults.cardColors(
                containerColor = if (state.isMenu) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
            )
        ) {
            Text(
                text = if (state.isMenu) "Menu selected" else "Make it a menu",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        // ---------------- Product Options ----------------
        state.product.options.forEach { option ->
            Text(
                text = option.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            when (option) {
                is SingleChoiceOption -> {
                    option.choices.forEach { choice ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onIntent(
                                        ProductConfigIntent.SelectSingleOption(
                                            option.title,
                                            choice
                                        )
                                    )
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            RadioButton(
                                selected = state.selectedOptions[option.title] == choice,
                                onClick = {
                                    onIntent(
                                        ProductConfigIntent.SelectSingleOption(
                                            option.title,
                                            choice
                                        )
                                    )
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = choice.name,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "+$${choice.priceDelta.format(2)}",
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }

                is MultipleChoiceOption -> {
                    option.choices.forEach { choice ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onIntent(
                                        ProductConfigIntent.ToggleMultipleOption(
                                            option.title,
                                            choice
                                        )
                                    )
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Checkbox(
                                checked = state.selectedMultiple[option.title]?.contains(choice) == true,
                                onCheckedChange = {
                                    onIntent(
                                        ProductConfigIntent.ToggleMultipleOption(
                                            option.title,
                                            choice
                                        )
                                    )
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = choice.name,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "+$${choice.priceDelta.format(2)}",
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }

// ---------------- Menu Drink Selection ----------------
        if (state.isMenu) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Choose a drink",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            val drinks = listOf(
                OptionItem("Cola", name = "Cola", priceDelta = 1.5),
                OptionItem("Fanta", name = "Fanta", priceDelta = 1.5)
            )

            drinks.forEach { drink ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onIntent(ProductConfigIntent.SelectDrink(drink))
                        }
                        .padding(vertical = 4.dp)
                ) {
                    RadioButton(
                        selected = state.selectedDrink?.name == drink.name,
                        onClick = { onIntent(ProductConfigIntent.SelectDrink(drink)) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = drink.name,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "+$${drink.priceDelta.format(2)}",
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }


        // ---------------- Validation error ----------------
        state.validationError?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        // ---------------- Add to cart ----------------
        Button(
            enabled = state.validationError == null,
            onClick = { onIntent(ProductConfigIntent.AddToCart) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add (${state.totalPrice.format(2)}$)")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ---------------- Back ----------------
        OutlinedButton(
            onClick = { onIntent(ProductConfigIntent.Back) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Back",
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
