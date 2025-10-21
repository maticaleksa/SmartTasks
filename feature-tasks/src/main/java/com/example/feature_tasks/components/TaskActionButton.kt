package com.example.feature_tasks.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core_ui.theme.AmsiProFontFamily
import com.example.core_ui.theme.SmartTaskAppTheme
import com.example.core_ui.theme.spacing
import com.example.feature_tasks.R

@Composable
fun TaskActionButtons(
    onResolveClick: () -> Unit,
    onCantResolveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small)
    ) {
        Button(
            onClick = onResolveClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .weight(1f)
                .height(56.dp)
        ) {
            Text(
                text = stringResource(R.string.resolve),
                style = androidx.compose.ui.text.TextStyle(
                    fontFamily = AmsiProFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                ),
                color = Color.White
            )
        }

        // Can't Resolve Button
        Button(
            onClick = onCantResolveClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .weight(1f)
                .height(56.dp)
        ) {
            Text(
                text = stringResource(R.string.cant_resolve),
                style = androidx.compose.ui.text.TextStyle(
                    fontFamily = AmsiProFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                ),
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskActionButtonsPreview() {
    SmartTaskAppTheme {
        TaskActionButtons(
            onResolveClick = {},
            onCantResolveClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}