package com.example.taskmanager.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.taskmanager.model.Task

/**
 * Room persistence entity. Mapped to the "tasks" table.
 */
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val isDone: Boolean = false,
)

/* ---------- Mapping functions ---------- */

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    isDone = isDone,
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    isDone = isDone,
)
