package com.example.taskmanager.model

/**
 * Domain model for a Task.
 * Kept independent from the Room entity so the UI/Repository layers
 * never depend directly on persistence types.
 */
data class Task(
    val id: Int = 0,
    val title: String,
    val description: String,
    val isDone: Boolean = false,
)
