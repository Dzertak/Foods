package com.kravchenko.apps

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform