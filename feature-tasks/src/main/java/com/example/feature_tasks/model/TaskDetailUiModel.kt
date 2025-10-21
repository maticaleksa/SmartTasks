package com.example.feature_tasks.model

import com.example.domain_tasks.Task
import com.example.feature_tasks.ktx.formatDate
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.todayIn

data class TaskDetailUiModel(
    val id: String,
    val title: String,
    val dueDateText: String,
    val daysLeftText: String,
    val description: String,
    val status: TaskStatus,
    val isOverdue: Boolean
)

enum class TaskStatus {
    UNRESOLVED,
    RESOLVED,
    CANT_RESOLVE;

    fun toDisplayString(): String = when (this) {
        UNRESOLVED -> "Unresolved"
        RESOLVED -> "Resolved"
        CANT_RESOLVE -> "Can't resolve"
    }
}
fun Task.toDetailUiModel(): TaskDetailUiModel {
    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())

    val dueDateText = dueDate?.formatDate() ?: "No due date"

    val daysLeft = dueDate?.let { due ->
        today.daysUntil(due)
    } ?: 0

    val daysLeftValue = daysLeft.coerceAtLeast(0)
    val isOverdue = daysLeft < 0

    val status = when {
        else -> TaskStatus.UNRESOLVED
    }

    return TaskDetailUiModel(
        id = id,
        title = title,
        dueDateText = dueDateText,
        daysLeftText = daysLeftValue.toString(),
        description = description ?: "No description available",
        status = status,
        isOverdue = isOverdue
    )
}