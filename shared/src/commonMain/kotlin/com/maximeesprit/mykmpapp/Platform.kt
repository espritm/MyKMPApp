package com.maximeesprit.mykmpapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform