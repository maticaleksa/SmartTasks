package com.example.domain_tasks

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveTasksUseCase @Inject constructor(private val repo: TaskRepository) {
    suspend operator fun invoke(): Flow<List<Task>> = repo.observeAll()
}