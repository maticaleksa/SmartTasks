package com.example.domain_tasks

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate
import javax.inject.Inject

class GetTasksForDate @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke(localDate: LocalDate): Flow<List<Task>> =
        repository.observeAll()
            .map {
                it.filter { task -> task.targetDate == localDate }
            }
}