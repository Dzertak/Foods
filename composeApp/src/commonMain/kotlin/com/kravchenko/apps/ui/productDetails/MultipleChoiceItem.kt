package ui.theme.com.kravchenko.apps.ui.productDetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kravchenko.apps.domain.model.product.OptionItem

@Composable
fun MultipleChoiceItem(
    item: OptionItem,
    selected: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Checkbox(
                checked = selected,
                onCheckedChange = { onToggle() }
            )
            Text(item.name)
        }

        if (item.priceDelta != 0.0) {
            Text("+${item.priceDelta}")
        }
    }
}
