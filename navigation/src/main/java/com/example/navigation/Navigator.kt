package com.example.navigation

interface Navigator {
    fun navigateTo(route: Route)
    fun navigateBack(): Boolean
    fun navigateUp()
    fun popBackStackTo(route: Route, inclusive: Boolean = false)
    fun navigateAndClearBackStack(route: Route)
}
