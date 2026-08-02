package com.example.data

import com.example.model.Language

object LanguageRepository {
    val languages = listOf(
        Language(
            id = "python",
            name = "Python",
            creator = "Guido van Rossum",
            year = 1991,
            description = "Python is a high-level, interpreted, general-purpose programming language. Its design philosophy emphasizes code readability with the use of significant indentation.",
            sampleCode = "def greet(name):\n    print(f'Hello, {name}!')\n\ngreet('World')",
            useCases = listOf("Web Development", "Data Science", "Machine Learning", "Automation")
        ),
        Language(
            id = "kotlin",
            name = "Kotlin",
            creator = "JetBrains",
            year = 2011,
            description = "Kotlin is a cross-platform, statically typed, general-purpose programming language with type inference. Kotlin is designed to interoperate fully with Java, and the JVM version of Kotlin's standard library depends on the Java Class Library.",
            sampleCode = "fun main() {\n    val name = \"World\"\n    println(\"Hello, \$name!\")\n}",
            useCases = listOf("Android Development", "Server-side", "Web Development")
        ),
        Language(
            id = "javascript",
            name = "JavaScript",
            creator = "Brendan Eich",
            year = 1995,
            description = "JavaScript is a high-level, often just-in-time compiled language that conforms to the ECMAScript standard. It has dynamic typing, prototype-based object-orientation, and first-class functions.",
            sampleCode = "function greet(name) {\n    console.log(`Hello, \${name}!`);\n}\n\ngreet('World');",
            useCases = listOf("Frontend Web", "Backend (Node.js)", "Mobile Apps")
        ),
        Language(
            id = "java",
            name = "Java",
            creator = "James Gosling",
            year = 1995,
            description = "Java is a high-level, class-based, object-oriented programming language that is designed to have as few implementation dependencies as possible.",
            sampleCode = "class HelloWorld {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, World!\"); \n    }\n}",
            useCases = listOf("Enterprise Software", "Android Development", "Big Data")
        ),
        Language(
            id = "cpp",
            name = "C++",
            creator = "Bjarne Stroustrup",
            year = 1985,
            description = "C++ is a high-level general-purpose programming language created as an extension of the C programming language, or 'C with Classes'.",
            sampleCode = "#include <iostream>\n\nint main() {\n    std::cout << \"Hello, World!\" << std::endl;\n    return 0;\n}",
            useCases = listOf("Game Development", "Systems Programming", "High-Performance Applications")
        ),
        Language(
            id = "swift",
            name = "Swift",
            creator = "Apple",
            year = 2014,
            description = "Swift is a general-purpose, multi-paradigm, compiled programming language developed by Apple Inc. and the open-source community.",
            sampleCode = "let name = \"World\"\nprint(\"Hello, \\(name)!\")",
            useCases = listOf("iOS Development", "macOS Development", "Server-side")
        )
    )

    fun getLanguage(id: String): Language? {
        return languages.find { it.id == id }
    }
}
