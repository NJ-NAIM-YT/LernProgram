package com.example.data

import com.example.model.Challenge

object ChallengeRepository {
    val challenges = listOf(
        // Python
        Challenge(
            id = "py_var_1",
            languageId = "python",
            concept = "Variables",
            title = "Hello Variables",
            description = "Create a variable named 'greeting' and assign it the string 'Hello, Python!'.",
            initialCode = "# Write your code here\n",
            goal = "The user should declare a variable 'greeting' containing 'Hello, Python!'."
        ),
        Challenge(
            id = "py_loop_1",
            languageId = "python",
            concept = "Loops",
            title = "Count to 5",
            description = "Write a for loop that prints the numbers from 1 to 5.",
            initialCode = "# Write your code here\n",
            goal = "The user should write a for loop printing 1, 2, 3, 4, 5."
        ),
        // JavaScript
        Challenge(
            id = "js_var_1",
            languageId = "javascript",
            concept = "Variables",
            title = "Let and Const",
            description = "Create a constant variable 'pi' with the value 3.14.",
            initialCode = "// Write your code here\n",
            goal = "The user should declare a const 'pi' with value 3.14."
        ),
        // Kotlin
        Challenge(
            id = "kt_func_1",
            languageId = "kotlin",
            concept = "Functions",
            title = "A Simple Function",
            description = "Write a function named 'add' that takes two Ints and returns their sum.",
            initialCode = "// Write your code here\n",
            goal = "The user should write a function add(a: Int, b: Int): Int that returns a + b."
        )
    )

    fun getChallengesForLanguage(languageId: String): List<Challenge> {
        return challenges.filter { it.languageId == languageId }
    }
    
    fun getChallenge(challengeId: String): Challenge? {
        return challenges.find { it.id == challengeId }
    }
}
