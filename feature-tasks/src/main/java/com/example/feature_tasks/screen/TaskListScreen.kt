package com.example.feature_tasks.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.components.EmptyState
import com.example.feature_tasks.components.TaskCard
import com.example.feature_tasks.components.TopBar
import com.example.feature_tasks.ktx.formatDate
import com.example.feature_tasks.model.TaskUiModel
import com.example.feature_tasks.uistate.TaskListScreenState
import com.example.feature_tasks.viewmodel.TaskListViewModel
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

/**
 * Main task list screen
 * Displays tasks for a selected date with navigation
 */
@Composable
fun TaskListScreen(
    modifier: Modifier = Modifier,
    viewModel: TaskListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    TaskListContent(
        state = state,
        onLeftArrowClick = viewModel::onLeftArrowClick,
        onRightArrowClick = viewModel::onRightArrowClick,
        onTaskItemClicked = { task -> viewModel.onTaskClick(task.id) },
        modifier = modifier
    )
}

/**
 * Stateless content component for task list
 * Separated for easier testing and previews
 */
@Composable
private fun TaskListContent(
    state: TaskListScreenState,
    onLeftArrowClick: () -> Unit,
    onRightArrowClick: () -> Unit,
    onTaskItemClicked: (TaskUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(
                title = state.date.getTopDateBarString(),
                onLeftClick = onLeftArrowClick,
                onRightClick = onRightArrowClick
            )

            when (state) {
                is TaskListScreenState.Loading -> {
                    LoadingContent()
                }

                is TaskListScreenState.Empty -> {
                    EmptyState(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(MaterialTheme.spacing.medium)
                    )
                }

                is TaskListScreenState.Content -> {
                    TaskList(
                        tasks = state.items,
                        onTaskItemClicked = onTaskItemClicked,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(MaterialTheme.spacing.medium)
                    )
                }

                is TaskListScreenState.Error -> {
                    ErrorContent(
                        message = state.message,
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
private fun TaskList(
    tasks: List<TaskUiModel>,
    modifier: Modifier = Modifier,
    onTaskItemClicked: (TaskUiModel) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small),
        modifier = modifier
    ) {
        items(
            items = tasks,
            key = { it.id }
        ) { task ->
            TaskCard(task = task, onClick = onTaskItemClicked)
        }
    }
}

@Composable
private fun ErrorContent(
    message: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Failed to load tasks",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.size(MaterialTheme.spacing.small))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Extension function to format date for top bar
 */
private fun LocalDate.getTopDateBarString(): String {
    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
    return if (this == today) {
        "Today"
    } else {
        formatDate()
    }
}


@Preview(showBackground = true, name = "Loading State")
@Composable
private fun TaskListContentLoadingPreview() {
    SmartTaskAppTheme {
        TaskListContent(
            state = TaskListScreenState.Loading(),
            onLeftArrowClick = {},
            onRightArrowClick = {},
            onTaskItemClicked = {}
        )
    }
}

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun TaskListContentEmptyPreview() {
    SmartTaskAppTheme {
        TaskListContent(
            state = TaskListScreenState.Empty(
                date = Clock.System.todayIn(TimeZone.currentSystemDefault())
            ),
            onLeftArrowClick = {},
            onRightArrowClick = {},
            onTaskItemClicked = {}
        )
    }
}

@Preview(showBackground = true, name = "Content State")
@Composable
private fun TaskListContentWithTasksPreview() {
    SmartTaskAppTheme {
        TaskListContent(
            state = TaskListScreenState.Content(
                date = Clock.System.todayIn(TimeZone.currentSystemDefault()),
                items = listOf(
                    TaskUiModel(
                        id = "1",
                        title = "Complete project documentation",
                        dueDateText = "Dec 25, 2024",
                        daysLeftText = "5",
                        daysLeftValue = 5,
                        isOverdue = false
                    ),
                    TaskUiModel(
                        id = "2",
                        title = "Review pull requests",
                        dueDateText = "Dec 26, 2024",
                        daysLeftText = "6",
                        daysLeftValue = 6,
                        isOverdue = false
                    ),
                    TaskUiModel(
                        id = "3",
                        title = "Update dependencies",
                        dueDateText = "Dec 27, 2024",
                        daysLeftText = "7",
                        daysLeftValue = 7,
                        isOverdue = false
                    )
                )
            ),
            onLeftArrowClick = {},
            onRightArrowClick = {},
            onTaskItemClicked = {}
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun TaskListContentErrorPreview() {
    SmartTaskAppTheme {
        TaskListContent(
            state = TaskListScreenState.Error(
                date = Clock.System.todayIn(TimeZone.currentSystemDefault()),
                message = "Network connection failed. Please try again."
            ),
            onLeftArrowClick = {},
            onRightArrowClick = {},
            onTaskItemClicked = {}
        )
    }
}