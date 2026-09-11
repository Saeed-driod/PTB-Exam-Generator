package com.example.data.model

import com.squareup.moshi.JsonClass

enum class QuestionType {
    MCQ,
    SHORT,
    LONG
}

@JsonClass(generateAdapter = true)
data class Question(
    val id: String,
    val classLevel: Int, // 9, 10, 11, 12
    val subject: String,
    val chapterId: Int,
    val chapterName: String,
    val type: QuestionType,
    val questionText: String,
    val options: List<String>? = null, // Only for MCQs, size should be 4
    val correctAnswer: String, // Correct option index or answer summary
    val marks: Int,
    val category: String = "Textbook Exercise" // "Textbook Exercise", "Conceptual Question (CRQ)", "Comprehensive / Numerical"
)
