package com.example.basdai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basdai.R
import java.util.Locale

@Composable
internal fun ColumnScope.ResultScreen(
    score: Float,
    onHome: () -> Unit,
    onBack: () -> Unit,
    onRestart: () -> Unit
) {
    val formattedScore = String.format(Locale.US, "%.1f", score)
    val interpretation = when {
        score < 2f -> stringResource(R.string.activity_low)
        score < 4f -> stringResource(R.string.activity_moderate)
        else -> stringResource(R.string.activity_high)
    }
    val resultColor = when {
        score < 2f -> Color(0xFF2E7D32)
        score < 4f -> Color(0xFF8A6D1D)
        else -> Color(0xFFB3261E)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.result_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = resultColor
                )
            }
            Box(
                modifier = Modifier.width(96.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = formattedScore,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    color = resultColor,
                    textAlign = TextAlign.End
                )
            }
        }
    }

    Spacer(modifier = Modifier.weight(1f))

    Text(
        text = stringResource(R.string.result_note),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )

    Button(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        onClick = onHome
    ) {
        Text(stringResource(R.string.button_home))
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(8.dp),
            onClick = onBack
        ) {
            Text(stringResource(R.string.button_back))
        }
        Button(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(8.dp),
            onClick = onRestart
        ) {
            Text(stringResource(R.string.button_restart))
        }
    }
}
