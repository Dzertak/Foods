package com.kravchenko.apps.domain.network

import io.ktor.client.plugins.logging.Logger

actual object KtorLogger : Logger {
    override fun log(message: String) {
        println("Ktor: $message")
    }
}