package com.mam.proyecto

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// 1️⃣ Asegúrate de que tu User sea serializable
@Serializable

// 2️⃣ Configura ApiClient con soporte a JSON
val client = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

// 3️⃣ Función login
suspend fun login(user: User): String {
    return client.post("http://10.0.2.2:8080/login") {
        contentType(ContentType.Application.Json)
        setBody(user) // Ahora Ktor sabe cómo serializar User
    }.body() // Retorna la respuesta como String
}