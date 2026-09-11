package com.example.data.repository

import android.util.Log
import com.example.data.local.SavedTestEntity
import com.example.data.local.TestDao
import com.example.data.model.ExerciseQuestionGenerator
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

        val usedQuestionTexts = mutableSetOf<String>()

        // 1. First priority: Add distinct questions from the selected chapters (primaryPool)
        val shuffledPrimary = primaryPool.shuffled()
        for (q in shuffledPrimary) {
            val key = q.questionText.trim().lowercase()
            if (result.size < countRequired && !usedQuestionTexts.contains(key)) {
                usedQuestionTexts.add(key)
                result.add(q)
            }
        }

        // 2. Second priority (if more questions needed): Synthesize unique, non-repeating exercise and CRQ questions
        // for the selected chapters without ANY duplication!
        var synthIndex = 0
        val targetChapterCount = selectedChapters.size.coerceAtLeast(1)
        while (result.size < countRequired && synthIndex < 100) {
            val chIdx = synthIndex % targetChapterCount
            val chapterId = selectedChapters.getOrNull(chIdx) ?: 1
            val chapterName = selectedChapterNames.getOrNull(chIdx) ?: "Chapter $chapterId"

            val uniqueQ = ExerciseQuestionGenerator.generateUniqueExerciseQuestion(
                classLevel = classLevel,
                subjectName = subjectName,
                chapterId = chapterId,
                chapterName = chapterName,
                type = type,
                existingTexts = usedQuestionTexts,
                index = synthIndex
            )

            val key = uniqueQ.questionText.trim().lowercase()
            if (!usedQuestionTexts.contains(key)) {
                usedQuestionTexts.add(key)
                result.add(uniqueQ)
            }
            synthIndex++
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
