package com.example.taskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.model.Task
import com.example.taskmanager.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for all Task-related screens.
 * Owns the [TaskUiState] and delegates persistence to [TaskRepository].
 */
class TaskViewModel(
    private val repository: TaskRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState(isLoading = true))
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        observeTasks()
    }

    private fun observeTasks() {
        viewModelScope.launch {
            repository.getAllTasks().collect { tasks ->
                _uiState.update { it.copy(tasks = tasks, isLoading = false, error = null) }
            }
        }
    }

    fun setFilter(filter: TaskFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }

    fun addTask(title: String, description: String) {
        if (title.isBlank()) {
            _uiState.update { it.copy(error = "Title cannot be empty") }
            return
        }
        viewModelScope.launch {
            runCatching { repository.addTask(title, description) }
                .onFailure { e -> _uiState.update { it.copy(error = e.message) } }
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            runCatching { repository.updateTask(task) }
                .onFailure { e -> _uiState.update { it.copy(error = e.message) } }
        }
    }

    fun toggleDone(task: Task) {
        updateTask(task.copy(isDone = !task.isDone))
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            runCatching { repository.deleteTask(task) }
                .onFailure { e -> _uiState.update { it.copy(error = e.message) } }
        }
    }

    suspend fun getTaskById(id: Int): Task? = repository.getTaskById(id)

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    /**
     * Factory so the ViewModel can receive the [TaskRepository] dependency
     * without any DI framework.
     */
    class Factory(private val repository: TaskRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(TaskViewModel::class.java)) {
                "Unknown ViewModel class: $modelClass"
            }
            return TaskViewModel(repository) as T
        }
    }
}
