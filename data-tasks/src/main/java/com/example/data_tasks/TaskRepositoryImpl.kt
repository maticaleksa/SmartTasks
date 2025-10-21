package com.example.data_tasks

import com.example.data_tasks.db.TaskDao
import com.example.data_tasks.di.IoDispatcher
import com.example.domain_tasks.Task
import com.example.domain_tasks.TaskRepository
import com.example.data_tasks.ktx.toDomain
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.collections.map

class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) : TaskRepository {
    override suspend fun observeAll(): Flow<List<Task>> = withContext(dispatcher) {
        dao.observeAll().map { it.map { task -> task.toDomain() }}
    }

    override suspend fun getAll(): List<Task> {
        return dao.getAllOnce().map { it.toDomain() }
    }
}