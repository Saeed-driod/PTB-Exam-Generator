package com.example.data.network

import android.util.Log
import com.example.BuildConfig
import com.example.data.model.ExamPaper
import com.example.data.model.Question
import com.example.data.model.QuestionType
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    // Configure the client with 60s timeouts as required by the Gemini guidelines
    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    // Flag to check if we have a valid key (not the empty placeholder or defaults)
    fun isApiKeyConfigured(): Boolean {
        val key = BuildConfig.GEMINI_API_KEY
        return key.isNotEmpty() && key != "MY_GEMINI_API_KEY" && !key.contains("PLACEHOLDER")
    }

    suspend fun generateExamWithAi(
        classLevel: Int,
        subjectName: String,
        selectedChapters: List<Int>,
        selectedChapterNames: List<String>,
        totalMarks: Int,
        numMcqs: Int,
        numShortQs: Int,
        numLongQs: Int
    ): ExamPaper? = withContext(Dispatchers.IO) {
        if (!isApiKeyConfigured()) {
            Log.d(TAG, "API Key is not configured. Falling back to offline generator.")
            return@withContext null
        }

        val chaptersListString = selectedChapterNames.joinToString(", ")
        val prompt = """
            Generate an authentic academic examination paper for Grade $classLevel ($subjectName), covering the chapters: $chaptersListString.
            The total marks for this test is exactly $totalMarks.
            The test must have the following exact distributions:
            - $numMcqs Multiple Choice Questions (MCQs), each worth 1 mark. Each MCQ must have exactly 4 options.
            - $numShortQs Short Answer Questions, each worth 2 marks. Provide a precise, concise correct answer/solution for each.
            - $numLongQs Long/Detailed Essay Questions, each worth 5 marks. Provide a detailed marking guide answer/solution summary for each.
            
            Return ONLY a valid, raw JSON object (with NO markdown code blocks, NO backticks, and NO other text before or after), matching this exact model format is critical:
            {
              "title": "Class $classLevel - $subjectName Test",
              "mcqs": [
                {
                  "questionText": "The unit of force is:",
                  "options": ["Newton", "Joule", "Watt", "Pascal"],
                  "correctAnswer": "0"
                }
              ],
              "shortQuestions": [
                {
                  "questionText": "Define Newton's Second Law of Motion.",
                  "correctAnswer": "Newton's Second Law of Motion states that when a net force acts on a body, it produces acceleration in the body directly proportional to the force..."
                }
              ],
              "longQuestions": [
                {
                  "questionText": "Describe the construction and working of a Screw Gauge.",
                  "correctAnswer": "A screw gauge consists of a U-shaped thimbled frame, anvil, main scale with indexing, and circular thimble..."
                }
              ]
            }
            Do not include any styling or escape sequences in JSON other than valid JSON formatting.
        """.trimIndent()

        try {
            // Construct the REST API Payload mimicking the spec
            val jsonPayload = JSONObject().apply {
                val contentsArray = JSONArray().apply {
                    put(JSONObject().apply {
                        put("parts", JSONArray().apply {
                            put(JSONObject().apply {
                                put("text", prompt)
                             })
                        })
                    })
                }
                put("contents", contentsArray)
                
                // Add system instructions
                val systemInst = JSONObject().apply {
                    put("parts", JSONArray().apply {
                        put(JSONObject().apply {
                            put("text", "You are an expert curriculum examiner for the Punjab Textbook Board (PTB), Pakistan. You generate authentic, high-quality, academically rigorous questions that align precisely with the textbook style. Respond strictly in valid JSON.")
                        })
                    })
                }
                put("systemInstruction", systemInst)

                // Optional config for JSON response formatting
                val genConfig = JSONObject().apply {
                    put("temperature", 0.5)
                    val formatObj = JSONObject().apply {
                        val textObj = JSONObject().apply {
                            put("mimeType", "application/json")
                        }
                        put("text", textObj)
                    }
                    put("responseFormat", formatObj)
                }
                put("generationConfig", genConfig)
            }

            val requestBody = jsonPayload.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL?key=${BuildConfig.GEMINI_API_KEY}")
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()
            if (!response.isSuccessful) {
                Log.e(TAG, "Gemini API Request failed with status code: ${response.code}")
                return@withContext null
            }

            val responseBodyString = response.body?.string() ?: return@withContext null
            Log.d(TAG, "Raw Gemini Response: $responseBodyString")

            val responseJson = JSONObject(responseBodyString)
            val candidates = responseJson.getJSONArray("candidates")
            val firstCandidate = candidates.getJSONObject(0)
            val content = firstCandidate.getJSONObject("content")
            val parts = content.getJSONArray("parts")
            val generatedTextRaw = parts.getJSONObject(0).getString("text")

            // Clean JSON string if LLM output still wrapped in ```json ... ```
            var cleanPartJson = generatedTextRaw.trim()
            if (cleanPartJson.startsWith("```json")) {
                cleanPartJson = cleanPartJson.substringAfter("```json").substringBeforeLast("```").trim()
            } else if (cleanPartJson.startsWith("```")) {
                cleanPartJson = cleanPartJson.substringAfter("```").substringBeforeLast("```").trim()
            }

            Log.d(TAG, "Cleaned JSON extracted: $cleanPartJson")
            val examObj = JSONObject(cleanPartJson)

            val title = examObj.optString("title", "Class $classLevel - $subjectName Test")
            
            // Map JSON lists back to Question objects
            val mcqs = mutableListOf<Question>()
            val mcqArray = examObj.optJSONArray("mcqs") ?: JSONArray()
            for (i in 0 until mcqArray.length()) {
                val obj = mcqArray.getJSONObject(i)
                val optionsList = mutableListOf<String>()
                val optArray = obj.optJSONArray("options") ?: JSONArray()
                for (j in 0 until optArray.length()) {
                    optionsList.add(optArray.getString(j))
                }
                mcqs.add(
                    Question(
                        id = "ai_mcq_${UUID.randomUUID()}",
                        classLevel = classLevel,
                        subject = subjectName,
                        chapterId = selectedChapters.firstOrNull() ?: 1,
                        chapterName = selectedChapterNames.firstOrNull() ?: "Selected Topics",
                        type = QuestionType.MCQ,
                        questionText = obj.getString("questionText"),
                        options = optionsList,
                        correctAnswer = obj.optString("correctAnswer", "0"),
                        marks = 1
                    )
                )
            }

            val shortQs = mutableListOf<Question>()
            val shortArray = examObj.optJSONArray("shortQuestions") ?: JSONArray()
            for (i in 0 until shortArray.length()) {
                val obj = shortArray.getJSONObject(i)
                shortQs.add(
                    Question(
                        id = "ai_short_${UUID.randomUUID()}",
                        classLevel = classLevel,
                        subject = subjectName,
                        chapterId = selectedChapters.firstOrNull() ?: 1,
                        chapterName = selectedChapterNames.firstOrNull() ?: "Selected Topics",
                        type = QuestionType.SHORT,
                        questionText = obj.getString("questionText"),
                        correctAnswer = obj.optString("correctAnswer", ""),
                        marks = 2
                    )
                )
            }

            val longQs = mutableListOf<Question>()
            val longArray = examObj.optJSONArray("longQuestions") ?: JSONArray()
            for (i in 0 until longArray.length()) {
                val obj = longArray.getJSONObject(i)
                longQs.add(
                    Question(
                        id = "ai_long_${UUID.randomUUID()}",
                        classLevel = classLevel,
                        subject = subjectName,
                        chapterId = selectedChapters.firstOrNull() ?: 1,
                        chapterName = selectedChapterNames.firstOrNull() ?: "Selected Topics",
                        type = QuestionType.LONG,
                        questionText = obj.getString("questionText"),
                        correctAnswer = obj.optString("correctAnswer", ""),
                        marks = 5
                    )
                )
            }

            ExamPaper(
                title = title,
                classLevel = classLevel,
                subjectName = subjectName,
                selectedChapters = selectedChapters,
                selectedChapterNames = selectedChapterNames,
                totalMarks = totalMarks,
                mcqs = mcqs,
                shortQuestions = shortQs,
                longQuestions = longQs,
                isAiGenerated = true
            )
        } catch (e: Exception) {
            Log.e(TAG, "Error generating AI test, falling back", e)
            null
        }
    }
}
