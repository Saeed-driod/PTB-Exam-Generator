package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.Chapter
import com.example.data.model.ExamPaper
import com.example.data.model.GradeClass
import com.example.data.model.Question
import com.example.data.model.Subject
import com.example.data.model.SyllabusData
import com.example.data.repository.TestRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class Screen {
    object Welcome : Screen()
    object SubjectSelection : Screen()
    object ChapterSelection : Screen()
    object TestCustomizer : Screen()
    data class ActiveExam(val paper: ExamPaper) : Screen()
    object History : Screen()
}

class ExamViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TestRepository
    val savedTests: StateFlow<List<ExamPaper>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = TestRepository(database.testDao())
        
        // Expose historical tests from local Room Database
        savedTests = repository.allTests.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    // Navigation State
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Welcome)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val screenHistory = mutableListOf<Screen>()

    // Selection States
    private val _selectedClass = MutableStateFlow<GradeClass?>(null)
    val selectedClass: StateFlow<GradeClass?> = _selectedClass.asStateFlow()

    private val _selectedSubject = MutableStateFlow<Subject?>(null)
    val selectedSubject: StateFlow<Subject?> = _selectedSubject.asStateFlow()

    private val _selectedChapters = MutableStateFlow<Set<Int>>(emptySet())
    val selectedChapters: StateFlow<Set<Int>> = _selectedChapters.asStateFlow()

    // Test Config States
    val numMcqs = MutableStateFlow(5)
    val numShortQs = MutableStateFlow(5)
    val numLongQs = MutableStateFlow(2)
    val useAi = MutableStateFlow(false)

    // Generation Loading State
    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    private val _generationError = MutableStateFlow<String?>(null)
    val generationError: StateFlow<String?> = _generationError.asStateFlow()

    // Active Quiz State
    private val _userAnswers = MutableStateFlow<Map<String, String>>(emptyMap()) // Maps question.id -> selected option index String ("0", "1"...)
    val userAnswers: StateFlow<Map<String, String>> = _userAnswers.asStateFlow()

    private val _showAnswerKey = MutableStateFlow(false)
    val showAnswerKey: StateFlow<Boolean> = _showAnswerKey.asStateFlow()

    fun navigateTo(screen: Screen) {
        screenHistory.add(_currentScreen.value)
        _currentScreen.value = screen
    }

    fun navigateBack() {
        if (screenHistory.isNotEmpty()) {
            _currentScreen.value = screenHistory.removeAt(screenHistory.size - 1)
        } else {
            _currentScreen.value = Screen.Welcome
        }
    }

    fun selectClass(grade: GradeClass) {
        _selectedClass.value = grade
        _selectedSubject.value = null
        _selectedChapters.value = emptySet()
        navigateTo(Screen.SubjectSelection)
    }

    fun selectSubject(subject: Subject) {
        _selectedSubject.value = subject
        _selectedChapters.value = emptySet()
        navigateTo(Screen.ChapterSelection)
    }

    fun toggleChapter(chapterId: Int) {
        val current = _selectedChapters.value
        if (current.contains(chapterId)) {
            _selectedChapters.value = current - chapterId
        } else {
            _selectedChapters.value = current + chapterId
        }
    }

    fun selectAllChapters(chapters: List<Chapter>) {
        _selectedChapters.value = chapters.map { it.id }.toSet()
    }

    fun clearChapterSelection() {
        _selectedChapters.value = emptySet()
    }

    fun proceedToCustomizer() {
        navigateTo(Screen.TestCustomizer)
    }

    fun selectMcqOption(questionId: String, optionIndex: String) {
        val current = _userAnswers.value.toMutableMap()
        current[questionId] = optionIndex
        _userAnswers.value = current
    }

    fun resetQuizState() {
        _userAnswers.value = emptyMap()
        _showAnswerKey.value = false
    }

    /**
     * Triggers construction representing curriculum exam paper.
     */
    fun generateTest() {
        val grade = _selectedClass.value ?: return
        val subject = _selectedSubject.value ?: return
        val chapters = _selectedChapters.value.toList()
        
        val chNames = subject.chapters
            .filter { chapters.contains(it.id) }
            .map { it.name }

        viewModelScope.launch {
            _isGenerating.value = true
            _generationError.value = null
            try {
                // Call repository helper
                val paper = repository.generateTest(
                    classLevel = grade.level,
                    subjectName = subject.name,
                    selectedChapters = chapters,
                    selectedChapterNames = chNames,
                    numMcqs = numMcqs.value,
                    numShortQs = numShortQs.value,
                    numLongQs = numLongQs.value,
                    useAi = useAi.value
                )
                
                resetQuizState()
                navigateTo(Screen.ActiveExam(paper))
            } catch (e: Exception) {
                _generationError.value = "Failed to generate test: ${e.localizedMessage}"
            } finally {
                _isGenerating.value = false
            }
        }
    }

    /**
     * Submits active exam to score multiple choice selection automatically and commits the state
     */
    fun submitExam(paper: ExamPaper) {
        // Calculate score from MCQs
        var score = 0
        paper.mcqs.forEach { mcq ->
            val userSel = _userAnswers.value[mcq.id]
            if (userSel != null && userSel == mcq.correctAnswer) {
                score += mcq.marks
            }
        }

        val updatedPaper = paper.copy(
            isAttempted = true,
            userSelectedAnswers = _userAnswers.value,
            userScore = score
        )

        // Save progress to both UI display state and historic Room storage
        viewModelScope.launch {
            repository.insertTest(updatedPaper)
            _showAnswerKey.value = true
            _currentScreen.value = Screen.ActiveExam(updatedPaper)
        }
    }

    fun deleteSavedTest(id: String) {
        viewModelScope.launch {
            repository.deleteTestById(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.deleteAllTests()
        }
    }

    fun toggleShowAnswerKey() {
        _showAnswerKey.value = !_showAnswerKey.value
    }
}
