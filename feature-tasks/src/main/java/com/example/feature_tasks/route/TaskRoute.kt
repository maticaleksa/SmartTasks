package com.example.feature_tasks.route

import com.example.navigation.Route
import kotlinx.serialization.Serializable


sealed interface TasksRoute : Route {
    @Serializable
    data object TaskList : TasksRoute

    @Serializable
    data class TaskDetail(val taskId: String) : TasksRoute
}