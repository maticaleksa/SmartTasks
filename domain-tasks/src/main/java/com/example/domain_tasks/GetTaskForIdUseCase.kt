package com.example.domain_tasks

import javax.inject.Inject

class GetTaskForIdUseCase @Inject constructor(private val repo: TaskRepository) {
    suspend operator fun invoke(id: String): Task = repo.getAll()
        .single { it.id == id }
}
