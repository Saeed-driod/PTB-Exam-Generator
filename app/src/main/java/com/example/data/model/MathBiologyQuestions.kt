package com.example.data.model

object MathBiologyQuestions {
    val questions: List<Question> = listOf(
        // =========================================================================
        // CLASS 9 MATHEMATICS - UNIT 1: MATRICES AND DETERMINANTS (NBF / FBISE)
        // =========================================================================
        Question(
            id = "9m_1_mcq_1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.MCQ,
            questionText = "The order of a matrix having 2 rows and 3 columns is denoted as:",
            options = listOf("2-by-3", "3-by-2", "2-by-2", "3-by-3"),
            correctAnswer = "0",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9m_1_mcq_2",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.MCQ,
            questionText = "A square matrix A is said to be singular if its determinant |A| equals:",
            options = listOf("1", "0", "-1", "Cannot be determined"),
            correctAnswer = "1",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9m_1_mcq_3",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.MCQ,
            questionText = "The transpose of a row matrix is always a:",
            options = listOf("Row matrix", "Column matrix", "Diagonal matrix", "Null matrix"),
            correctAnswer = "1",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9m_1_crq_1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.SHORT,
            questionText = "Define a Symmetric matrix. State the necessary and sufficient condition for a matrix to be symmetric with an example.",
            correctAnswer = "A square matrix A is symmetric if its transpose is equal to itself, i.e., Aᵀ = A. For example, if A = [[1, 2], [2, 3]], then Aᵀ = [[1, 2], [2, 3]] = A.",
            marks = 2,
            category = "Conceptual Question (CRQ)"
        ),
        Question(
            id = "9m_1_crq_2",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.SHORT,
            questionText = "Find the multiplicative inverse of the matrix A = [[2, 1], [3, 2]] if it exists.",
            correctAnswer = "Determinant |A| = (2×2) - (1×3) = 4 - 3 = 1 ≠ 0 (non-singular, inverse exists).\nAdj(A) = [[2, -1], [-3, 2]].\nA⁻¹ = Adj(A) / |A| = [[2, -1], [-3, 2]] / 1 = [[2, -1], [-3, 2]].",
            marks = 2,
            category = "Constructive Question"
        ),
        Question(
            id = "9m_1_erq_1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Matrices and Determinants",
            type = QuestionType.LONG,
            questionText = "Solve the following system of linear equations using Cramer's Rule:\n2x - 2y = 4\n3x + 2y = 6",
            correctAnswer = "Coefficient matrix A = [[2, -2], [3, 2]]. Determinant |A| = 2(2) - (-2)(3) = 4 + 6 = 10 ≠ 0.\nMatrix Ax = [[4, -2], [6, 2]]. Determinant |Ax| = 4(2) - (-2)(6) = 8 + 12 = 20.\nMatrix Ay = [[2, 4], [3, 6]]. Determinant |Ay| = 2(6) - 4(3) = 12 - 12 = 0.\nx = |Ax| / |A| = 20 / 10 = 2.\ny = |Ay| / |A| = 0 / 10 = 0.\nSolution set: (x, y) = (2, 0).",
            marks = 5,
            category = "Comprehensive Question"
        ),

        // =========================================================================
        // CLASS 9 BIOLOGY - UNIT 1: INTRODUCTION TO BIOLOGY (NBF / FBISE)
        // =========================================================================
        Question(
            id = "9b_1_mcq_1",
            classLevel = 9,
            subject = "Biology",
            chapterId = 1,
            chapterName = "Introduction to Biology",
            type = QuestionType.MCQ,
            questionText = "The study of internal structures and gross internal morphology of living organisms is called:",
            options = listOf("Morphology", "Anatomy", "Histology", "Physiology"),
            correctAnswer = "1",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9b_1_mcq_2",
            classLevel = 9,
            subject = "Biology",
            chapterId = 1,
            chapterName = "Introduction to Biology",
            type = QuestionType.MCQ,
            questionText = "Which Muslim scientist wrote the famous medical encyclopedia 'Al-Qanun fi al-Tibb' (The Canon of Medicine)?",
            options = listOf("Jabir bin Hayyan", "Abdul Malik Asmai", "Bu Ali Sina", "Al-Razi"),
            correctAnswer = "2",
            marks = 1,
            category = "Textbook Exercise"
        ),
        Question(
            id = "9b_1_crq_1",
            classLevel = 9,
            subject = "Biology",
            chapterId = 1,
            chapterName = "Introduction to Biology",
            type = QuestionType.SHORT,
            questionText = "Differentiate between Molecular Biology and Microbiology with examples.",
            correctAnswer = "Molecular biology deals with the study of molecules of life such as DNA, RNA, proteins, and carbohydrates. Microbiology deals with the study of microscopic organisms such as bacteria, microscopic fungi, and viruses.",
            marks = 2,
            category = "Conceptual Question (CRQ)"
        ),
        Question(
            id = "9b_1_erq_1",
            classLevel = 9,
            subject = "Biology",
            chapterId = 1,
            chapterName = "Introduction to Biology",
            type = QuestionType.LONG,
            questionText = "Explain the different levels of biological organization starting from subatomic particles up to the biosphere level.",
            correctAnswer = "1. Subatomic & Atomic level: Protons, neutrons, electrons form bioelements (C, H, O, N, P, Ca).\n2. Molecular level: Atoms form biomolecules (micromolecules like glucose, macromolecules like starch/proteins).\n3. Organelle and Cell level: Biomolecules assemble into cellular organelles and cells (basic unit of life).\n4. Tissue level: Group of similar cells performing common function (epithelial, muscular, xylem).\n5. Organ and Organ system level: Tissues form organs and systems (digestive, circulatory).\n6. Individual (Organism) level: Different organ systems coordinate to form an organism.\n7. Population level: Organisms of same species at same place.\n8. Community level: Different populations interacting in an area.\n9. Biosphere: Part of earth inhabited by living organisms.",
            marks = 5,
            category = "Comprehensive Question"
        )
    )
}
