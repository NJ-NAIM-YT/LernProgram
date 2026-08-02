package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val languageId: String,
    val challengeId: String,
    val completed: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
