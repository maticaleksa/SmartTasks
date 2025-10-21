package com.example.data_tasks

import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable



@Serializable
data class TasksEnvelope(
    @SerialName("tasks") val tasks: List<TaskDto>
)

@Serializable
data class TaskDto(
    @SerialName("id") val id: String,
    @SerialName("TargetDate") val targetDate: LocalDate?,
    @SerialName("DueDate") val dueDate: LocalDate?,
    @SerialName("Title") val title: String,
    @SerialName("Description") val description: String,
    @SerialName("Priority") val priority: Int?
)