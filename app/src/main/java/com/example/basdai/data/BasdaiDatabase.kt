package com.example.basdai.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SurveyResultEntity::class],
    version = 1,
    exportSchema = false
)
internal abstract class BasdaiDatabase : RoomDatabase() {
    abstract fun surveyResultDao(): SurveyResultDao

    companion object {
        @Volatile
        private var instance: BasdaiDatabase? = null

        fun getInstance(context: Context): BasdaiDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    BasdaiDatabase::class.java,
                    "basdai.db"
                ).build().also { instance = it }
            }
    }
}
