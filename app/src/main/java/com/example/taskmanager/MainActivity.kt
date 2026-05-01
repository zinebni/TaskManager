package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.taskmanager.data.local.database.AppDatabase
import com.example.taskmanager.repository.TaskRepository
import com.example.taskmanager.ui.navigation.TaskNavGraph
import com.example.taskmanager.ui.theme.TaskManagerTheme
import com.example.taskmanager.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: TaskViewModel by viewModels {
        val dao = AppDatabase.getInstance(applicationContext).taskDao()
        TaskViewModel.Factory(TaskRepository(dao))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskManagerTheme {
                TaskNavGraph(viewModel = viewModel)
            }
        }
    }
}
