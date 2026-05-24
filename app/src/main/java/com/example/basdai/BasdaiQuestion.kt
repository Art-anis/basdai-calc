package com.example.basdai

import androidx.annotation.StringRes

internal data class BasdaiQuestion(
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int
)

internal val basdaiQuestions = listOf(
    BasdaiQuestion(R.string.question_fatigue_title, R.string.question_fatigue_description),
    BasdaiQuestion(R.string.question_spine_pain_title, R.string.question_spine_pain_description),
    BasdaiQuestion(R.string.question_joint_pain_title, R.string.question_joint_pain_description),
    BasdaiQuestion(R.string.question_enthesitis_title, R.string.question_enthesitis_description),
    BasdaiQuestion(R.string.question_stiffness_severity_title, R.string.question_stiffness_severity_description),
    BasdaiQuestion(R.string.question_stiffness_duration_title, R.string.question_stiffness_duration_description)
)
