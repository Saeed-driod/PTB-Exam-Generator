package com.example.ui.screens

import android.content.Context
import android.text.format.DateUtils
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.data.network.GeminiService
import com.example.ui.viewmodel.ExamViewModel
import com.example.ui.viewmodel.Screen
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ConfigStepper(currentScreen: Screen, viewModel: ExamViewModel) {
    val step = when (currentScreen) {
        is Screen.SubjectSelection -> 1
        is Screen.ChapterSelection -> 2
        is Screen.TestCustomizer -> 3
        else -> 0
    }
    if (step == 0) return

    val stepText = when (step) {
        1 -> "SUBJECTS"
        2 -> "CHAPTERS"
        3 -> "CUSTOMIZE"
        else -> ""
    }

    val selectedClass by viewModel.selectedClass.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()

    val subtitle = when (currentScreen) {
        is Screen.SubjectSelection -> selectedClass?.displayName ?: ""
        is Screen.ChapterSelection -> "${selectedClass?.displayName} • ${selectedSubject?.name ?: ""}"
        is Screen.TestCustomizer -> "${selectedClass?.displayName} • ${selectedSubject?.name ?: ""}"
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Step 1
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (step >= 1) MaterialTheme.colorScheme.primary 
                            else MaterialTheme.colorScheme.surfaceVariant
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "1",
                        color = if (step >= 1) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(2.dp)
                        .background(
                            if (step >= 2) MaterialTheme.colorScheme.primary 
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        )
                )
                // Step 2
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (step >= 2) MaterialTheme.colorScheme.primary 
                            else MaterialTheme.colorScheme.surfaceVariant
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "2",
                        color = if (step >= 2) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(2.dp)
                        .background(
                            if (step >= 3) MaterialTheme.colorScheme.primary 
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        )
                )
                // Step 3
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (step >= 3) MaterialTheme.colorScheme.primary 
                            else MaterialTheme.colorScheme.surfaceVariant
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "3",
                        color = if (step >= 3) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = stepText,
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 1.2.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainExamAppScreen(viewModel: ExamViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val savedTests by viewModel.savedTests.collectAsState()

    val selectedClass by viewModel.selectedClass.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = when (currentScreen) {
                                Screen.Welcome -> "PTB Board Exam Generator"
                                Screen.SubjectSelection -> "Select Subject"
                                Screen.ChapterSelection -> "Syllabus Chapters"
                                Screen.TestCustomizer -> "Configure Exam"
                                is Screen.ActiveExam -> "Board Assessment"
                                Screen.History -> "Historical Records"
                            },
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 19.sp,
                            color = Color(0xFF1E293B)
                        )
                        if (currentScreen != Screen.Welcome && currentScreen != Screen.History) {
                            val activeSub = selectedSubject?.name ?: "Syllabus Setup"
                            val activeClass = selectedClass?.displayName ?: ""
                            Text(
                                text = if (activeClass.isNotEmpty()) "$activeSub • $activeClass" else activeSub,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    if (currentScreen != Screen.Welcome) {
                        IconButton(onClick = { viewModel.navigateBack() }) {
                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Go Back",
                                tint = Color(0xFF1E293B)
                            )
                        }
                    }
                },
                actions = {
                    if (currentScreen != Screen.History && currentScreen != Screen.Welcome) {
                        IconButton(onClick = { viewModel.navigateTo(Screen.History) }) {
                            Icon(
                                Icons.Default.History,
                                contentDescription = "Exam Records",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color(0xFF1E293B)
                ),
                modifier = Modifier.border(0.dp, Color.Transparent)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            // Include Stepper
            ConfigStepper(currentScreen = currentScreen, viewModel = viewModel)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                AnimatedContent(
                    targetState = currentScreen,
                    transitionSpec = {
                        fadeIn() togetherWith fadeOut()
                    },
                    label = "ScreenTransition"
                ) { targetScreen ->
                    when (targetScreen) {
                        is Screen.Welcome -> WelcomeScreen(viewModel, savedTests)
                        is Screen.SubjectSelection -> SubjectSelectionScreen(viewModel)
                        is Screen.ChapterSelection -> ChapterSelectionScreen(viewModel)
                        is Screen.TestCustomizer -> TestCustomizerScreen(viewModel)
                        is Screen.ActiveExam -> ActiveExamScreen(viewModel, targetScreen.paper)
                        is Screen.History -> HistoryScreen(viewModel, savedTests)
                    }
                }
            }
        }
    }
}

// ==========================================
// 1. WELCOME / CLASS SELECTION SCREEN
// ==========================================
@Composable
fun WelcomeScreen(viewModel: ExamViewModel, savedTests: List<ExamPaper>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Academic Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.tertiary
                                )
                            )
                        )
                        .padding(24.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "PUNJAB TEXTBOOK BOARD",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.5.sp,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Curriculum Test & Paper Engineering System",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                            lineHeight = 28.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Generate local board-styled exams with answer keys instantly. Supports grades 9th to 12th math and sciences.",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        // Quick Stats / History access Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(Screen.History) }
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                        RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.History,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1.0f)) {
                        Text(
                            text = "Historical Practice Papers",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color(0xFF1E293B)
                        )
                        Text(
                            text = if (savedTests.isEmpty()) "No papers saved yet. Start testing!" else "${savedTests.size} papers generated locally.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = "Open History",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Section header
        item {
            Text(
                text = "Select Student Class Level",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                color = Color(0xFF1E293B),
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
        }

        // Class grid options
        items(SyllabusData.grades) { grade ->
            ClassCard(grade = grade, onSelect = { viewModel.selectClass(grade) })
        }
    }
}

@Composable
fun ClassCard(grade: GradeClass, onSelect: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("class_${grade.level}_card")
            .clickable { onSelect() }
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${grade.level}",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = grade.displayName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1E293B)
                )
                Text(
                    text = "${grade.subjects.size} Core Subjects available (${grade.subjects.take(4).joinToString { it.name }} etc.)",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = "Select Class",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// ==========================================
// 2. SUBJECT SELECTION SCREEN
// ==========================================
@Composable
fun SubjectSelectionScreen(viewModel: ExamViewModel) {
    val selectedClass by viewModel.selectedClass.collectAsState()
    val subjects = selectedClass?.subjects ?: emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Breadcrumb
        Text(
            text = "Home  >  ${selectedClass?.displayName ?: ""}",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Text(
            text = "Select Course Subject",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 20.sp,
            color = Color(0xFF1E293B),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(subjects) { subject ->
                SubjectCard(subject = subject, onSelect = { viewModel.selectSubject(subject) })
            }
        }
    }
}

@Composable
fun SubjectCard(subject: Subject, onSelect: () -> Unit) {
    val context = LocalContext.current
    val icon = when (subject.iconName) {
        "physics" -> Icons.Outlined.Thunderstorm
        "chemistry" -> Icons.Outlined.Science
        "math" -> Icons.Outlined.Calculate
        "computer" -> Icons.Outlined.Computer
        "biology" -> Icons.Outlined.Biotech
        "english" -> Icons.Outlined.Translate
        "urdu" -> Icons.Outlined.Edit
        "quran" -> Icons.Outlined.AutoStories
        "islamiat" -> Icons.Outlined.ImportContacts
        "pak_studies" -> Icons.Outlined.Public
        else -> Icons.Outlined.MenuBook
    }

    // Dynamic professional badges based on subject type
    val (bgColor, tintColor) = when (subject.iconName) {
        "physics" -> Pair(Color(0xFFEFF6FF), Color(0xFF2563EB)) // Blue
        "chemistry" -> Pair(Color(0xFFFAF5FF), Color(0xFF7C3AED)) // Purple
        "math" -> Pair(Color(0xFFFFF7ED), Color(0xFFEA580C)) // Orange
        "computer" -> Pair(Color(0xFFECFDF5), Color(0xFF059669)) // Emerald
        "biology" -> Pair(Color(0xFFFFF1F2), Color(0xFFE11D48)) // Rose
        "english" -> Pair(Color(0xFFF5F3FF), Color(0xFF6D28D9)) // Indigo/Violet
        "urdu" -> Pair(Color(0xFFFEF2F2), Color(0xFFB91C1C)) // Crimson Red
        "quran" -> Pair(Color(0xFFECFDF5), Color(0xFF047857)) // Emerald Green
        "islamiat" -> Pair(Color(0xFFFFFBEB), Color(0xFFB45309)) // Amber/Gold
        "pak_studies" -> Pair(Color(0xFFF0FDF4), Color(0xFF16A34A)) // Green
        else -> Pair(Color(0xFFF1F5F9), Color(0xFF475569)) // Slate
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tintColor,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subject.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1E293B)
                )
                Text(
                    text = "${subject.chapters.size} Syllabus Chapters available",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = "Forward",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// ==========================================
// 3. CHAPTER SELECTION SCREEN
// ==========================================
@Composable
fun ChapterSelectionScreen(viewModel: ExamViewModel) {
    val selectedClass by viewModel.selectedClass.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val selectedChapters by viewModel.selectedChapters.collectAsState()

    val chapters = selectedSubject?.chapters ?: emptyList()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Breadcrumbs
            Text(
                text = "Home > ${selectedClass?.displayName ?: ""} > ${selectedSubject?.name ?: ""}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Text(
                text = "Syllabus Areas",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                color = Color(0xFF1E293B)
            )
            Text(
                text = "Choose which chapters from the textbook syllabus to include on the exam paper.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Select all / clear buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Button(
                    onClick = { viewModel.selectAllChapters(chapters) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Select All Chapters", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
                OutlinedButton(
                    onClick = { viewModel.clearChapterSelection() },
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear Selection", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(bottom = 72.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(chapters) { chapter ->
                    val isChecked = selectedChapters.contains(chapter.id)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleChapter(chapter.id) }
                            .border(
                                1.dp,
                                if (isChecked) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                                RoundedCornerShape(16.dp)
                            ),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isChecked) MaterialTheme.colorScheme.primary.copy(alpha = 0.04f)
                            else Color.White
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { viewModel.toggleChapter(chapter.id) }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "CHAPTER ${chapter.id}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = chapter.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Floating Action Button to proceed, shown when at least 1 chapter is checked
        if (selectedChapters.isNotEmpty()) {
            ExtendedFloatingActionButton(
                text = { Text("Configure Test (${selectedChapters.size})", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.Check, contentDescription = null) },
                onClick = { viewModel.proceedToCustomizer() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
                    .testTag("configure_test_fab")
            )
        }
    }
}

// ==========================================
// 4. TEST CUSTOMIZER SCREEN
// ==========================================
@Composable
fun TestCustomizerScreen(viewModel: ExamViewModel) {
    val selectedClass by viewModel.selectedClass.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val selectedChapters by viewModel.selectedChapters.collectAsState()
    
    val numMcqs by viewModel.numMcqs.collectAsState()
    val numShortQs by viewModel.numShortQs.collectAsState()
    val numLongQs by viewModel.numLongQs.collectAsState()
    val useAi by viewModel.useAi.collectAsState()

    val isGenerating by viewModel.isGenerating.collectAsState()
    val errorMsg by viewModel.generationError.collectAsState()

    val hasApiKey = remember { GeminiService.isApiKeyConfigured() }

    val totalMarks = (numMcqs * 1) + (numShortQs * 2) + (numLongQs * 5)
    val totalTime = (numMcqs * 1) + (numShortQs * 3) + (numLongQs * 10) // Approx solving timer index

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Headers
        item {
            Text(
                text = "Customize Test Paper Structure",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                color = Color(0xFF1E293B)
            )
            Text(
                text = "Provide numbers of target questions. Marks are calculated instantly in dynamic board layout.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Selected Scope Review Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        RoundedCornerShape(20.dp)
                    )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "SCHEME SPECIFICATIONS",
                        fontWeight = FontWeight.Black,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${selectedClass?.displayName} • ${selectedSubject?.name}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Scope: ${selectedChapters.size} Chapters included.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(Color(0xFFECFDF5), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF059669),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Authentic Textbook Exercises & Conceptual (CRQ/SLO) Bank",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF065F46)
                        )
                    }
                }
            }
        }

        // Quick Marks Presets
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "BOARD EXAM PATTERN PRESETS",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = 0.5.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // 50 Marks preset (10 MCQs, 10 Short, 4 Long)
                    OutlinedButton(
                        onClick = {
                            viewModel.numMcqs.value = 10
                            viewModel.numShortQs.value = 10
                            viewModel.numLongQs.value = 4
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = if (totalMarks == 50) ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        ) else ButtonDefaults.outlinedButtonColors()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("50 Marks", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("10MCQ • 10SQ • 4LQ", fontSize = 9.sp, color = MaterialTheme.colorScheme.outline)
                        }
                    }

                    // 25 Marks preset (5 MCQs, 5 Short, 2 Long)
                    OutlinedButton(
                        onClick = {
                            viewModel.numMcqs.value = 5
                            viewModel.numShortQs.value = 5
                            viewModel.numLongQs.value = 2
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = if (totalMarks == 25) ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        ) else ButtonDefaults.outlinedButtonColors()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("25 Marks", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("5MCQ • 5SQ • 2LQ", fontSize = 9.sp, color = MaterialTheme.colorScheme.outline)
                        }
                    }

                    // 75 Marks preset (15 MCQs, 15 Short, 6 Long)
                    OutlinedButton(
                        onClick = {
                            viewModel.numMcqs.value = 15
                            viewModel.numShortQs.value = 15
                            viewModel.numLongQs.value = 6
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = if (totalMarks == 75) ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        ) else ButtonDefaults.outlinedButtonColors()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("75 Marks", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("15MCQ • 15SQ • 6LQ", fontSize = 9.sp, color = MaterialTheme.colorScheme.outline)
                        }
                    }
                }
            }
        }

        // Marks Display
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)), // Soft blue
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        Color(0xFFBFDBFE), // border blue
                        RoundedCornerShape(20.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TOTAL TEST SCORE WEIGHT",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E3A8A).copy(alpha = 0.8f),
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "$totalMarks Marks",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1E3A8A)
                        )
                    }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.border(1.dp, Color(0xFFDBEAFE), RoundedCornerShape(10.dp))
                    ) {
                        Text(
                            text = "$totalTime mins",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            color = Color(0xFF1D4ED8),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // Q1: MCQs
        item {
            QuestionSelectorBlock(
                title = "Section-A (Textbook Exercise MCQs)",
                subText = "1 mark each • Standard textbook objective questions",
                count = numMcqs,
                iconBg = Color(0xFFEFF6FF), // blue
                iconText = Color(0xFF2563EB),
                iconLabel = "A/B",
                onValueChange = { viewModel.numMcqs.value = it }
            )
        }

        // Q2: Short Qs
        item {
            QuestionSelectorBlock(
                title = "Section-B (Conceptual & Constructive CRQs)",
                subText = "2 marks each • Review questions & SLO short responses",
                count = numShortQs,
                iconBg = Color(0xFFFFF7ED), // orange/amber
                iconText = Color(0xFFEA580C),
                iconLabel = "Q?",
                onValueChange = { viewModel.numShortQs.value = it }
            )
        }

        // Q3: Long Qs
        item {
            QuestionSelectorBlock(
                title = "Section-C (Comprehensive & Numericals)",
                subText = "5 marks each • Detailed derivations & exercise problems",
                count = numLongQs,
                iconBg = Color(0xFFFAF5FF), // purple
                iconText = Color(0xFF7C3AED),
                iconLabel = "PP",
                onValueChange = { viewModel.numLongQs.value = it }
            )
        }

        // AI Sparkle Generation panel
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        if (useAi) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
                        else MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                        RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = if (useAi) Color(0xFFF59E0B) else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Gen-AI Syllabus Expansion",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color(0xFF1E293B)
                            )
                        }
                        Switch(
                            checked = useAi,
                            onCheckedChange = { viewModel.useAi.value = it }
                        )
                    }
                    Text(
                        text = "Generates advanced board questions styled with correct schemes using Gemini AI REST service.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    if (useAi && !hasApiKey) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Info,
                                    contentDescription = "Key missing",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Developer API key not detected in env. Fallback offline bank will trigger.",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }
            }
        }

        // Error log
        if (!errorMsg.isNullOrEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = errorMsg!!,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        // GENERATE BUTTON
        item {
            Button(
                onClick = { viewModel.generateTest() },
                enabled = !isGenerating && totalMarks > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("generate_test_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                if (isGenerating) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("ENGINEERING TEST PAPER...")
                } else {
                    Icon(Icons.Default.Build, contentDescription = null)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("GENERATE EXAM PAPER", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun QuestionSelectorBlock(
    title: String,
    subText: String,
    count: Int,
    iconBg: Color,
    iconText: Color,
    iconLabel: String,
    onValueChange: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                RoundedCornerShape(20.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1.0f)
            ) {
                // Dynamic Left Badge
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = iconLabel,
                        color = iconText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = subText,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = { if (count > 0) onValueChange(count - 1) },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = Color(0xFF475569))
                }
                Text(
                    text = "$count",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    modifier = Modifier.widthIn(min = 24.dp),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF1E293B)
                )
                IconButton(
                    onClick = { if (count < 15) onValueChange(count + 1) },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color(0xFFEFF6FF)
                    )
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Increase", tint = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

// ==========================================
// 5. ACTIVE EXAM / TEST VIEW
// ==========================================
@Composable
fun ActiveExamScreen(viewModel: ExamViewModel, paper: ExamPaper) {
    val context = LocalContext.current
    val userAnswers by viewModel.userAnswers.collectAsState()
    val showAnswerKey by viewModel.showAnswerKey.collectAsState()

    // Short answers state holders
    var studentShortInput = remember { mutableStateMapOf<String, String>() }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Exam Paper Board Header Design
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "BOARD OF INTERMEDIATE & SECONDARY EXAMINATION",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "PUNJAB BOARD STANDARDS - ASSESSMENT SYSTEM",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Light,
                        color = MaterialTheme.colorScheme.outline
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = paper.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Row(
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .wrapContentWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SuggestionChip(
                            label = { Text("Grade ${paper.classLevel}") },
                            onClick = {}
                        )
                        SuggestionChip(
                            label = { Text(paper.subjectName) },
                            onClick = {}
                        )
                        if (paper.isAiGenerated) {
                            SuggestionChip(
                                label = { Text("AI Generated") },
                                onClick = {},
                                icon = { Icon(Icons.Default.AutoAwesome, "", modifier = Modifier.size(12.dp)) }
                            )
                        }
                    }
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "TOTAL MARKS: ${paper.totalMarks}",
                            fontWeight = FontWeight.Black,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "ALLOWTIME: ${paper.timeAllowedMinutes} MINS",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                    Text(
                        text = "CH: ${paper.selectedChapterNames.joinToString(", ")}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(top = 4.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Section A: MCQs
        if (paper.mcqs.isNotEmpty()) {
            item {
                SectionHeader("Section A: Multiple Choice Questions (MCQs)", "Marks: ${paper.mcqs.size}")
            }
            itemsIndexed(paper.mcqs) { idx, mcq ->
                McqCardItem(
                    index = idx + 1,
                    question = mcq,
                    userAnswers = userAnswers,
                    showAnswerKey = showAnswerKey,
                    onSelect = { selectedIndex ->
                        if (!paper.isAttempted && !showAnswerKey) {
                            viewModel.selectMcqOption(mcq.id, selectedIndex)
                        }
                    }
                )
            }
        }

        // Section B: Short Qs
        if (paper.shortQuestions.isNotEmpty()) {
            item {
                SectionHeader("Section B: Short Answer Questions", "Marks: ${paper.shortQuestions.size * 2}")
            }
            itemsIndexed(paper.shortQuestions) { idx, shortQ ->
                val prevText = studentShortInput[shortQ.id] ?: ""
                SubjectiveQuestionItem(
                    index = idx + 1,
                    question = shortQ,
                    inputText = prevText,
                    onInputChange = {
                        if (!paper.isAttempted) studentShortInput[shortQ.id] = it
                    },
                    isSubmitted = paper.isAttempted,
                    showAnswerKey = showAnswerKey
                )
            }
        }

        // Section C: Long Qs
        if (paper.longQuestions.isNotEmpty()) {
            item {
                SectionHeader("Section C: Detailed Theory & Long Questions", "Marks: ${paper.longQuestions.size * 5}")
            }
            itemsIndexed(paper.longQuestions) { idx, longQ ->
                val prevText = studentShortInput[longQ.id] ?: ""
                SubjectiveQuestionItem(
                    index = idx + 1,
                    question = longQ,
                    inputText = prevText,
                    onInputChange = {
                        if (!paper.isAttempted) studentShortInput[longQ.id] = it
                    },
                    isSubmitted = paper.isAttempted,
                    showAnswerKey = showAnswerKey
                )
            }
        }

        // Action Buttons Row
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (!paper.isAttempted) {
                        Button(
                            onClick = { viewModel.submitExam(paper) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("submit_test_button")
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("SUBMIT QUIZ / LOCK ANSWERS", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        // Scoring overview
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "QUIZ ASSESSMENT SUBMITTED!",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "Automated MCQ Score: ${paper.userScore} / ${paper.mcqs.size} Marks",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "For Short and Long questions, compare your written responses with the provided school answer keys below.",
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }

                        Button(
                            onClick = { viewModel.toggleShowAnswerKey() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (showAnswerKey) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(if (showAnswerKey) Icons.Default.VisibilityOff else Icons.Default.Visibility, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (showAnswerKey) "HIDE ANSWER KEYS" else "REVEAL DETAILED ANSWER KEYS", fontWeight = FontWeight.Bold)
                        }
                    }

                    // Download/Share button (Fully functional text compiler!)
                    OutlinedButton(
                        onClick = { shareTestPaper(context, paper) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Share Test")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("SHARE EXAM SHEET (WHATSAPP/PDF)", fontWeight = FontWeight.Bold)
                    }

                    if (paper.isAttempted) {
                        Button(
                            onClick = {
                                viewModel.resetQuizState()
                                viewModel.navigateTo(Screen.TestCustomizer)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant, contentColor = MaterialTheme.colorScheme.onSurfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("RE-GENERATE NEW TRIAL EXAM")
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SectionHeader(title: String, marks: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = marks,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.outline
        )
    }
}

@Composable
fun McqCardItem(
    index: Int,
    question: Question,
    userAnswers: Map<String, String>,
    showAnswerKey: Boolean,
    onSelect: (String) -> Unit
) {
    val selectedOption = userAnswers[question.id]
    val rightOption = question.correctAnswer
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                RoundedCornerShape(8.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Q$index",
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Box(
                    modifier = Modifier
                        .background(Color(0xFFF1F5F9), RoundedCornerShape(6.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = question.category,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = question.questionText,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))
            
            // Render 4 options
            question.options?.forEachIndexed { idx, option ->
                val strIdx = "$idx"
                val isSelected = selectedOption == strIdx
                val isCorrect = rightOption == strIdx
                
                // Color formatting after submission
                val cardBorderColor = when {
                    showAnswerKey && isCorrect -> Color(0xFF2E7D32) // Pure green correct outline
                    showAnswerKey && isSelected && !isCorrect -> Color(0xFFC62828) // Red outline for wrong select
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.12f)
                }

                val cardBgColor = when {
                    showAnswerKey && isCorrect -> Color(0xFFE8F5E9) // soft greens
                    showAnswerKey && isSelected && !isCorrect -> Color(0xFFFFEBEE) // soft red
                    isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                    else -> MaterialTheme.colorScheme.surface
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(cardBgColor)
                        .border(1.dp, cardBorderColor, RoundedCornerShape(6.dp))
                        .clickable { onSelect(strIdx) }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val charLabel = ('A'.code + idx).toChar()
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (isSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceVariant
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$charLabel",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = option,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun SubjectiveQuestionItem(
    index: Int,
    question: Question,
    inputText: String,
    onInputChange: (String) -> Unit,
    isSubmitted: Boolean,
    showAnswerKey: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                RoundedCornerShape(8.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(Color(0xFFF1F5F9), RoundedCornerShape(6.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = question.category,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569)
                    )
                }
                Text(
                    text = "[${question.marks} Marks]",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Q$index. ${question.questionText}",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = inputText,
                onValueChange = { onInputChange(it) },
                placeholder = { Text("Draft/Type your answers here to practice...", fontSize = 13.sp) },
                label = { Text("Student Attempt Work") },
                enabled = !isSubmitted,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 80.dp),
                textStyle = TextStyle(fontSize = 14.sp)
            )

            if (showAnswerKey) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8F6)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.MenuBook,
                                contentDescription = "",
                                tint = Color(0xFF0D675E),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "OFFICIAL ANSWER & MARKING CODE KEY",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0D675E)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = question.correctAnswer,
                            fontSize = 13.sp,
                            color = Color(0xFF263238),
                            fontFamily = FontFamily.Serif
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 6. HISTORY SCREEN
// ==========================================
@Composable
fun HistoryScreen(viewModel: ExamViewModel, savedTests: List<ExamPaper>) {
    val context = LocalContext.current
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "My Exam History",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
            if (savedTests.isNotEmpty()) {
                TextButton(onClick = { viewModel.clearAllHistory() }) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear All")
                }
            }
        }
        Text(
            text = "Review your generated exam papers, scores, and syllabus layouts offline.",
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (savedTests.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No saved papers detected.",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.outline
                    )
                    Text(
                        text = "Choose a class on the home screen to generate your first worksheet!",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.8f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(savedTests) { exam ->
                    HistoryExamCard(
                        exam = exam,
                        onOpen = { viewModel.navigateTo(Screen.ActiveExam(exam)) },
                        onDelete = { viewModel.deleteSavedTest(exam.id) },
                        onShare = { shareTestPaper(context, exam) }
                    )
                }
            }
        }
    }
}

@Composable
fun HistoryExamCard(
    exam: ExamPaper,
    onOpen: () -> Unit,
    onDelete: () -> Unit,
    onShare: () -> Unit
) {
    val timeFormatted = DateUtils.getRelativeTimeSpanString(exam.generatedAt)
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen() }
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                RoundedCornerShape(12.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Grade ${exam.classLevel} • ${exam.subjectName}",
                        fontWeight = FontWeight.Black,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = exam.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Close, contentDescription = "Delete record", tint = Color.Gray, modifier = Modifier.size(18.dp))
                }
            }

            Text(
                text = "Chapters: ${exam.selectedChapterNames.joinToString(", ")}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = timeFormatted.toString(),
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.outline
                    )
                    Text(
                        text = if (exam.isAttempted) "MCQ Score: ${exam.userScore}/${exam.mcqs.size}" else "Not attempted yet",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (exam.isAttempted) Color(0xFF2E7D32) else MaterialTheme.colorScheme.outline
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(onClick = onShare) {
                        Icon(Icons.Default.Share, "Share", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                    }
                    Button(
                        onClick = onOpen,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer, contentColor = MaterialTheme.colorScheme.onPrimaryContainer),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Text("Open", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// Custom simple text constructor for sharing the full formatted exam paper to print, email, or send
fun shareTestPaper(context: Context, paper: ExamPaper) {
    val stringBuilder = StringBuilder()
    stringBuilder.append("========================================\n")
    stringBuilder.append("       ${paper.title.uppercase()}\n")
    stringBuilder.append("========================================\n")
    stringBuilder.append("Class: Grade ${paper.classLevel} (Punjab Textbook Board Syllabus)\n")
    stringBuilder.append("Subject: ${paper.subjectName}\n")
    stringBuilder.append("Syllabus Chapters: ${paper.selectedChapterNames.joinToString(", ")}\n")
    stringBuilder.append("Design Markings Scheme: ${paper.totalMarks} Marks | Total Time Allowed: ${paper.timeAllowedMinutes} Mins\n\n")
    
    if (paper.mcqs.isNotEmpty()) {
        stringBuilder.append("SECTION-A (MULTIPLE CHOICE QUESTIONS - ${paper.mcqs.size} MARKS)\n")
        stringBuilder.append("----------------------------------------\n")
        paper.mcqs.forEachIndexed { i, q ->
            stringBuilder.append("Q${i+1}: ${q.questionText} [1 Mark]\n")
            q.options?.forEachIndexed { optIdx, opt ->
                val charLabel = ('A'.code + optIdx).toChar()
                stringBuilder.append("  $charLabel) $opt\n")
            }
            stringBuilder.append("\n")
        }
    }
    
    if (paper.shortQuestions.isNotEmpty()) {
        stringBuilder.append("SECTION-B (SHORT ANSWER QUESTIONS - ${paper.shortQuestions.size * 2} MARKS)\n")
        stringBuilder.append("----------------------------------------\n")
        paper.shortQuestions.forEachIndexed { i, q ->
            stringBuilder.append("Q${i+1}: ${q.questionText} [2 Marks]\n")
        }
        stringBuilder.append("\n")
    }
    
    if (paper.longQuestions.isNotEmpty()) {
        stringBuilder.append("SECTION-C (LONG/DETAILED QUESTIONS - ${paper.longQuestions.size * 5} MARKS)\n")
        stringBuilder.append("----------------------------------------\n")
        paper.longQuestions.forEachIndexed { i, q ->
            stringBuilder.append("Q${i+1}: ${q.questionText} [5 Marks]\n")
        }
        stringBuilder.append("\n")
    }
    
    stringBuilder.append("========================================\n")
    stringBuilder.append("Generated by PTB Exam Generator App\n")
    stringBuilder.append("Study hard and practice with keys!\n")
    stringBuilder.append("========================================\n")

    val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(android.content.Intent.EXTRA_SUBJECT, paper.title)
        putExtra(android.content.Intent.EXTRA_TEXT, stringBuilder.toString())
    }
    context.startActivity(android.content.Intent.createChooser(intent, "Share Academic Test Paper"))
}
