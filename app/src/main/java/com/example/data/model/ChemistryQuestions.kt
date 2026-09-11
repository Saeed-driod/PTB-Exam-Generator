package com.example.data.model

object ChemistryQuestions {
    val questions: List<Question> = listOf(
        // =========================================================================
        // CLASS 9 CHEMISTRY - UNIT 1: FUNDAMENTALS OF CHEMISTRY (NBF / FBISE)
        // =========================================================================
        Question(
            id = "9c_1_mcq_1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "The empirical formula of benzene (C₆H₆) is:",
            options = listOf("CH", "C₂H₂", "C₃H₃", "C₆H₆"),
            correctAnswer = "0",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_mcq_2",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "Which one of the following is a tri-atomic molecule?",
            options = listOf("H₂", "O₂", "H₂O", "CH₄"),
            correctAnswer = "2",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_mcq_3",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "The molar mass of H₂SO₄ is:",
            options = listOf("98 amu", "98 g/mol", "9.8 g", "49 g/mol"),
            correctAnswer = "1",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_mcq_4",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "Number of particles present in one mole of any substance is Avogadro's number, which equals:",
            options = listOf("6.022 × 10²³", "6.022 × 10²⁴", "3.011 × 10²³", "6.022 × 10⁻²³"),
            correctAnswer = "0",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_mcq_5",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "Which one of the following is a homogeneous mixture?",
            options = listOf("Air", "Soil", "Sand in water", "Smoky air"),
            correctAnswer = "0",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_crq_1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.SHORT,
            questionText = "Differentiate between Empirical Formula and Molecular Formula with an example.",
            correctAnswer = "An empirical formula represents the simplest whole-number ratio of atoms of each element in a compound (e.g., CH for glucose). Molecular formula shows the actual number of atoms of each element in a molecule of that compound (e.g., C₆H₁₂O₆ for glucose). Molecular formula = n × Empirical formula.",
            marks = 2,
            category = "Conceptual Question (CRQ)"
        ),
        Question(
            id = "9c_1_crq_2",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.SHORT,
            questionText = "Calculate the formula mass of Sodium Carbonate (Na₂CO₃). [Atomic masses: Na=23, C=12, O=16]",
            correctAnswer = "Formula mass = (2 × Na) + (1 × C) + (3 × O) = (2 × 23) + (1 × 12) + (3 × 16) = 46 + 12 + 48 = 106 amu.",
            marks = 2,
            category = "Constructive Question"
        ),
        Question(
            id = "9c_1_crq_3",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.SHORT,
            questionText = "Differentiate between an Atom and an Ion with two points of difference.",
            correctAnswer = "1. An atom is an electrically neutral particle containing equal numbers of protons and electrons. An ion is a charged particle formed by gain (anion) or loss (cation) of electrons. 2. An atom has complete or incomplete valence shell; an ion typically achieves a stable noble gas configuration.",
            marks = 2,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9c_1_erq_1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.LONG,
            questionText = "Differentiate between a Compound and a Mixture by stating at least five distinct points of difference with relevant examples.",
            correctAnswer = "1. Formation: Compound is formed by chemical combination of elements; Mixture is formed by simple mechanical mixing.\n2. Ratio: Compound constituents are fixed by definite proportion by mass; Mixture constituents can be in any ratio.\n3. Properties: Components lose their individual properties in a compound; Components retain their original properties in a mixture.\n4. Separation: Compound constituents cannot be separated by physical methods; Mixture constituents can be separated physically (filtration, distillation).\n5. Melting point: Compound has sharp and fixed melting point; Mixture does not have a sharp melting point.",
            marks = 5,
            category = "Comprehensive Question"
        )
    )
}
