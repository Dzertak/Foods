package ui.theme.com.kravchenko.apps.data.network.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CheckoutResponseDto(
    @SerialName("order_id")val orderId: String,
    @SerialName("status") val status: String
)