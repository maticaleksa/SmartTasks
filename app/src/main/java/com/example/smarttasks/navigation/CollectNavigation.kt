package com.example.smarttasks.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import com.example.navigation.NavCommand
import com.example.navigation.NavigationManager

@Composable
fun CollectNavigation(navigator: NavigationManager, navController: NavHostController) {
    LaunchedEffect(navController) {
        navigator.commands.collect { cmd ->
            when (cmd) {
                is NavCommand.To -> navController.navigate(cmd.route)
                NavCommand.Back -> navController.popBackStack()
                NavCommand.Up -> navController.navigateUp()
                is NavCommand.PopUpTo -> navController.popBackStack(cmd.route, cmd.inclusive)
                is NavCommand.ToClearingBackStack -> {
                    navController.navigate(cmd.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        }
    }
}
