package com.example.data

import com.example.data.local.ProgressDao
import com.example.data.local.ProgressEntity
import kotlinx.coroutines.flow.Flow

class ProgressRepository(private val progressDao: ProgressDao) {
    val allProgress: Flow<List<ProgressEntity>> = progressDao.getAllProgress()

    fun getProgressForLanguage(languageId: String): Flow<List<ProgressEntity>> {
        return progressDao.getProgressForLanguage(languageId)
    }

    suspend fun markChallengeCompleted(languageId: String, challengeId: String) {
        val existing = progressDao.getProgressForChallenge(challengeId)
        if (existing == null) {
            progressDao.insertProgress(ProgressEntity(languageId = languageId, challengeId = challengeId, completed = true))
        } else if (!existing.completed) {
            progressDao.insertProgress(existing.copy(completed = true, timestamp = System.currentTimeMillis()))
        }
    }
}
