package com.example.taskmanager_app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.compose.ui.platform.LocalContext

@Composable
fun TaskManagerApp() {
    val nav = rememberNavController()
    val context = LocalContext.current

    val db = TaskDatabase.getDatabase(context)
    val viewModel = TaskViewModel(db)

    NavHost(
        navController = nav,
        startDestination = "taskList"
    ) {
        composable("taskList") {
            TaskListScreen(
                viewModel = viewModel,
                goToAdd = { nav.navigate("addTask") }
            )
        }

        composable("addTask") {
            AddTaskScreen(
                viewModel = viewModel,
                goBack = { nav.popBackStack() }
            )
        }
    }
}
