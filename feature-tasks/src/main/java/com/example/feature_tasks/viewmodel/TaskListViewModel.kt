package com.example.feature_tasks.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain_tasks.GetTasksForDate
import com.example.feature_tasks.model.toUiModels
import com.example.feature_tasks.route.TasksRoute
import com.example.feature_tasks.uistate.TaskListScreenState
import com.example.navigation.Navigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val observeTasksForDate: GetTasksForDate,
    private val navigator: Navigator
) : ViewModel() {

    private var tasksJob: Job? = null
    private var selectedDate = Clock.System.todayIn(TimeZone.currentSystemDefault())

    private val _uiState = MutableStateFlow<TaskListScreenState>(
        TaskListScreenState.Loading(selectedDate)
    )
    val uiState: StateFlow<TaskListScreenState> = _uiState.asStateFlow()

    init {
        loadTasksFor(selectedDate)
    }

    fun onLeftArrowClick() {
        updateDate(selectedDate.minus(DatePeriod(days = 1)))
    }

    fun onRightArrowClick() {
        updateDate(selectedDate.plus(DatePeriod(days = 1)))
    }

    fun onTaskClick(taskId: String) {
        navigator.navigateTo(TasksRoute.TaskDetail(taskId))
    }

    private fun updateDate(newDate: LocalDate) {
        if (newDate == selectedDate) return
        selectedDate = newDate
        loadTasksFor(selectedDate)
    }

    private fun loadTasksFor(date: LocalDate) {
        viewModelScope.launch {
            _uiState.value = TaskListScreenState.Loading(date)
            tasksJob?.cancel()
            tasksJob = observeTasksForDate(date)
                .onEach { tasks ->
                    val uiTasks = tasks.toUiModels()
                    _uiState.value = if (uiTasks.isEmpty()) {
                        TaskListScreenState.Empty(date)
                    } else {
                        TaskListScreenState.Content(
                            date = date,
                            items = uiTasks
                        )
                    }
                }.launchIn(viewModelScope)

        }
    }
}