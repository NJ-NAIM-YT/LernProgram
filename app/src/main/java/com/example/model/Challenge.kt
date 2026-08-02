package com.example.model

data class Challenge(
    val id: String,
    val languageId: String,
    val concept: String,
    val title: String,
    val description: String,
    val initialCode: String,
    val goal: String
)
