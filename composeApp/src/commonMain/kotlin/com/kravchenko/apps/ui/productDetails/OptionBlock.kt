package ui.theme.com.kravchenko.apps.ui.productDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kravchenko.apps.domain.model.product.MultipleChoiceOption
import com.kravchenko.apps.domain.model.product.ProductOption
import com.kravchenko.apps.domain.model.product.SingleChoiceOption
import com.kravchenko.apps.ui.MainIntent
import com.kravchenko.apps.ui.productDetails.ProductConfigState

@Composable
fun OptionBlock(
    option: ProductOption,
    state: ProductConfigState,
    onIntent: (ProductConfigIntent) -> Unit
) {
    Column {
        Text(
            text = option.title,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        when (option) {
            is SingleChoiceOption ->
                option.choices.forEach { item ->
                    SingleChoiceItem(
                        option = option,
                        item = item,
                        selected = state.selectedOptions[option.title]?.id == item.id,
                        onClick = {
                            onIntent(
                                ProductConfigIntent.SelectSingleOption(
                                    optionTitle = option.title,
                                    item = item
                                )
                            )
                        }
                    )
                }

            is MultipleChoiceOption ->
                option.choices.forEach { item ->
                    MultipleChoiceItem(
                        item = item,
                        selected = state.selectedMultiple[option.title]?.contains(item) == true,
                        onToggle = {
                            onIntent(
                                ProductConfigIntent.ToggleMultipleOption(
                                    optionTitle = option.title,
                                    item = item
                                )
                            )
                        }
                    )
                }
        }
    }
}
