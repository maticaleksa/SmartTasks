package com.example.feature_tasks.uistate

import com.example.feature_tasks.model.TaskDetailUiModel

/**
 * UI State for Task Detail Screen
 */
sealed interface TaskDetailUiState {
    /**
     * Loading state - fetching task data
     */
    data object Loading : TaskDetailUiState

    /**
     * Success state - task data loaded
     * @param task The task detail UI model
     */
    data class Success(val task: TaskDetailUiModel) : TaskDetailUiState

    /**
     * Error state - failed to load task
     * @param message Error message to display
     */
    data class Error(val message: String) : TaskDetailUiState
}