package com.mam.proyecto

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val usuario: String,
    val password: String
)