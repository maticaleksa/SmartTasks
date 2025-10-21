package com.example.domain_tasks

import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun observeAll(): Flow<List<Task>>
    suspend fun getAll(): List<Task>
}