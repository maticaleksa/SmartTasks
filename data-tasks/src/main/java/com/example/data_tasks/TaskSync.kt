package com.example.data_tasks

import com.example.data_tasks.db.TaskDao
import com.example.data_tasks.ktx.toEntity
import com.example.network_commons.NetworkResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import com.example.data_tasks.di.IoDispatcher
import com.example.data_tasks.ktx.toDomain

@Singleton
class TaskSync @Inject constructor(
    private val api: TaskApi,
    private val dao: TaskDao,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) {
    suspend fun syncFromRemote() = withContext(dispatcher) {
        when (val res = api.getTasks()) {
            is NetworkResult.Success -> {
                val entities = res.data.tasks.map { it.toDomain().toEntity() }
                dao.replaceAll(entities)
                Timber.d("Synced ${entities.size} tasks from remote")
            }
            is NetworkResult.Error -> Timber.e("Task sync failed: ${res.status} ${res.message}")
        }
    }
}
