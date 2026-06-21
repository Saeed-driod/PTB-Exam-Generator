package com.example.data.repository

import android.util.Log
import com.example.data.local.SavedTestEntity
import com.example.data.local.TestDao
import com.example.data.model.ExamPaper
import com.example.data.model.Question
import com.example.data.model.QuestionType
import com.example.data.model.SyllabusData
import com.example.data.network.GeminiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class TestRepository(private val testDao: TestDao) {

    // Fetch all previously saved exams from database
    val allTests: Flow<List<ExamPaper>> = testDao.getAllTests().map { entities ->
        entities.map { it.examPaper }
    }

    suspend fun insertTest(paper: ExamPaper) {
        testDao.insertTest(
            SavedTestEntity(
                id = paper.id,
                title = paper.title,
                classLevel = paper.classLevel,
                subjectName = paper.subjectName,
                generatedAt = paper.generatedAt,
                totalMarks = paper.totalMarks,
                examPaper = paper
            )
        )
    }

    suspend fun getTestById(id: String): ExamPaper? {
        return testDao.getTestById(id)?.examPaper
    }

    suspend fun deleteTestById(id: String) {
        testDao.deleteTestById(id)
    }

    suspend fun deleteAllTests() {
        testDao.deleteAllTests()
    }

    /**
     * High-reliability Local/Offline Test Generator
     * Filters questions from SyllabusData.questionBank based on selection parameters.
     * Reuses or synthesizes questions if pool size is smaller than requested count.
     */
    fun generateLocalTest(
        classLevel: Int,
        subjectName: String,
        selectedChapters: List<Int>,
        selectedChapterNames: List<String>,
        numMcqs: Int,
        numShortQs: Int,
        numLongQs: Int
    ): ExamPaper {
        val totalMarks = (numMcqs * 1) + (numShortQs * 2) + (numLongQs * 5)
        
        // Filter question bank for match
        val matchedQuestions = SyllabusData.questionBank.filter { q ->
            q.classLevel == classLevel &&
            q.subject.lowercase() == subjectName.lowercase() &&
            selectedChapters.contains(q.chapterId)
        }

        val mcqPool = matchedQuestions.filter { it.type == QuestionType.MCQ }
        val shortPool = matchedQuestions.filter { it.type == QuestionType.SHORT }
        val longPool = matchedQuestions.filter { it.type == QuestionType.LONG }

        // Fallback pools if selected chapters don't have enough questions: expand search to the entire subject
        val subjectQuestions = SyllabusData.questionBank.filter { q ->
            q.classLevel == classLevel && q.subject.lowercase() == subjectName.lowercase()
        }
        val fallbackMcqs = subjectQuestions.filter { it.type == QuestionType.MCQ }
        val fallbackShorts = subjectQuestions.filter { it.type == QuestionType.SHORT }
        val fallbackLongs = subjectQuestions.filter { it.type == QuestionType.LONG }

        // Compile final collections
        val finalMcqs = selectOrTemplateQuestions(mcqPool, fallbackMcqs, numMcqs, QuestionType.MCQ, classLevel, subjectName, selectedChapters, selectedChapterNames)
        val finalShorts = selectOrTemplateQuestions(shortPool, fallbackShorts, numShortQs, QuestionType.SHORT, classLevel, subjectName, selectedChapters, selectedChapterNames)
        val finalLongs = selectOrTemplateQuestions(longPool, fallbackLongs, numLongQs, QuestionType.LONG, classLevel, subjectName, selectedChapters, selectedChapterNames)

        val chNames = selectedChapterNames.ifEmpty { listOf("General Syllabus") }
        val title = "Class $classLevel - $subjectName Terminal Quiz"

        return ExamPaper(
            title = title,
            classLevel = classLevel,
            subjectName = subjectName,
            selectedChapters = selectedChapters,
            selectedChapterNames = chNames,
            totalMarks = totalMarks,
            mcqs = finalMcqs,
            shortQuestions = finalShorts,
            longQuestions = finalLongs,
            isAiGenerated = false
         )
    }

    private fun selectOrTemplateQuestions(
        primaryPool: List<Question>,
        fallbackPool: List<Question>,
        countRequired: Int,
        type: QuestionType,
        classLevel: Int,
        subjectName: String,
        selectedChapters: List<Int>,
        selectedChapterNames: List<String>
    ): List<Question> {
        val result = mutableListOf<Question>()
        if (countRequired <= 0) return result

        val activePool = primaryPool.ifEmpty { fallbackPool }
        
        if (activePool.isNotEmpty()) {
            val shuffled = activePool.shuffled()
            for (i in 0 until countRequired) {
                val baseQuestion = shuffled[i % shuffled.size]
                // Clone question to ensure unique ID if repeating
                result.add(
                    baseQuestion.copy(
                        id = "${baseQuestion.id}_copy_${i}_${UUID.randomUUID().toString().take(4)}"
                    )
                )
            }
        } else {
            // Synthesize standard templates dynamically if question database holds no data for this subject
            val chapterId = selectedChapters.firstOrNull() ?: 1
            val chapterName = selectedChapterNames.firstOrNull() ?: "Chapter $chapterId"
            
            for (i in 1..countRequired) {
                when (type) {
                    QuestionType.MCQ -> {
                        result.add(
                            Question(
                                id = "synth_mcq_${classLevel}_${subjectName}_${chapterId}_$i",
                                classLevel = classLevel,
                                subject = subjectName,
                                chapterId = chapterId,
                                chapterName = chapterName,
                                type = QuestionType.MCQ,
                                questionText = "This is a customized multiple-choice practice question $i for $subjectName (Chapter: $chapterName)?",
                                options = listOf("Standard Option A", "Standard Option B", "Standard Option C", "Standard Option D"),
                                correctAnswer = "0",
                                marks = 1
                            )
                        )
                    }
                    QuestionType.SHORT -> {
                        result.add(
                            Question(
                                id = "synth_short_${classLevel}_${subjectName}_${chapterId}_$i",
                                classLevel = classLevel,
                                subject = subjectName,
                                chapterId = chapterId,
                                chapterName = chapterName,
                                type = QuestionType.SHORT,
                                questionText = "Explain the fundamental principles of $subjectName related to $chapterName (Short Practice Q$i).",
                                correctAnswer = "This is a standard template answer for short question $i. In PTB exams, students are expected to write 2-3 concise lines describing the law, formula, and units.",
                                marks = 2
                            )
                        )
                    }
                    QuestionType.LONG -> {
                        result.add(
                            Question(
                                id = "synth_long_${classLevel}_${subjectName}_${chapterId}_$i",
                                classLevel = classLevel,
                                subject = subjectName,
                                chapterId = chapterId,
                                chapterName = chapterName,
                                type = QuestionType.LONG,
                                questionText = "Draft a comprehensive essay detailing $chapterName concept $i within $subjectName. Include diagrams and mathematical derivations where necessary.",
                                correctAnswer = "This is a comprehensive PTB answer guideline. Long answers should contain: 1. Introduction, 2. Diagram / Apparatus, 3. Mathematical Equation, 4. Conclusion. This template represents active curriculum standards.",
                                marks = 5
                            )
                        )
                    }
                }
            }
        }
        return result
    }

    /**
     * Triggers AI or fallback generation depending on parameters
     */
    suspend fun generateTest(
        classLevel: Int,
        subjectName: String,
        selectedChapters: List<Int>,
        selectedChapterNames: List<String>,
        numMcqs: Int,
        numShortQs: Int,
        numLongQs: Int,
        useAi: Boolean
    ): ExamPaper {
        if (useAi && GeminiService.isApiKeyConfigured()) {
            val totalMarks = (numMcqs * 1) + (numShortQs * 2) + (numLongQs * 5)
            val aiPaper = GeminiService.generateExamWithAi(
                classLevel, subjectName, selectedChapters, selectedChapterNames,
                totalMarks, numMcqs, numShortQs, numLongQs
            )
            if (aiPaper != null) {
                // Save immediately to history
                insertTest(aiPaper)
                return aiPaper
            }
        }
        
        // Fallback to high reliability local generator
        val localPaper = generateLocalTest(
            classLevel, subjectName, selectedChapters, selectedChapterNames,
            numMcqs, numShortQs, numLongQs
        )
        insertTest(localPaper)
        return localPaper
    }
}
