package com.example.data_tasks.ktx

import com.example.data_tasks.TaskDto
import com.example.data_tasks.db.TaskEntity
import com.example.domain_tasks.Task

fun TaskDto.toDomain(): Task =
    Task(id, title, description, targetDate, dueDate, priority)

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    targetDate = targetDate,
    dueDate = dueDate,
    priority = priority
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    targetDate = targetDate,
    dueDate = dueDate,
    priority = priority
)
