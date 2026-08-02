package com.example.data

import com.example.BuildConfig
import com.example.network.Content
import com.example.network.GenerateContentRequest
import com.example.network.GenerationConfig
import com.example.network.Part
import com.example.network.ResponseFormat
import com.example.network.ResponseFormatText
import com.example.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject

@Serializable
data class EvaluationResult(
    val success: Boolean,
    val feedback: String
)

object CodeEvaluator {
    suspend fun evaluateCode(concept: String, goal: String, code: String): EvaluationResult = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty()) {
            return@withContext EvaluationResult(false, "API Key is missing. Please configure it in Secrets.")
        }

        val prompt = """
            You are a helpful programming tutor. Evaluate the user's code based on the given concept and goal.
            Concept: $concept
            Goal: $goal
            User's Code:
            $code
            
            Determine if the code successfully achieves the goal and provide constructive feedback.
        """.trimIndent()

        val request = GenerateContentRequest(
            contents = listOf(
                Content(
                    parts = listOf(Part(text = prompt))
                )
            ),
            generationConfig = GenerationConfig(
                temperature = 0.2f,
                responseFormat = ResponseFormat(
                    text = ResponseFormatText(
                        mimeType = "application/json",
                        schema = buildJsonObject {
                            put("type", "OBJECT")
                            putJsonObject("properties") {
                                putJsonObject("success") {
                                    put("type", "BOOLEAN")
                                }
                                putJsonObject("feedback") {
                                    put("type", "STRING")
                                    put("description", "Constructive feedback on the code.")
                                }
                            }
                            putJsonObject("required") {
                                // this is not an array, it's an array of strings in JSON schema, we can omit it for now or use the right structure
                            }
                        }
                    )
                )
            )
        )

        try {
            // simpler config to avoid schema issues, we just ask for JSON
            val simpleRequest = GenerateContentRequest(
                contents = listOf(Content(parts = listOf(Part(text = prompt)))),
                generationConfig = GenerationConfig(
                    temperature = 0.2f,
                    responseFormat = ResponseFormat(text = ResponseFormatText(mimeType = "application/json"))
                )
            )
            val response = RetrofitClient.service.generateContent(apiKey, simpleRequest)
            val text = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
            if (text.isNotEmpty()) {
                Json { ignoreUnknownKeys = true }.decodeFromString<EvaluationResult>(text)
            } else {
                EvaluationResult(false, "No response from AI.")
            }
        } catch (e: Exception) {
            EvaluationResult(false, "Error: ${e.message}")
        }
    }
}
