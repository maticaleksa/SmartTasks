package com.example.feature_tasks.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.R

/**
 * Notebook-style card with decorative notches at the top
 */
@Composable
fun NotebookCard(
    modifier: Modifier = Modifier,
    contentTopInset: Dp = 40.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(modifier = modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(R.drawable.task_details),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxWidth()
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = contentTopInset),
            content = content
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NotebookCardPreview() {
    SmartTaskAppTheme {
        NotebookCard(
            modifier = Modifier.padding(16.dp)
        ) {
            Column {
                Text(stringResource(R.string.content_goes_here))
            }
        }
    }
}