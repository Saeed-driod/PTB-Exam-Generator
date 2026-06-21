package com.example.data.local

import androidx.room.TypeConverter
import com.example.data.model.ExamPaper
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class Converters {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
        
    private val examPaperAdapter = moshi.adapter(ExamPaper::class.java)

    @TypeConverter
    fun fromExamPaper(paper: ExamPaper?): String? {
        return paper?.let { examPaperAdapter.toJson(it) }
    }

    @TypeConverter
    fun toExamPaper(json: String?): ExamPaper? {
        return json?.let { examPaperAdapter.fromJson(it) }
    }
}
