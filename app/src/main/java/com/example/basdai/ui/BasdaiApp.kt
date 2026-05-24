package com.example.basdai.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.basdai.basdaiQuestions
import com.example.basdai.calculateBasdai
import com.example.basdai.data.BasdaiDatabase
import com.example.basdai.data.SurveyResultEntity
import com.example.basdai.ui.components.Header
import com.example.basdai.ui.screens.HistoryDetailScreen
import com.example.basdai.ui.screens.HistoryScreen
import com.example.basdai.ui.screens.HomeScreen
import com.example.basdai.ui.screens.QuestionScreen
import com.example.basdai.ui.screens.ResultScreen
import com.example.basdai.ui.theme.BasdaiTheme
import kotlinx.coroutines.launch

@Composable
internal fun BasdaiApp() {
    val context = LocalContext.current
    val surveyResultDao = remember(context) {
        BasdaiDatabase.getInstance(context).surveyResultDao()
    }
    val scope = rememberCoroutineScope()
    val questions = remember { basdaiQuestions }
    val scores = remember { mutableStateListOf(5f, 5f, 5f, 5f, 5f, 5f) }
    var currentStep by remember { mutableIntStateOf(0) }
    var destination by remember { mutableStateOf<BasdaiDestination>(BasdaiDestination.Home) }

    Scaffold { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (val currentDestination = destination) {
                    BasdaiDestination.Home -> HomeScreen(
                        onStartSurvey = {
                            for (index in scores.indices) {
                                scores[index] = 5f
                            }
                            currentStep = 0
                            destination = BasdaiDestination.Survey
                        },
                        onOpenHistory = {
                            destination = BasdaiDestination.History
                        }
                    )

                    BasdaiDestination.Survey -> {
                        Header()
                        QuestionScreen(
                            number = currentStep + 1,
                            totalQuestions = questions.size,
                            question = questions[currentStep],
                            value = scores[currentStep],
                            onValueChange = { scores[currentStep] = it },
                            onBack = {
                                if (currentStep > 0) {
                                    currentStep--
                                } else {
                                    destination = BasdaiDestination.Home
                                }
                            },
                            onNext = {
                                if (currentStep == questions.lastIndex) {
                                    destination = BasdaiDestination.Result(calculateBasdai(scores))
                                } else {
                                    currentStep++
                                }
                            },
                            canGoBack = true
                        )
                    }

                    is BasdaiDestination.Result -> {
                        Header()
                        ResultScreen(
                            score = currentDestination.score,
                            onHome = {
                                val result = scores.toSurveyResultEntity(currentDestination.score)
                                destination = BasdaiDestination.Home
                                scope.launch {
                                    surveyResultDao.insert(result)
                                }
                            },
                            onBack = {
                                currentStep = questions.lastIndex
                                destination = BasdaiDestination.Survey
                            },
                            onRestart = {
                                for (index in scores.indices) {
                                    scores[index] = 5f
                                }
                                currentStep = 0
                                destination = BasdaiDestination.Survey
                            }
                        )
                    }

                    BasdaiDestination.History -> {
                        val results by surveyResultDao.observeAll().collectAsState(initial = emptyList())
                        Header()
                        HistoryScreen(
                            results = results,
                            onBack = { destination = BasdaiDestination.Home },
                            onResultClick = { id ->
                                destination = BasdaiDestination.HistoryDetail(id)
                            }
                        )
                    }

                    is BasdaiDestination.HistoryDetail -> {
                        val result by surveyResultDao
                            .observeById(currentDestination.resultId)
                            .collectAsState(initial = null)
                        Header()
                        HistoryDetailScreen(
                            result = result,
                            questions = questions,
                            onBack = { destination = BasdaiDestination.History }
                        )
                    }
                }
            }
        }
    }
}

private sealed interface BasdaiDestination {
    data object Home : BasdaiDestination
    data object Survey : BasdaiDestination
    data object History : BasdaiDestination
    data class Result(val score: Float) : BasdaiDestination
    data class HistoryDetail(val resultId: Long) : BasdaiDestination
}

private fun List<Float>.toSurveyResultEntity(score: Float): SurveyResultEntity =
    SurveyResultEntity(
        completedAt = System.currentTimeMillis(),
        q1 = this[0],
        q2 = this[1],
        q3 = this[2],
        q4 = this[3],
        q5 = this[4],
        q6 = this[5],
        basdai = score
    )

@Preview(showBackground = true)
@Composable
private fun BasdaiAppPreview() {
    BasdaiTheme {
        BasdaiApp()
    }
}
