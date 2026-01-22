package com.kravchenko.apps.di

import com.kravchenko.apps.data.repository.CartRepositoryImpl
import com.kravchenko.apps.data.repository.ProductRepositoryImpl
import com.kravchenko.apps.domain.model.product.ConfigurableProduct
import com.kravchenko.apps.domain.model.product.Product
import com.kravchenko.apps.domain.model.product.SimpleProduct
import com.kravchenko.apps.domain.network.KtorLogger
import com.kravchenko.apps.domain.network.api.ProductApi
import com.kravchenko.apps.domain.repository.CartRepository
import com.kravchenko.apps.domain.repository.ProductRepository
import com.kravchenko.apps.domain.usecase.product.AddProductToCartUseCase
import com.kravchenko.apps.domain.usecase.product.GetProductsUseCase
import com.kravchenko.apps.navigation.NavigationComponent
import com.kravchenko.apps.ui.MainViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module
import ui.theme.com.kravchenko.apps.data.network.CartApiImpl
import ui.theme.com.kravchenko.apps.domain.network.api.CartApi
import ui.theme.com.kravchenko.apps.domain.usecase.cart.CheckoutCartUseCase
import ui.theme.com.kravchenko.apps.domain.usecase.cart.GetCartItemsUseCase
import ui.theme.com.kravchenko.apps.domain.usecase.cart.RemoveCartItemUseCase

const val BASE_URL = "https://test.foods"
val dataModule = module {
    single {
        HttpClient {
            install(Logging) {
                level = LogLevel.ALL
                logger = KtorLogger
            }
            install(ContentNegotiation) {
                json(
                    Json {
                        serializersModule = SerializersModule {
                            polymorphic(Product::class) {
                                subclass(SimpleProduct::class)
                                subclass(ConfigurableProduct::class)
                            }
                        }
                        encodeDefaults = true
                        isLenient = true
                        allowSpecialFloatingPointValues = true
                        allowStructuredMapKeys = true
                        prettyPrint = false
                        useArrayPolymorphism = false
                        ignoreUnknownKeys = true
                    }
                )
            }
            defaultRequest {
                url(BASE_URL)
                contentType(ContentType.Application.Json)
            }
        }
    }
    single { NavigationComponent() }

    single<CartApi> {
        CartApiImpl(get())
    }

    // repositories
    single<ProductRepository> {
        ProductRepositoryImpl()
    }
    single<CartRepository> { CartRepositoryImpl(
        get()
    ) }

    // use cases
    factory { GetProductsUseCase(get()) }
    factory { AddProductToCartUseCase(get()) }
    factory { GetCartItemsUseCase(get()) }
    factory { RemoveCartItemUseCase(get()) }
    factory { CheckoutCartUseCase(get()) }




    // view model
    single {
        MainViewModel(
            getProducts = get(),
            addToCart = get(),
            removeCartItem = get(),
            getCartItems = get(),
            checkoutUseCase = get()
        )
    }
}

fun initKoin() = initKoin { }


fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(dataModule)
}