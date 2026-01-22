package ui.theme.com.kravchenko.apps.domain.usecase.cart

import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetCartItemsUseCase(
    private val cartRepository: CartRepository
) {
    operator fun invoke(): Flow<List<CartItem>> {
        return cartRepository.cartFlow
            .map { cart -> cart.items }
    }
}