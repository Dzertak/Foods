package ui.theme.com.kravchenko.apps.data.dto

data class CartItemDto(
    val productId: String,
    val name: String,
    val price: Double,
    val options: List<String>
)