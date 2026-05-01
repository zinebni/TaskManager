package com.example.taskmanager.viewmodel

import com.example.taskmanager.model.Task

/**
 * Filter options for the task list.
 */
enum class TaskFilter { ALL, ACTIVE, DONE }

/**
 * Immutable UI state exposed by [TaskViewModel].
 */
data class TaskUiState(
    val tasks: List<Task> = emptyList(),
    val selectedFilter: TaskFilter = TaskFilter.ALL,
    val isLoading: Boolean = false,
    val error: String? = null,
) {
    val visibleTasks: List<Task>
        get() = when (selectedFilter) {
            TaskFilter.ALL -> tasks
            TaskFilter.ACTIVE -> tasks.filter { !it.isDone }
            TaskFilter.DONE -> tasks.filter { it.isDone }
        }
}
