package com.example.basdai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.basdai.BasdaiQuestion
import com.example.basdai.R
import com.example.basdai.data.SurveyResultEntity
import com.example.basdai.data.answers
import com.example.basdai.ui.formatSurveyDate

@Composable
internal fun ColumnScope.HistoryDetailScreen(
    result: SurveyResultEntity?,
    questions: List<BasdaiQuestion>,
    onBack: () -> Unit
) {
    Text(
        text = stringResource(R.string.history_detail_title),
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold
    )

    if (result == null) {
        Text(
            modifier = Modifier.weight(1f),
            text = stringResource(R.string.loading),
            style = MaterialTheme.typography.bodyLarge
        )
    } else {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(R.string.history_detail_date, formatSurveyDate(result.completedAt)),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(R.string.history_detail_score, result.basdai),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            result.answers.forEachIndexed { index, answer ->
                AnswerItem(
                    number = index + 1,
                    question = questions[index],
                    answer = answer
                )
            }
        }
    }

    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        onClick = onBack
    ) {
        Text(stringResource(R.string.button_back))
    }
}

@Composable
private fun AnswerItem(
    number: Int,
    question: BasdaiQuestion,
    answer: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(R.string.question_number, number),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(question.titleRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = stringResource(R.string.answer_value, answer),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.68f)
                )
            }
        }
    }
}
