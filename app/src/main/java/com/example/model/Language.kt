package com.example.model

data class Language(
    val id: String,
    val name: String,
    val creator: String,
    val year: Int,
    val description: String,
    val sampleCode: String,
    val useCases: List<String>
)
