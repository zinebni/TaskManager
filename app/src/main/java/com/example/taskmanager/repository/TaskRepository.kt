package com.example.taskmanager.repository

import com.example.taskmanager.data.local.dao.TaskDao
import com.example.taskmanager.data.local.entity.toDomain
import com.example.taskmanager.data.local.entity.toEntity
import com.example.taskmanager.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * Single source of truth for Task data.
 * Translates between the Room entity layer and the domain model.
 */
class TaskRepository(private val taskDao: TaskDao) {

    fun getAllTasks(): Flow<List<Task>> =
        taskDao.getAllTasks().map { list -> list.map { it.toDomain() } }

    fun observeTaskById(id: Int): Flow<Task?> =
        taskDao.getTaskById(id).map { it?.toDomain() }

    suspend fun getTaskById(id: Int): Task? =
        taskDao.getTaskById(id).first()?.toDomain()

    suspend fun addTask(title: String, description: String) {
        taskDao.insertTask(
            Task(title = title.trim(), description = description.trim()).toEntity()
        )
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task.toEntity())
    }
}
