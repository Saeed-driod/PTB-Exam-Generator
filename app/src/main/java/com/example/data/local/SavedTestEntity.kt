package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.ExamPaper

@Entity(tableName = "saved_tests")
data class SavedTestEntity(
    @PrimaryKey val id: String,
    val title: String,
    val classLevel: Int,
    val subjectName: String,
    val generatedAt: Long,
    val totalMarks: Int,
    val examPaper: ExamPaper
)
