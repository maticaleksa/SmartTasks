package com.example.feature_tasks.uistate

import com.example.feature_tasks.model.TaskUiModel
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

/**
 * UI state for TaskListScreen
 * All states contain the current date being displayed
 */
sealed interface TaskListScreenState {
    val date: LocalDate

    data class Loading(
        override val date: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())
    ) : TaskListScreenState

    data class Empty(
        override val date: LocalDate
    ) : TaskListScreenState

    data class Content(
        override val date: LocalDate,
        val items: List<TaskUiModel>
    ) : TaskListScreenState

    data class Error(
        override val date: LocalDate,
        val message: String
    ) : TaskListScreenState
}