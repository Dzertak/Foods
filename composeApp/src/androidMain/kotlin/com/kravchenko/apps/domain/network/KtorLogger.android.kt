package com.kravchenko.apps.domain.network

import io.ktor.client.plugins.logging.Logger
import android.util.Log

actual object KtorLogger : Logger {
    private const val TAG = "Ktor"

    override fun log(message: String) {
        Log.d(TAG, message)
    }
}