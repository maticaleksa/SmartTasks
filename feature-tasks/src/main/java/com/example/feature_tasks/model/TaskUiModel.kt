package com.example.feature_tasks.model

import com.example.domain_tasks.Task
import com.example.feature_tasks.ktx.formatDate
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.todayIn

data class TaskUiModel(
    val id: String,
    val title: String,
    val dueDateText: String,
    val daysLeftText: String,
    val daysLeftValue: Int,
    val isOverdue: Boolean
)
fun Task.toUiModel(): TaskUiModel {
    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())

    val dueDateText = dueDate?.formatDate() ?: "No due date"

    val daysLeft = dueDate?.let { due ->
        today.daysUntil(due)
    } ?: 0

    val daysLeftValue = daysLeft.coerceAtLeast(0)
    val isOverdue = daysLeft < 0

    return TaskUiModel(
        id = id,
        title = title,
        dueDateText = dueDateText,
        daysLeftText = daysLeftValue.toString(),
        daysLeftValue = daysLeftValue,
        isOverdue = isOverdue
    )
}

/**
 * Converts list of domain Tasks to UI TaskUiModels
 */
fun List<Task>.toUiModels(): List<TaskUiModel> = map { it.toUiModel() }