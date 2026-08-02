package com.example

import android.app.Application
import com.example.data.ProgressRepository
import com.example.data.local.AppDatabase

class CodeLearnApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val progressRepository by lazy { ProgressRepository(database.progressDao()) }
}
