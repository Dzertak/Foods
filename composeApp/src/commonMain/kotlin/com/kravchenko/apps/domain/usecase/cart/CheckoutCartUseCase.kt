package ui.theme.com.kravchenko.apps.domain.usecase.cart

import com.kravchenko.apps.domain.model.cart.CartItem
import com.kravchenko.apps.domain.repository.CartRepository
import com.kravchenko.apps.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CheckoutCartUseCase(
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(items: List<CartItem>): Flow<Resource<Unit>> {
        return cartRepository.checkout(items)
    }
}