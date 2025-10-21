package com.example.navigation

sealed class NavCommand {
    data class To(val route: Route) : NavCommand()
    data object Back : NavCommand()
    data object Up : NavCommand()
    data class PopUpTo(val route: Route, val inclusive: Boolean) : NavCommand()
    data class ToClearingBackStack(val route: Route) : NavCommand()
}