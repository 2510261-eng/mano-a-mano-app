package com.mam.proyecto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform