package com.example.domain_tasks

import kotlinx.datetime.LocalDate

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val targetDate: LocalDate?,
    val dueDate: LocalDate?,
    val priority: Int?
)