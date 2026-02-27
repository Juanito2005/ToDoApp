package com.example.to_doapp.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.to_doapp.viewModel.TaskViewModel

@Composable
fun AppNavigation(viewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "task_list") {

        composable("task_list") {
            TaskListScreen(viewModel = viewModel, navController = navController)
        }

        composable("task_add") {
            TaskAddScreen(viewModel = viewModel, navController = navController)
        }

        composable(
            route = "task_edit/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0
            TaskEditScreen(viewModel = viewModel, navController = navController, taskId = taskId)
        }
    }
}