package com.example.data_tasks.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDate

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val targetDate: LocalDate?,
    val dueDate: LocalDate?,
    val priority: Int?
)