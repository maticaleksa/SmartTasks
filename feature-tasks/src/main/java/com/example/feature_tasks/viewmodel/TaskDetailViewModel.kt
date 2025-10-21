package com.example.feature_tasks.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain_tasks.GetTaskForIdUseCase
import com.example.feature_tasks.model.toDetailUiModel
import com.example.feature_tasks.route.TasksRoute
import com.example.feature_tasks.uistate.TaskDetailUiState
import com.example.navigation.Navigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class TaskDetailViewModel @Inject constructor(
    private val getTaskForIdUseCase: GetTaskForIdUseCase,
    private val navigator: Navigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val taskId: String = checkNotNull(savedStateHandle["taskId"]) {
        "TaskDetailViewModel requires taskId in navigation arguments"
    }

    private val _uiState = MutableStateFlow<TaskDetailUiState>(TaskDetailUiState.Loading)
    val uiState: StateFlow<TaskDetailUiState> = _uiState

    init {
        Timber.d("TaskDetailViewModel initialized with taskId: $taskId")
        loadTask()
    }

    /**
     * Navigate back to previous screen
     */
    fun onBackClick() {
        Timber.d("Back button clicked - navigating back")
        navigator.navigateBack()
    }

    /**
     * Mark task as resolved
     * In a real app, this would call an UpdateTaskStatusUseCase
     */
    fun onResolveClick() {
        Timber.d("Resolve button clicked for taskId: $taskId")

    }

    fun onCantResolveClick() {
        Timber.d("Can't resolve button clicked for taskId: $taskId")
    }

    fun onTaskClick(id: String) {
        Timber.d("Clicked on task with id=$id")
        navigator.navigateTo(TasksRoute.TaskDetail(id))
    }

    fun onRetryClick() {
        Timber.d("Retry button clicked - reloading task")
        loadTask()
    }

    private fun loadTask() {
        viewModelScope.launch {
            _uiState.value = TaskDetailUiState.Loading
            Timber.d("Loading task with ID: $taskId")
            getTaskForIdUseCase(taskId)
                .let { task ->
                    Timber.d("Task loaded successfully: ${task.title}")
                    _uiState.value = TaskDetailUiState.Success(
                        task = task.toDetailUiModel()
                    )
                }
        }
    }
}