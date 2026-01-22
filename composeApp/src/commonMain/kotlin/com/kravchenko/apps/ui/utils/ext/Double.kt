package com.kravchenko.apps.ui.utils.ext

import kotlin.math.pow

fun Double.format(digits: Int): String {
    require(digits >= 0) { "digits must be non-negative" }

    val multiplier = 10.0.pow(digits)
    val rounded = kotlin.math.round(this * multiplier) / multiplier

    val str = rounded.toString()
    val parts = str.split(".")
    return if (digits == 0) {
        parts[0]
    } else {
        val decimalPart = parts.getOrNull(1)?.padEnd(digits, '0') ?: "0".repeat(digits)
        "${parts[0]}.$decimalPart"
    }
}