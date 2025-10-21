package com.example.data_tasks

import com.example.network_commons.NetworkResult
import com.example.network_commons.NetworkResultCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskApi @Inject constructor(
    private val client: HttpClient
) {
    suspend fun getTasks(): NetworkResult<TasksEnvelope> = NetworkResultCall.safe {
        client.get("")
    }
}