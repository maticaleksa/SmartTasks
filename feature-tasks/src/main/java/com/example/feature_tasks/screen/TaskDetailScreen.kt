package com.example.feature_tasks.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.components.ErrorState
import com.example.feature_tasks.components.NotebookCard
import com.example.feature_tasks.components.TaskActionButtons
import com.example.feature_tasks.components.TaskCard
import com.example.feature_tasks.components.TaskDetailTopBar
import com.example.feature_tasks.components.TaskStatusBadge
import com.example.feature_tasks.model.TaskDetailUiModel
import com.example.feature_tasks.model.TaskStatus
import com.example.feature_tasks.model.TaskUiModel
import com.example.feature_tasks.uistate.TaskDetailUiState
import com.example.feature_tasks.viewmodel.TaskDetailViewModel

/**
 * Task Detail Screen
 * Displays full task information with actions
 */
@Composable
fun TaskDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: TaskDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TaskDetailContent(
        uiState = uiState,
        onBackClick = viewModel::onBackClick,
        onResolveClick = viewModel::onResolveClick,
        onCantResolveClick = viewModel::onCantResolveClick,
        onRetryClick = viewModel::onRetryClick,
        modifier = modifier
    )
}

@Composable
private fun TaskDetailContent(
    uiState: TaskDetailUiState,
    onBackClick: () -> Unit,
    onResolveClick: () -> Unit,
    onCantResolveClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TaskDetailTopBar(
                title = "Task Detail",
                onBackClick = onBackClick
            )

            when (uiState) {
                is TaskDetailUiState.Loading -> {
                    LoadingContent()
                }

                is TaskDetailUiState.Success -> {
                    TaskDetailSuccessContent(
                        task = uiState.task,
                        onResolveClick = onResolveClick,
                        onCantResolveClick = onCantResolveClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                is TaskDetailUiState.Error -> {
                    ErrorState(
                        message = uiState.message,
                        onRetryClick = onRetryClick,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(MaterialTheme.spacing.medium)
                    )
                }
            }
        }
    }
}

@Composable
private fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun TaskDetailSuccessContent(
    task: TaskDetailUiModel,
    onResolveClick: () -> Unit,
    onCantResolveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val horizontalPadding = MaterialTheme.spacing.medium

    Column(
        modifier = modifier
            .padding(horizontal = horizontalPadding)
            .padding(top = MaterialTheme.spacing.medium),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.medium)
    ) {
        NotebookCard(modifier = Modifier.fillMaxWidth()) {
            TaskCard(
                task = TaskUiModel(
                    id = task.id,
                    title = task.title,
                    dueDateText = task.dueDateText,
                    daysLeftText = task.daysLeftText,
                    daysLeftValue = task.daysLeftText.toIntOrNull() ?: 0,
                    isOverdue = task.isOverdue
                ),
                onClick = {},
                modifier = Modifier.fillMaxWidth()

            )

            Spacer(Modifier.size(MaterialTheme.spacing.small))
            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = horizontalPadding)
            )

            Spacer(Modifier.size(MaterialTheme.spacing.small))

            HorizontalDivider(
                thickness = MaterialTheme.spacing.dividerThickness,
                modifier = Modifier.padding(horizontal = horizontalPadding),
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(Modifier.size(MaterialTheme.spacing.small))

            TaskStatusBadge(
                status = task.status,
                modifier = Modifier.padding(horizontal = horizontalPadding)
            )
        }

        TaskActionButtons(
            onResolveClick = onResolveClick,
            onCantResolveClick = onCantResolveClick,
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Preview(showBackground = true, name = "Loading State")
@Composable
private fun TaskDetailLoadingPreview() {
    SmartTaskAppTheme {
        TaskDetailContent(
            uiState = TaskDetailUiState.Loading,
            onBackClick = {},
            onResolveClick = {},
            onCantResolveClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Success State")
@Composable
private fun TaskDetailSuccessPreview() {
    SmartTaskAppTheme {
        TaskDetailContent(
            uiState = TaskDetailUiState.Success(
                task = TaskDetailUiModel(
                    id = "1",
                    title = "Task Title",
                    dueDateText = "Apr 23 2016",
                    daysLeftText = "12",
                    description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Phasellus in porta nunc, sed porttitor lectus. Sed dictum non orci finilla auctor tristique. Nam semper gravida consequat. Morbi id tellus nunc.",
                    status = TaskStatus.UNRESOLVED,
                    isOverdue = false
                )
            ),
            onBackClick = {},
            onResolveClick = {},
            onCantResolveClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun TaskDetailErrorPreview() {
    SmartTaskAppTheme {
        TaskDetailContent(
            uiState = TaskDetailUiState.Error(
                message = "Failed to load task. Please try again."
            ),
            onBackClick = {},
            onResolveClick = {},
            onCantResolveClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Overdue Task")
@Composable
private fun TaskDetailOverduePreview() {
    SmartTaskAppTheme {
        TaskDetailContent(
            uiState = TaskDetailUiState.Success(
                task = TaskDetailUiModel(
                    id = "2",
                    title = "Overdue Task",
                    dueDateText = "Jan 15 2024",
                    daysLeftText = "0",
                    description = "This task is past its due date and should be marked as overdue.",
                    status = TaskStatus.UNRESOLVED,
                    isOverdue = true
                )
            ),
            onBackClick = {},
            onResolveClick = {},
            onCantResolveClick = {},
            onRetryClick = {}
        )
    }
}