package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CodeEvaluator
import com.example.data.EvaluationResult
import com.example.data.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CodeLearnViewModel(private val repository: ProgressRepository) : ViewModel() {

    val allProgress = repository.allProgress.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun markChallengeCompleted(languageId: String, challengeId: String) {
        viewModelScope.launch {
            repository.markChallengeCompleted(languageId, challengeId)
        }
    }

    suspend fun evaluateCode(concept: String, goal: String, code: String): EvaluationResult {
        return CodeEvaluator.evaluateCode(concept, goal, code)
    }
}

class CodeLearnViewModelFactory(private val repository: ProgressRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CodeLearnViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CodeLearnViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
