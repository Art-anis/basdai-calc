package com.example.basdai.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "survey_results")
internal data class SurveyResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val completedAt: Long,
    val q1: Float,
    val q2: Float,
    val q3: Float,
    val q4: Float,
    val q5: Float,
    val q6: Float,
    val basdai: Float
)

internal val SurveyResultEntity.answers: List<Float>
    get() = listOf(q1, q2, q3, q4, q5, q6)
