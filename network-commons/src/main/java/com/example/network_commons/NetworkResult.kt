package com.example.network_commons

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse

sealed class NetworkResult<out T> {
    data class Success<T>(val data: T, val status: Int) : NetworkResult<T>()
    data class Error(
        val status: Int? = null,
        val message: String? = null,
        val throwable: Throwable? = null
    ) : NetworkResult<Nothing>()
}

object NetworkResultCall {
    suspend inline fun <reified T> safe(block: () -> HttpResponse): NetworkResult<T> {
        return try {
            val response = block()
            val code = response.status.value
            if (code in 200..299) {
                NetworkResult.Success(response.body<T>(), code)
            } else {
                NetworkResult.Error(status = code, message = response.body<String?>())
            }
        } catch (t: Throwable) {
            NetworkResult.Error(message = t.message, throwable = t)
        }
    }
}