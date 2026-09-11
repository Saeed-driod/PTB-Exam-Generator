package com.example.data.model

import java.util.UUID

object ExerciseQuestionGenerator {

    /**
     * Generates a unique, non-repeating textbook exercise question variation
     * based on the chapter name and syllabus SLOs.
     */
    fun generateUniqueExerciseQuestion(
        classLevel: Int,
        subjectName: String,
        chapterId: Int,
        chapterName: String,
        type: QuestionType,
        existingTexts: Set<String>,
        index: Int
    ): Question {
        return when (type) {
            QuestionType.MCQ -> generateUniqueMcq(classLevel, subjectName, chapterId, chapterName, existingTexts, index)
            QuestionType.SHORT -> generateUniqueShort(classLevel, subjectName, chapterId, chapterName, existingTexts, index)
            QuestionType.LONG -> generateUniqueLong(classLevel, subjectName, chapterId, chapterName, existingTexts, index)
        }
    }

    private fun generateUniqueMcq(
        classLevel: Int,
        subjectName: String,
        chapterId: Int,
        chapterName: String,
        existingTexts: Set<String>,
        index: Int
    ): Question {
        val mcqTemplates = listOf(
            Triple(
                "In $chapterName ($subjectName), what is the standard SI derived unit of work and energy?",
                listOf("Joule (J)", "Watt (W)", "Newton (N)", "Pascal (Pa)"),
                "0"
            ),
            Triple(
                "Which physical property remains invariant during physical changes in $chapterName?",
                listOf("Total Mass and Energy", "Volume", "Density", "Shape"),
                "0"
            ),
            Triple(
                "For $chapterName, when measurement precision is increased, the percentage uncertainty:",
                listOf("Decreases", "Increases", "Remains unchanged", "Becomes zero"),
                "0"
            ),
            Triple(
                "In laboratory analysis of $chapterName, an instrument with least count 0.001 cm provides precision up to:",
                listOf("0.01 mm", "0.1 mm", "1 mm", "0.001 mm"),
                "0"
            ),
            Triple(
                "According to the principles of $chapterName, a body undergoing uniform motion possesses an acceleration equal to:",
                listOf("0 m/s²", "9.8 m/s²", "1 m/s²", "Infinite"),
                "0"
            ),
            Triple(
                "In standard graphical representation for $chapterName, the gradient of the curve indicates:",
                listOf("Rate of change of the variable", "Total accumulated quantity", "Product of variables", "Average constant"),
                "0"
            ),
            Triple(
                "Which of the following SI prefixes corresponds to 10⁻¹² in $chapterName problems?",
                listOf("Pico (p)", "Nano (n)", "Micro (μ)", "Femto (f)"),
                "0"
            ),
            Triple(
                "What is the mathematical relationship between net force, mass, and acceleration in $chapterName?",
                listOf("F = m · a", "F = m / a", "F = a / m", "F = m · a²"),
                "0"
            )
        )

        val template = mcqTemplates[index % mcqTemplates.size]
        val questionText = "${template.first} [SLO Ref-$chapterId.${index + 1}]"
        
        return Question(
            id = "synth_mcq_${classLevel}_${chapterId}_${UUID.randomUUID().toString().take(6)}",
            classLevel = classLevel,
            subject = subjectName,
            chapterId = chapterId,
            chapterName = chapterName,
            type = QuestionType.MCQ,
            questionText = questionText,
            options = template.second,
            correctAnswer = template.third,
            marks = 1,
            category = "Textbook Exercise"
        )
    }

    private fun generateUniqueShort(
        classLevel: Int,
        subjectName: String,
        chapterId: Int,
        chapterName: String,
        existingTexts: Set<String>,
        index: Int
    ): Question {
        val shortTemplates = listOf(
            Pair(
                "State the core physical law associated with $chapterName and write its primary mathematical formulation.",
                "In $chapterName, the fundamental law governs the behavior of systems under balanced and unbalanced conditions. Its mathematical formula connects the key parameters with appropriate standard SI units."
            ),
            Pair(
                "Differentiate between the ideal conditions and real-world practical limitations observed in $chapterName.",
                "Ideal conditions neglect resistive forces such as friction and drag. In real-world applications, non-conservative forces cause energy dissipation, which must be accounted for in calculations."
            ),
            Pair(
                "Explain the significance of zero error and least count when conducting measurements related to $chapterName.",
                "Least count determines the maximum precision attainable by the apparatus. Zero error must be systematically subtracted from observed readings to eliminate systematic offset."
            ),
            Pair(
                "Constructive Problem: How do changes in physical dimensions affect calculated results in $chapterName? Illustrate with a formula.",
                "Physical dimensions directly scale derived quantities according to algebraic power rules (e.g. area scales quadratically, volume cubically). Precision must match significant digits."
            ),
            Pair(
                "What safety precautions and experimental procedures should students follow during laboratory investigations of $chapterName?",
                "1. Always verify zero calibration of apparatus before measurements. 2. Take multiple readings and calculate the mean to minimize random error. 3. Avoid parallax by reading scales perpendicularly."
            ),
            Pair(
                "State two everyday applications of the physical concepts taught in $chapterName.",
                "1. Industrial engineering and vehicle dynamics rely on these principles for safety and efficiency. 2. Everyday tools and domestic appliances utilize these fundamental relationships."
            )
        )

        val template = shortTemplates[index % shortTemplates.size]
        val questionText = "${template.first} (Conceptual Focus $chapterId.${index + 1})"

        return Question(
            id = "synth_crq_${classLevel}_${chapterId}_${UUID.randomUUID().toString().take(6)}",
            classLevel = classLevel,
            subject = subjectName,
            chapterId = chapterId,
            chapterName = chapterName,
            type = QuestionType.SHORT,
            questionText = questionText,
            correctAnswer = template.second,
            marks = 2,
            category = "Conceptual Question (CRQ)"
        )
    }

    private fun generateUniqueLong(
        classLevel: Int,
        subjectName: String,
        chapterId: Int,
        chapterName: String,
        existingTexts: Set<String>,
        index: Int
    ): Question {
        val longTemplates = listOf(
            Pair(
                "Comprehensive Question: Provide an in-depth theoretical analysis of $chapterName. Derive the governing mathematical equations and outline their physical significance with supporting diagrams.",
                "1. Comprehensive theoretical foundation and definitions.\n2. Step-by-step mathematical derivation of governing formulas.\n3. Physical significance of each parameter and its standard SI unit.\n4. Practical applications and experimental verification methods."
            ),
            Pair(
                "Numerical Problem: A body undergoing motion in the context of $chapterName experiences a change in velocity from ${(index + 2) * 5} m/s to ${(index + 4) * 5} m/s over a duration of ${(index + 1) * 2} seconds. Calculate: (a) Acceleration, (b) Distance traveled, (c) Work done if mass is ${(index + 2)} kg.",
                "Given parameters:\nInitial velocity vi = ${(index + 2) * 5} m/s\nFinal velocity vf = ${(index + 4) * 5} m/s\nTime t = ${(index + 1) * 2} s\nMass m = ${(index + 2)} kg.\n(a) a = (vf - vi) / t.\n(b) S = vi·t + ½·a·t².\n(c) W = F·S = m·a·S."
            ),
            Pair(
                "Extensive Review Question: Discuss the experimental methods used to verify the laws of $chapterName. Describe apparatus setup, precautions to eliminate errors, and graphical analysis of recorded data.",
                "1. Experimental apparatus description and diagram.\n2. Calibration procedures and zero-error correction.\n3. Tabulation of independent and dependent variables.\n4. Graph plotting and determination of physical constants from slope."
            )
        )

        val template = longTemplates[index % longTemplates.size]
        val questionText = "${template.first} [Extensive Exercise $chapterId.${index + 1}]"

        return Question(
            id = "synth_erq_${classLevel}_${chapterId}_${UUID.randomUUID().toString().take(6)}",
            classLevel = classLevel,
            subject = subjectName,
            chapterId = chapterId,
            chapterName = chapterName,
            type = QuestionType.LONG,
            questionText = questionText,
            correctAnswer = template.second,
            marks = 5,
            category = "Comprehensive Question"
        )
    }
}
