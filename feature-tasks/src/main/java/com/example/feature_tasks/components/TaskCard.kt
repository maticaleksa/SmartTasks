package com.example.feature_tasks.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.R
import com.example.feature_tasks.model.TaskUiModel

@Composable
fun TaskCard(
    task: TaskUiModel,
    modifier: Modifier = Modifier,
    onClick: (TaskUiModel) -> Unit
) {
    val cardDescription = buildString {
        append("Task: ${task.title}. ")
        append("Due date: ${task.dueDateText}. ")
        append("Days remaining: ${task.daysLeftText}")
        if (task.isOverdue) {
            append(". Overdue")
        }
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(5.dp),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = MaterialTheme.spacing.cardMinHeight)
            .clickable { onClick(task) }
            .semantics {
                contentDescription = cardDescription
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(MaterialTheme.spacing.medium)
        ) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.size(MaterialTheme.spacing.small))

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = MaterialTheme.spacing.dividerThickness,
                color = MaterialTheme.colorScheme.outline
            )

            Spacer(Modifier.size(MaterialTheme.spacing.small))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.due_date),
                    style = MaterialTheme.typography.labelSmall,  // ✨ From theme
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                Text(
                    text = stringResource(R.string.days_left),
                    style = MaterialTheme.typography.labelSmall,  // ✨ From theme
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }

            Spacer(Modifier.size(MaterialTheme.spacing.extraSmall))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = task.dueDateText,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (task.isOverdue) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                )
                Text(
                    text = task.daysLeftText,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (task.isOverdue) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Regular Task")
@Composable
private fun TaskCardPreview() {
    SmartTaskAppTheme {
        TaskCard(
            task = TaskUiModel(
                id = "1",
                title = "Complete project documentation",
                dueDateText = "Dec 25, 2024",
                daysLeftText = "5",
                daysLeftValue = 5,
                isOverdue = false
            ),
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Overdue Task")
@Composable
private fun TaskCardOverduePreview() {
    SmartTaskAppTheme {
        TaskCard(
            task = TaskUiModel(
                id = "2",
                title = "Submit quarterly report",
                dueDateText = "Dec 10, 2024",
                daysLeftText = "0",
                daysLeftValue = 0,
                isOverdue = true
            ),
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}