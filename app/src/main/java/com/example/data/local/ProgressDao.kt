package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress")
    fun getAllProgress(): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress WHERE languageId = :languageId")
    fun getProgressForLanguage(languageId: String): Flow<List<ProgressEntity>>
    
    @Query("SELECT * FROM progress WHERE challengeId = :challengeId LIMIT 1")
    suspend fun getProgressForChallenge(challengeId: String): ProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: ProgressEntity)
}
