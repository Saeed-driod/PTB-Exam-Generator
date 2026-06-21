package com.example.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ExamPaper(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val classLevel: Int,
    val subjectName: String,
    val selectedChapters: List<Int>,
    val selectedChapterNames: List<String>,
    val totalMarks: Int,
    val mcqs: List<Question> = emptyList(),
    val shortQuestions: List<Question> = emptyList(),
    val longQuestions: List<Question> = emptyList(),
    val generatedAt: Long = System.currentTimeMillis(),
    val timeAllowedMinutes: Int = 30,
    val isAttempted: Boolean = false,
    val userSelectedAnswers: Map<String, String> = emptyMap(), // Maps question.id to selected option index String "0", "1"...
    val userScore: Int = 0,
    val isAiGenerated: Boolean = false
)
