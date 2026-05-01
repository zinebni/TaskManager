package com.example.taskmanager.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskmanager.viewmodel.TaskViewModel
import com.example.taskmanager.ui.screens.TaskDetailScreen
import com.example.taskmanager.ui.screens.TaskEditScreen
import com.example.taskmanager.ui.screens.TaskListScreen

/**
 * Centralized navigation routes. Only IDs are passed through routes.
 */
object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{taskId}"
    const val EDIT = "edit/{taskId}"

    const val ARG_TASK_ID = "taskId"
    const val NEW_TASK_ID = -1

    fun detail(id: Int) = "detail/$id"
    fun edit(id: Int) = "edit/$id"
    fun create() = "edit/$NEW_TASK_ID"
}

@Composable
fun TaskNavGraph(
    viewModel: TaskViewModel,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            TaskListScreen(
                viewModel = viewModel,
                onTaskClick = { id -> navController.navigate(Routes.detail(id)) },
                onEditClick = { id -> navController.navigate(Routes.edit(id)) },
                onAddClick = { navController.navigate(Routes.create()) },
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument(Routes.ARG_TASK_ID) { type = NavType.IntType }),
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt(Routes.ARG_TASK_ID) ?: return@composable
            TaskDetailScreen(
                taskId = taskId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate(Routes.edit(taskId)) },
            )
        }

        composable(
            route = Routes.EDIT,
            arguments = listOf(navArgument(Routes.ARG_TASK_ID) { type = NavType.IntType }),
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt(Routes.ARG_TASK_ID) ?: Routes.NEW_TASK_ID
            TaskEditScreen(
                taskId = taskId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
