package com.example.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject

class NavigationManager @Inject constructor() : Navigator {
    private val _commands = MutableSharedFlow<NavCommand>(extraBufferCapacity = 64)
    val commands: SharedFlow<NavCommand> = _commands

    override fun navigateTo(route: Route) {
        _commands.tryEmit(NavCommand.To(route))
    }

    override fun navigateBack(): Boolean {
        _commands.tryEmit(NavCommand.Back)
        return true
    }

    override fun navigateUp() {
        _commands.tryEmit(NavCommand.Up)
    }

    override fun popBackStackTo(route: Route, inclusive: Boolean) {
        _commands.tryEmit(NavCommand.PopUpTo(route, inclusive))
    }

    override fun navigateAndClearBackStack(route: Route) {
        _commands.tryEmit(NavCommand.ToClearingBackStack(route))
    }
}