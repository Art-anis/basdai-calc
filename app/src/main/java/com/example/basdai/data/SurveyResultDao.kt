package com.example.basdai.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
internal interface SurveyResultDao {
    @Insert
    suspend fun insert(result: SurveyResultEntity): Long

    @Query("SELECT * FROM survey_results ORDER BY completedAt DESC")
    fun observeAll(): Flow<List<SurveyResultEntity>>

    @Query("SELECT * FROM survey_results WHERE id = :id")
    fun observeById(id: Long): Flow<SurveyResultEntity?>
}
