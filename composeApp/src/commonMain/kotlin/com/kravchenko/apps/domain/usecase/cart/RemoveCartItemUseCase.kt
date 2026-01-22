package ui.theme.com.kravchenko.apps.domain.usecase.cart

import com.kravchenko.apps.domain.repository.CartRepository

class RemoveCartItemUseCase(
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(itemId: String) {
        cartRepository.removeItem(itemId)
    }
}
