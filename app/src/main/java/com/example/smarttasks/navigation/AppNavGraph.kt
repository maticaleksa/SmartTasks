package com.example.smarttasks.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.feature_tasks.route.TasksRoute
import com.example.feature_tasks.screen.TaskDetailScreen
import com.example.feature_tasks.screen.TaskListScreen
import com.example.navigation.NavigationManager
import com.example.navigation.Route

@Composable
fun AppNavGraph(
    navigator: NavigationManager
) {
    val navController = rememberNavController()
    CollectNavigation(navigator, navController)

    NavHost(
        navController = navController,
        startDestination = TasksRoute.TaskList,
    ) {
        composable<TasksRoute.TaskList> {
            TaskListScreen()
        }

        composable<TasksRoute.TaskDetail> { backStackEntry ->
            TaskDetailScreen()
        }
    }
}