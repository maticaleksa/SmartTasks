package com.example.feature_tasks.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core_ui.theme.AmsiProFontFamily
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.model.TaskStatus

@Composable
fun TaskStatusBadge(
    status: TaskStatus,
    modifier: Modifier = Modifier
) {
    val textColor = when (status) {
        TaskStatus.UNRESOLVED -> MaterialTheme.colorScheme.secondary
        TaskStatus.RESOLVED -> MaterialTheme.colorScheme.primary
        TaskStatus.CANT_RESOLVE -> MaterialTheme.colorScheme.error
    }

    Text(
        text = status.toDisplayString(),
        style = MaterialTheme.typography.labelLarge.copy(
            fontFamily = AmsiProFontFamily,
            fontWeight = FontWeight.Bold,
            color = textColor
        ),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun TaskStatusBadgePreview() {
    SmartTaskAppTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
        ) {
            TaskStatusBadge(status = TaskStatus.UNRESOLVED)
//            TaskStatusBadge(status = TaskStatus.RESOLVED)
//            TaskStatusBadge(status = TaskStatus.CANT_RESOLVE)
        }
    }
}

