package com.example.data.model

data class Chapter(
    val id: Int,
    val name: String,
    val description: String = ""
)

data class Subject(
    val name: String,
    val iconName: String, // Icon identifier: physics, chemistry, math, biology, computer, english, urdu, quran, islamiat, pak_studies
    val chapters: List<Chapter>
)

data class GradeClass(
    val level: Int, // 9, 10, 11, 12
    val displayName: String,
    val subjects: List<Subject>
)

object SyllabusData {
    
    val grades = listOf(
        // ==================== GRADE 9 (Matric Part I) ====================
        GradeClass(
            level = 9,
            displayName = "9th Grade (Matric I)",
            subjects = listOf(
                Subject(
                    name = "English",
                    iconName = "english",
                    chapters = listOf(
                        Chapter(1, "Hazrat Muhammad Rasulullah ﷺ – A Mercy for All Creation"),
                        Chapter(2, "The Art of Muslim Women’s Entrepreneurship"),
                        Chapter(3, "Modern World and Age of Digital Globalization"),
                        Chapter(4, "Nothing is Impossible – The Construction of the Brooklyn Bridge"),
                        Chapter(5, "5 of Jeff Bezos’s Best Lessons for Success"),
                        Chapter(6, "Say No to Drugs"),
                        Chapter(7, "Mowing (by Robert Frost)"),
                        Chapter(8, "The Eagle (by Alfred Tennyson)"),
                        Chapter(9, "Travel and Tourism"),
                        Chapter(10, "Two Mothers Remembered (by Joann Snow Duncanson)"),
                        Chapter(11, "The Metamorphosis"),
                        Chapter(12, "Good Health and Well-being")
                    )
                ),
                Subject(
                    name = "Urdu",
                    iconName = "urdu",
                    chapters = listOf(
                        Chapter(1, "Hijrat-e-Nabvi (S.A.W)"),
                        Chapter(2, "Mirza Ghalib Ke Akhlaq-o-Chasail"),
                        Chapter(3, "Kahli"),
                        Chapter(4, "Shairon ke Lateefay"),
                        Chapter(5, "Naseeh-o-Saleem ki Guftagu"),
                        Chapter(6, "Panchayat"),
                        Chapter(7, "Aram-o-Sukun"),
                        Chapter(8, "Lahu aur Qaleem"),
                        Chapter(9, "Imtihan"),
                        Chapter(10, "Mulki Parinday aur Dusray Janwar"),
                        Chapter(11, "Qadar-e-Ayaz"),
                        Chapter(12, "Hajj-e-Akbar")
                    )
                ),
                Subject(
                    name = "Physics",
                    iconName = "physics",
                    chapters = listOf(
                        Chapter(1, "Physical Quantities and Measurement"),
                        Chapter(2, "Kinematics"),
                        Chapter(3, "Dynamics – I"),
                        Chapter(4, "Dynamics – II"),
                        Chapter(5, "Pressure and Deformation in Solids"),
                        Chapter(6, "Work and Energy"),
                        Chapter(7, "Density and Temperature"),
                        Chapter(8, "Magnetism"),
                        Chapter(9, "Nature of Science and Physics")
                    )
                ),
                Subject(
                    name = "Chemistry",
                    iconName = "chemistry",
                    chapters = listOf(
                        Chapter(1, "Nature of Science in Chemistry"),
                        Chapter(2, "Matter"),
                        Chapter(3, "Atomic Structure"),
                        Chapter(4, "Periodic Table and Periodicity of Properties"),
                        Chapter(5, "Chemical Bonding"),
                        Chapter(6, "Stoichiometry"),
                        Chapter(7, "Electrochemistry"),
                        Chapter(8, "Energetics"),
                        Chapter(9, "Chemical Equilibrium"),
                        Chapter(10, "Acids, Bases, and Salts"),
                        Chapter(11, "Environmental Chemistry-Air"),
                        Chapter(12, "Environmental Chemistry-Water"),
                        Chapter(13, "Organic Chemistry"),
                        Chapter(14, "Hydrocarbons"),
                        Chapter(15, "Biochemistry"),
                        Chapter(16, "Empirical Data Collection and Analysis"),
                        Chapter(17, "Separation Techniques"),
                        Chapter(18, "Qualitative Analysis"),
                        Chapter(19, "Chromatography")
                    )
                ),
                Subject(
                    name = "Mathematics",
                    iconName = "math",
                    chapters = listOf(
                        Chapter(1, "Real Numbers"),
                        Chapter(2, "Logarithms"),
                        Chapter(3, "Sets and Relations"),
                        Chapter(4, "Factorization and Algebraic Manipulation"),
                        Chapter(5, "Linear Equations and Inequalities"),
                        Chapter(6, "Trigonometry and Bearing"),
                        Chapter(7, "Coordinate Geometry"),
                        Chapter(8, "Geometry of Straight Lines"),
                        Chapter(9, "Geometry and Polygons"),
                        Chapter(10, "Practical Geometry"),
                        Chapter(11, "Basic Statistics")
                    )
                ),
                Subject(
                    name = "Biology",
                    iconName = "biology",
                    chapters = listOf(
                        Chapter(1, "The Science of Biology"),
                        Chapter(2, "Biodiversity"),
                        Chapter(3, "Cell"),
                        Chapter(4, "Cell Cycle"),
                        Chapter(5, "Tissues, Organ and Organ Systems"),
                        Chapter(6, "Molecular Biology"),
                        Chapter(7, "Metabolism"),
                        Chapter(8, "Plant Physiology"),
                        Chapter(9, "Plant Reproduction"),
                        Chapter(10, "Evolution")
                    )
                ),
                Subject(
                    name = "Computer Science",
                    iconName = "computer",
                    chapters = listOf(
                        Chapter(1, "Computer Systems"),
                        Chapter(2, "Computational Thinking & Algorithms"),
                        Chapter(3, "Programming Fundamentals"),
                        Chapter(4, "Data and Analysis"),
                        Chapter(5, "Application of Computer Science"),
                        Chapter(6, "Impacts of Computing"),
                        Chapter(7, "Entrepreneurship")
                    )
                ),
                Subject(
                    name = "Tarjuma-tul-Quran Majeed",
                    iconName = "quran",
                    chapters = listOf(
                        Chapter(1, "Taaruf, Mafzoom aur Fazail Al-Quran"),
                        Chapter(2, "Surah Maryam"),
                        Chapter(3, "Surah Taha"),
                        Chapter(4, "Surah Al-Anbiya"),
                        Chapter(5, "Surah Al-Hajj"),
                        Chapter(6, "Surah Al-Furqan"),
                        Chapter(7, "Surah Ash-Shu'ara"),
                        Chapter(8, "Surah An-Naml"),
                        Chapter(9, "Surah Al-Qasas"),
                        Chapter(10, "Surah Al-Ankabut")
                    )
                ),
                Subject(
                    name = "Islamic Studies",
                    iconName = "islamiat",
                    chapters = listOf(
                        Chapter(1, "Al-Quran-ul-Kareem & Al-Hadith"),
                        Chapter(2, "Aqeeda-e-Tauheed aur Risalat"),
                        Chapter(3, "Ibadat (Namaz, Roza, Zakat, Hajj)"),
                        Chapter(4, "Seerat-e-Tayyiba (Life of Holy Prophet PBUH)"),
                        Chapter(5, "Akhlaq-o-Adaab (Islamic Ethics)"),
                        Chapter(6, "Husn-e-Muamlat-o-Ma'ashrat (Social Relations)"),
                        Chapter(7, "Hidayat k Sarchashmay aur Mashahir")
                    )
                ),
                Subject(
                    name = "Pakistan Studies",
                    iconName = "pak_studies",
                    chapters = listOf(
                        Chapter(1, "Ideological Basis of Pakistan"),
                        Chapter(2, "Tehreek-e-Pakistan aur Qiam-e-Pakistan"),
                        Chapter(3, "Land and Environment of Pakistan"),
                        Chapter(4, "History of Pakistan - Part I"),
                        Chapter(5, "Women Protection and Empowerment")
                    )
                )
            )
        ),
        
        // ==================== GRADE 10 (Matric Part II) ====================
        GradeClass(
            level = 10,
            displayName = "10th Grade (Matric II)",
            subjects = listOf(
                Subject(
                    name = "English",
                    iconName = "english",
                    chapters = listOf(
                        Chapter(1, "Animal Rights in Islam: Showing Compassion"),
                        Chapter(2, "Cultural Festivals of Pakistan: Unity in Diversity"),
                        Chapter(3, "Media Literacy in the Modern Age"),
                        Chapter(4, "Thank You, Ma'am (Langston Hughes)"),
                        Chapter(5, "Mother Nature (Poem)"),
                        Chapter(6, "How to Make Better Decisions About Your Career"),
                        Chapter(7, "The Alchemist"),
                        Chapter(8, "Blue (Poem)"),
                        Chapter(9, "The Menace of Drugs"),
                        Chapter(10, "Earth and Environment"),
                        Chapter(11, "Adventure Sports"),
                        Chapter(12, "Importance of Life Skills"),
                        Chapter(13, "The Oyster and the Pearl (Play)")
                    )
                ),
                Subject(
                    name = "Urdu",
                    iconName = "urdu",
                    chapters = listOf(
                        Chapter(1, "Nazria-e-Pakistan"),
                        Chapter(2, "Paristan ki Shahzadi"),
                        Chapter(3, "Mujhe Mere Dosto se Bachao"),
                        Chapter(4, "Chughal Khor"),
                        Chapter(5, "Nam Deo Mali"),
                        Chapter(6, "Ali Bakhsh"),
                        Chapter(7, "Istanbul"),
                        Chapter(8, "Bahar ki Awaz"),
                        Chapter(9, "Hamd aur Naat (Adbi Hissa)"),
                        Chapter(10, "Ghazaliat Hissa")
                    )
                ),
                Subject(
                    name = "Physics",
                    iconName = "physics",
                    chapters = listOf(
                        Chapter(10, "Simple Harmonic Motion and Waves"),
                        Chapter(11, "Sound"),
                        Chapter(12, "Geometrical Optics"),
                        Chapter(13, "Electrostatics"),
                        Chapter(14, "Current Electricity"),
                        Chapter(15, "Electromagnetism"),
                        Chapter(16, "Basic Electronics"),
                        Chapter(17, "Information and Communication Technology"),
                        Chapter(18, "Atomic and Nuclear Physics")
                    )
                ),
                Subject(
                    name = "Chemistry",
                    iconName = "chemistry",
                    chapters = listOf(
                        Chapter(9, "Chemical Equilibrium"),
                        Chapter(10, "Acids, Bases and Salts"),
                        Chapter(11, "Organic Chemistry"),
                        Chapter(12, "Hydrocarbons"),
                        Chapter(13, "Biochemistry"),
                        Chapter(14, "The Atmosphere"),
                        Chapter(15, "Water"),
                        Chapter(16, "Chemical Industries")
                    )
                ),
                Subject(
                    name = "Mathematics",
                    iconName = "math",
                    chapters = listOf(
                        Chapter(1, "Complex Numbers"),
                        Chapter(2, "Quadratic Equations"),
                        Chapter(3, "Matrices and Determinants"),
                        Chapter(4, "Linear and Quadratic Inequalities"),
                        Chapter(5, "Algebraic Fractions"),
                        Chapter(6, "Functions and Graphs"),
                        Chapter(7, "Vectors in Plane"),
                        Chapter(8, "Application of Trigonometry"),
                        Chapter(9, "Chord and Arcs of a Circle"),
                        Chapter(10, "Tangents and Angles of a Circle"),
                        Chapter(11, "Practical Geometry of Circles"),
                        Chapter(12, "Basic Statistics")
                    )
                ),
                Subject(
                    name = "Biology",
                    iconName = "biology",
                    chapters = listOf(
                        Chapter(10, "Gaseous Exchange"),
                        Chapter(11, "Homeostasis"),
                        Chapter(12, "Coordination and Control"),
                        Chapter(13, "Support and Movement"),
                        Chapter(14, "Reproduction"),
                        Chapter(15, "Inheritance"),
                        Chapter(16, "Man and His Environment"),
                        Chapter(17, "Biotechnology"),
                        Chapter(18, "Pharmacology")
                    )
                ),
                Subject(
                    name = "Computer Science",
                    iconName = "computer",
                    chapters = listOf(
                        Chapter(1, "Computer Systems"),
                        Chapter(2, "Computational Thinking & Algorithms"),
                        Chapter(3, "Programming Fundamentals"),
                        Chapter(4, "Data and Analysis"),
                        Chapter(5, "Applications of Computer Science"),
                        Chapter(6, "Impacts of Computing"),
                        Chapter(7, "Digital Literacy"),
                        Chapter(8, "Entrepreneurship in the Digital Age")
                    )
                ),
                Subject(
                    name = "Tarjuma-tul-Quran Majeed",
                    iconName = "quran",
                    chapters = listOf(
                        Chapter(1, "Surah Luqman & Surah As-Sajdah"),
                        Chapter(2, "Surah Al-Ahzab"),
                        Chapter(3, "Surah Saba & Surah Fatir"),
                        Chapter(4, "Surah Yasin & Surah As-Saffat"),
                        Chapter(5, "Surah Sad & Surah Az-Zumar"),
                        Chapter(6, "Surah Ghafir & Surah Fussilat"),
                        Chapter(7, "Surah Ash-Shura & Surah Az-Zukhruf"),
                        Chapter(8, "Surah Ad-Dukhan & Surah Al-Jathiyah")
                    )
                ),
                Subject(
                    name = "Islamic Studies",
                    iconName = "islamiat",
                    chapters = listOf(
                        Chapter(1, "Quran-o-Hadith Hidayat k Sarchashmay"),
                        Chapter(2, "Aqeeda-e-Akhirat aur Eisaar"),
                        Chapter(3, "Ibadat ki Roohani-o-Ijtimai Ahmiat"),
                        Chapter(4, "Seerat-e-Nabvi k Akhlaqi Pehlu"),
                        Chapter(5, "Islamic Culture and Civilization"),
                        Chapter(6, "Modern Social Issues and Islamic Guidance")
                    )
                ),
                Subject(
                    name = "Pakistan Studies",
                    iconName = "pak_studies",
                    chapters = listOf(
                        Chapter(6, "History of Pakistan - Part II"),
                        Chapter(7, "Foreign Relations of Pakistan"),
                        Chapter(8, "Economic Development of Pakistan"),
                        Chapter(9, "Population, Society and Culture of Pakistan"),
                        Chapter(10, "Environmental Issues and Protective Laws")
                    )
                )
            )
        ),

        // ==================== GRADE 11 (Intermediate Part I) ====================
        GradeClass(
            level = 11,
            displayName = "11th Grade (FSc Part I)",
            subjects = listOf(
                Subject(
                    name = "English",
                    iconName = "english",
                    chapters = listOf(
                        Chapter(1, "Button, Button (Short Story)"),
                        Chapter(2, "Clearing in the Sky"),
                        Chapter(3, "Dark they were, and Golden-Eyed"),
                        Chapter(4, "Thank You, M'am"),
                        Chapter(5, "The Piece of String"),
                        Chapter(6, "The Reward"),
                        Chapter(7, "The Use of Force"),
                        Chapter(8, "The Gulistan of Sa'di"),
                        Chapter(9, "The Foolish Quack"),
                        Chapter(10, "A Mild Attack of Locusts"),
                        Chapter(11, "I Have a Dream"),
                        Chapter(12, "The Gift of the Magi"),
                        Chapter(13, "God be Praised"),
                        Chapter(14, "Overcoat"),
                        Chapter(15, "The Angel and the Author"),
                        Chapter(16, "Heat Lightning (Play 1)"),
                        Chapter(17, "Visit to a Small Planet (Play 2)"),
                        Chapter(18, "The Oyster and the Pearl (Play 3)"),
                        Chapter(19, "Selected Poems compilation")
                    )
                ),
                Subject(
                    name = "Urdu",
                    iconName = "urdu",
                    chapters = listOf(
                        Chapter(1, "Asba-e-Nukta"),
                        Chapter(2, "Apni Madad Aap"),
                        Chapter(3, "Adabi Latifay"),
                        Chapter(4, "Sabaq-e-Zindagi aur selected Ghazliat")
                    )
                ),
                Subject(
                    name = "Physics",
                    iconName = "physics",
                    chapters = listOf(
                        Chapter(1, "Measurements"),
                        Chapter(2, "Vectors and Equilibrium"),
                        Chapter(3, "Motion and Force"),
                        Chapter(4, "Work and Energy"),
                        Chapter(5, "Circular Motion"),
                        Chapter(6, "Fluid Dynamics"),
                        Chapter(7, "Oscillations"),
                        Chapter(8, "Waves"),
                        Chapter(9, "Physical Optics"),
                        Chapter(10, "Optical Instruments"),
                        Chapter(11, "Heat and Thermodynamics")
                    )
                ),
                Subject(
                    name = "Chemistry",
                    iconName = "chemistry",
                    chapters = listOf(
                        Chapter(1, "Basic Concepts"),
                        Chapter(2, "Experimental Techniques"),
                        Chapter(3, "Gases"),
                        Chapter(4, "Liquids and Solids"),
                        Chapter(5, "Atomic Structure"),
                        Chapter(6, "Chemical Bonding"),
                        Chapter(7, "Thermochemistry"),
                        Chapter(8, "Chemical Equilibrium"),
                        Chapter(9, "Solutions"),
                        Chapter(10, "Electrochemistry"),
                        Chapter(11, "Reaction Kinetics")
                    )
                ),
                Subject(
                    name = "Mathematics",
                    iconName = "math",
                    chapters = listOf(
                        Chapter(1, "Number Systems"),
                        Chapter(2, "Sets, Functions and Groups"),
                        Chapter(3, "Matrices and Determinants"),
                        Chapter(4, "Quadratic Equations"),
                        Chapter(5, "Partial Fractions"),
                        Chapter(6, "Sequences and Series"),
                        Chapter(7, "Permutation, Combination and Probability"),
                        Chapter(8, "Mathematical Induction and Binomial Theorem"),
                        Chapter(9, "Fundamentals of Trigonometry"),
                        Chapter(10, "Trigonometric Identities"),
                        Chapter(11, "Trigonometric Functions and their Graphs"),
                        Chapter(12, "Application of Trigonometry"),
                        Chapter(13, "Inverse Trigonometric Functions"),
                        Chapter(14, "Solutions of Trigonometric Equations")
                    )
                ),
                Subject(
                    name = "Biology",
                    iconName = "biology",
                    chapters = listOf(
                        Chapter(1, "Introduction"),
                        Chapter(2, "Biological Molecules"),
                        Chapter(3, "Enzymes"),
                        Chapter(4, "The Cell"),
                        Chapter(5, "Variety of Life"),
                        Chapter(6, "Kingdom Prokaryotae"),
                        Chapter(7, "The Kingdom Protista"),
                        Chapter(8, "Fungi"),
                        Chapter(9, "Kingdom Plantae"),
                        Chapter(10, "Kingdom Animalia"),
                        Chapter(11, "Bioenergetics"),
                        Chapter(12, "Nutrition"),
                        Chapter(13, "Gaseous Exchange"),
                        Chapter(14, "Transport")
                    )
                ),
                Subject(
                    name = "Computer Science",
                    iconName = "computer",
                    chapters = listOf(
                        Chapter(1, "Basics of Information Technology"),
                        Chapter(2, "Information Networks"),
                        Chapter(3, "Data Communications"),
                        Chapter(4, "Applications and Uses of Computers"),
                        Chapter(5, "Computer Architecture"),
                        Chapter(6, "Security, Copyright and the Law"),
                        Chapter(7, "Windows Operating System"),
                        Chapter(8, "Word Processing"),
                        Chapter(9, "Spread Sheet"),
                        Chapter(10, "Fundamentals of the Internet")
                    )
                ),
                Subject(
                    name = "Tarjuma-tul-Quran Majeed",
                    iconName = "quran",
                    chapters = listOf(
                        Chapter(1, "Surah Al-Fatihah, Al-Baqarah, Aal-e-Imran"),
                        Chapter(2, "Surah An-Nisa, Al-Ma'idah, Al-An'am"),
                        Chapter(3, "Surah Al-A'raf, Al-Anfal, At-Tawbah"),
                        Chapter(4, "Surah Yunus, Hud, Yusuf"),
                        Chapter(5, "Surah Ar-Ra'd, Ibrahim, Al-Hijr")
                    )
                ),
                Subject(
                    name = "Islamic Studies",
                    iconName = "islamiat",
                    chapters = listOf(
                        Chapter(1, "Tauheed, Risalat aur Aakhirat"),
                        Chapter(2, "Ibadat aur Mujahida-e-Nafs"),
                        Chapter(3, "Khutba Hajjat-ul-Wida (Human Rights)"),
                        Chapter(4, "Role Model of Seerat in daily routine"),
                        Chapter(5, "Jihad and its rules")
                    )
                )
            )
        ),

        // ==================== GRADE 12 (Intermediate Part II) ====================
        GradeClass(
            level = 12,
            displayName = "12th Grade (FSc Part II)",
            subjects = listOf(
                Subject(
                    name = "English",
                    iconName = "english",
                    chapters = listOf(
                        Chapter(1, "The Dying Sun (Selected Prose)"),
                        Chapter(2, "Using the Scientific Method"),
                        Chapter(3, "Why Boys Fail in College"),
                        Chapter(4, "End of Term"),
                        Chapter(5, "On Destroying Books"),
                        Chapter(6, "A Man Who Was a Hospital"),
                        Chapter(7, "My Financial Career"),
                        Chapter(8, "China's Way to Progress"),
                        Chapter(9, "Hunger and Population Explosion"),
                        Chapter(10, "Jewel of the World"),
                        Chapter(11, "First Year at Harrow (Heroes)"),
                        Chapter(12, "Hitch-Hiking Across the Sahara"),
                        Chapter(13, "Sir Alexander Fleming"),
                        Chapter(14, "Louis Pasteur"),
                        Chapter(15, "Mustafa Kamal"),
                        Chapter(16, "Goodbye Mr. Chips (Ch 1-6)"),
                        Chapter(17, "Goodbye Mr. Chips (Ch 7-12)"),
                        Chapter(18, "Goodbye Mr. Chips (Ch 13-18)")
                    )
                ),
                Subject(
                    name = "Urdu",
                    iconName = "urdu",
                    chapters = listOf(
                        Chapter(1, "Munajat-e-Be-Awaam"),
                        Chapter(2, "Adabi Khutbat"),
                        Chapter(3, "Afsanay aur Drama compiled"),
                        Chapter(4, "Jadeed Urdu Shaeri (Selected Ghazals)")
                    )
                ),
                Subject(
                    name = "Physics",
                    iconName = "physics",
                    chapters = listOf(
                        Chapter(12, "Electrostatics"),
                        Chapter(13, "Current Electricity"),
                        Chapter(14, "Electromagnetism"),
                        Chapter(15, "Electromagnetic Induction"),
                        Chapter(16, "Alternating Current"),
                        Chapter(17, "Physics of Solids"),
                        Chapter(18, "Electronics"),
                        Chapter(19, "Dawn of Modern Physics"),
                        Chapter(20, "Atomic Spectra"),
                        Chapter(21, "Nuclear Physics")
                    )
                ),
                Subject(
                    name = "Chemistry",
                    iconName = "chemistry",
                    chapters = listOf(
                        Chapter(1, "Periodic Classification of Elements"),
                        Chapter(2, "s-Block Elements"),
                        Chapter(3, "Group III-A and IV-A Elements"),
                        Chapter(4, "Group V-A and VI-A Elements"),
                        Chapter(5, "The Halogens and the Noble Gases"),
                        Chapter(6, "Transition Elements"),
                        Chapter(7, "Principles of Organic Chemistry"),
                        Chapter(8, "Aliphatic Hydrocarbons"),
                        Chapter(9, "Aromatic Hydrocarbons"),
                        Chapter(10, "Alkyl Halides"),
                        Chapter(11, "Alcohols, Phenols and Ethers"),
                        Chapter(12, "Aldehydes and Ketones"),
                        Chapter(13, "Carboxylic Acids"),
                        Chapter(14, "Macromolecules"),
                        Chapter(15, "Chemical Industries in Pakistan"),
                        Chapter(16, "Environmental Chemistry")
                    )
                ),
                Subject(
                    name = "Mathematics",
                    iconName = "math",
                    chapters = listOf(
                        Chapter(1, "Functions and Limits"),
                        Chapter(2, "Differentiation"),
                        Chapter(3, "Integration"),
                        Chapter(4, "Introduction to Analytic Geometry"),
                        Chapter(5, "Linear Inequalities and LP"),
                        Chapter(6, "Conic Section"),
                        Chapter(7, "Vectors")
                    )
                ),
                Subject(
                    name = "Biology",
                    iconName = "biology",
                    chapters = listOf(
                        Chapter(15, "Homeostasis"),
                        Chapter(16, "Support and Movement"),
                        Chapter(17, "Coordination and Control"),
                        Chapter(18, "Reproduction"),
                        Chapter(19, "Growth and Development"),
                        Chapter(20, "Chromosomes and DNA"),
                        Chapter(21, "Cell Cycle"),
                        Chapter(22, "Variation and Genetics"),
                        Chapter(23, "Biotechnology"),
                        Chapter(24, "Evolution"),
                        Chapter(25, "Ecosystem"),
                        Chapter(26, "Some Major Ecosystems"),
                        Chapter(27, "Man and His Environment")
                    )
                ),
                Subject(
                    name = "Computer Science",
                    iconName = "computer",
                    chapters = listOf(
                        Chapter(1, "Data Basics"),
                        Chapter(2, "Database Concepts"),
                        Chapter(3, "Database Design Process"),
                        Chapter(4, "Data Integrity and Normalization"),
                        Chapter(5, "MS Access Basics"),
                        Chapter(6, "Table and Query in Access"),
                        Chapter(7, "MS Access Forms and Reports"),
                        Chapter(8, "Getting Started with C"),
                        Chapter(9, "Elements of C"),
                        Chapter(10, "Input and Output in C"),
                        Chapter(11, "Decision Constructs in C"),
                        Chapter(12, "Loop Constructs in C"),
                        Chapter(13, "Functions in C"),
                        Chapter(14, "File Handling in C")
                    )
                ),
                Subject(
                    name = "Tarjuma-tul-Quran Majeed",
                    iconName = "quran",
                    chapters = listOf(
                        Chapter(1, "Surah Maryam to Surah Al-Anbiya"),
                        Chapter(2, "Surah Al-Hajj to Surah Al-Furqan"),
                        Chapter(3, "Surah Ash-Shu'ara to Surah Al-Ankabut")
                    )
                ),
                Subject(
                    name = "Pakistan Studies",
                    iconName = "pak_studies",
                    chapters = listOf(
                        Chapter(1, "Islam and Pakistan's Ideology"),
                        Chapter(2, "Historical Perspective of Pakistan"),
                        Chapter(3, "Physical Features, Geo-Strategic Status"),
                        Chapter(4, "Economic & Administrative setup")
                    )
                )
            )
        )
    )

    // Pre-populated local high-quality Question Bank aligning core sections of PTB/NBF Board Syllabus tests
    val questionBank: List<Question> by lazy {
        PhysicsQuestions.questions +
        ChemistryQuestions.questions +
        MathBiologyQuestions.questions +
        legacyQuestions
    }

    private val legacyQuestions = listOf(
        // ==================== 9th GRADE PHYSICS ====================
        // Chapter 1: Physical Quantities and Measurement
        Question(
            id = "9p_1_m1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Physical Quantities and Measurement",
            type = QuestionType.MCQ,
            questionText = "Which of the following is the SI unit of luminous intensity?",
            options = listOf("Ampere", "Candela", "Mole", "Kelvin"),
            correctAnswer = "1", // Candela
            marks = 1
        ),
        Question(
            id = "9p_1_m2",
            classLevel = 9,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Physical Quantities and Measurement",
            type = QuestionType.MCQ,
            questionText = "A student measures the thickness of a wire using a screw gauge of least count 0.01 mm. The reading is best described as having precision of:",
            options = listOf("0.1 mm", "0.01 mm", "0.001 cm", "0.1 cm"),
            correctAnswer = "1",
            marks = 1
        ),
        Question(
            id = "9p_1_s1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Physical Quantities and Measurement",
            type = QuestionType.SHORT,
            questionText = "Define base quantities and list at least three examples with their SI units.",
            correctAnswer = "Base quantities are the quantities on the basis of which other quantities are expressed. Examples: 1. Length (meter), 2. Mass (kilogram), 3. Time (second).",
            marks = 2
        ),
        Question(
            id = "9p_1_s2",
            classLevel = 9,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Physical Quantities and Measurement",
            type = QuestionType.SHORT,
            questionText = "What is meant by scientific notation? Express 0.0000548 kg in scientific notation.",
            correctAnswer = "Scientific notation is a way of writing numbers that are too big or too small in powers of ten. 0.0000548 kg can be written as 5.48 × 10⁻⁵ kg.",
            marks = 2
        ),
        Question(
            id = "9p_1_l1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Physical Quantities and Measurement",
            type = QuestionType.LONG,
            questionText = "Describe the construction and working of a Screw Gauge (Micrometer). Explain how zero error is calculated and retracted.",
            correctAnswer = "A screw gauge consists of a U-shaped metal frame with an anvil, spindle, thimble, main scale, circular scale, and ratchet. Zero error is determined by closing the gap: if zero of circular scale matches index line, error is zero. If it lies above, error is negative. If below, positive. Corrected reading = Observed reading - Zero Error.",
            marks = 5
        ),

        // Chapter 2: Kinematics
        Question(
            id = "9p_2_m1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 2,
            chapterName = "Kinematics",
            type = QuestionType.MCQ,
            questionText = "Change in position is called:",
            options = listOf("Speed", "Velocity", "Displacement", "Acceleration"),
            correctAnswer = "2", // Displacement
            marks = 1
        ),
        Question(
            id = "9p_2_m2",
            classLevel = 9,
            subject = "Physics",
            chapterId = 2,
            chapterName = "Kinematics",
            type = QuestionType.MCQ,
            questionText = "A ball is thrown vertically upward. Its velocity at the highest point is:",
            options = listOf("10 m/s", "0 m/s", "9.8 m/s", "Constant"),
            correctAnswer = "1", // 0 m/s
            marks = 1
        ),
        Question(
            id = "9p_2_s1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 2,
            chapterName = "Kinematics",
            type = QuestionType.SHORT,
            questionText = "Differentiate between Rest and Motion with examples.",
            correctAnswer = "A body is in rest if it does not change its position with respect to its surroundings (e.g., a book lying on table). A body is in motion if it changes its position (e.g., fish swimming in water).",
            marks = 2
        ),
        Question(
            id = "9p_2_s2",
            classLevel = 9,
            subject = "Physics",
            chapterId = 2,
            chapterName = "Kinematics",
            type = QuestionType.SHORT,
            questionText = "Define acceleration. Write its formula and SI unit.",
            correctAnswer = "Acceleration is the rate of change of velocity of a body. Formula: a = (Vf - Vi) / t. SI Unit: m/s² (meter per second squared).",
            marks = 2
        ),
        Question(
            id = "9p_2_l1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 2,
            chapterName = "Kinematics",
            type = QuestionType.LONG,
            questionText = "Derive the Third Equation of Motion (2as = Vf² - Vi²) using a speed-time graph.",
            correctAnswer = "By measuring total area under the speed-time graph (which represents a trapezium OABC): Area S = 1/2 * (sum of parallel sides) * height = 1/2 * (OA + BC) * OC. OA = Vi, BC = Vf, OC = t. Multiplying both sides by acceleration slope BC/OC, we obtain 2as = Vf² - Vi².",
            marks = 5
        ),

        // Chapter 3: Dynamics
        Question(
            id = "9p_3_m1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 3,
            chapterName = "Dynamics",
            type = QuestionType.MCQ,
            questionText = "Form of inertia depends entirely on:",
            options = listOf("Velocity", "Mass", "Force", "Volume"),
            correctAnswer = "1", // Mass
            marks = 1
        ),
        Question(
            id = "9p_3_s1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 3,
            chapterName = "Dynamics",
            type = QuestionType.SHORT,
            questionText = "State Newton's Second Law of Motion and write its mathematical equation.",
            correctAnswer = "When a net force acts on a body, it produces acceleration in the body in the direction of the net force, which is directly proportional to net force and inversely proportional to its mass. Equation: F = ma.",
            marks = 2
        ),
        Question(
            id = "9p_3_l1",
            classLevel = 9,
            subject = "Physics",
            chapterId = 3,
            chapterName = "Dynamics",
            type = QuestionType.LONG,
            questionText = "Define friction. What are the methods of reducing friction in machines?",
            correctAnswer = "Friction is a force that opposes motion. Methods to reduce friction include: 1. Making sliding surfaces highly smooth, 2. Lubricating sliding parts with oil or grease, 3. Using ball bearings or roller bearings to convert sliding friction into rolling friction.",
            marks = 5
        ),

        // ==================== 9th GRADE CHEMISTRY ====================
        // Chapter 1: Fundamentals of Chemistry
        Question(
            id = "9c_1_m1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.MCQ,
            questionText = "The empirical formula of Benzene is:",
            options = listOf("CH", "C6H6", "C3H3", "CHO"),
            correctAnswer = "0", // CH
            marks = 1
        ),
        Question(
            id = "9c_1_s1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.SHORT,
            questionText = "Define atomic mass and relative atomic mass.",
            correctAnswer = "Relative atomic mass is the mass of an atom of an element as compared to 1/12th the mass of an atom of carbon-12. Atomic mass is the absolute mass of a single atom expressed in grams.",
            marks = 2
        ),
        Question(
            id = "9c_1_l1",
            classLevel = 9,
            subject = "Chemistry",
            chapterId = 1,
            chapterName = "Fundamentals of Chemistry",
            type = QuestionType.LONG,
            questionText = "Differentiate between Mixtures and Compounds. Provide at least four distinct points of differences with examples.",
            correctAnswer = "1. Compound is formed by chemical combination of elements, Mixture is by simple mixing. 2. Compound always has fixed ratio by mass, Mixture does not. 3. Elements lose identity in compound, components retain properties in mixture. 4. Compound components cannot be separated physically, mixture components can be.",
            marks = 5
        ),

        // ==================== 9th GRADE MATHEMATICS ====================
        // Chapter 1: Real Numbers
        Question(
            id = "9m_1_m1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Real Numbers",
            type = QuestionType.MCQ,
            questionText = "Which of the following numbers is irrational?",
            options = listOf("2", "sqrt(2)", "0.5", "3/4"),
            correctAnswer = "1", // sqrt(2)
            marks = 1
        ),
        Question(
            id = "9m_1_s1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Real Numbers",
            type = QuestionType.SHORT,
            questionText = "Differentiate between rational and irrational numbers with one example each.",
            correctAnswer = "A rational number is any number that can be written as p/q where p and q are integers and q is not equal to 0 (e.g., 1/2). An irrational number is a number that cannot be expressed as a simple fraction (e.g., square root of 2).",
            marks = 2
        ),
        Question(
            id = "9m_1_l1",
            classLevel = 9,
            subject = "Mathematics",
            chapterId = 1,
            chapterName = "Real Numbers",
            type = QuestionType.LONG,
            questionText = "State and explain the major properties of Real Numbers with respect to addition.",
            correctAnswer = "Properties include: 1. Closure property: For all a,b in R, a+b is in R. 2. Commutative property: a+b = b+a. 3. Associative property: (a+b)+c = a+(b+c). 4. Identity element: a + 0 = a. 5. Additive Inverse: a + (-a) = 0.",
            marks = 5
        ),

        // ==================== 9th GRADE ENGLISH ====================
        Question(
            id = "9eng_1_m1",
            classLevel = 9,
            subject = "English",
            chapterId = 1,
            chapterName = "Hazrat Muhammad Rasulullah ﷺ – A Mercy for All Creation",
            type = QuestionType.MCQ,
            questionText = "Muhammad Rasulullah ﷺ is described in the Holy Quran as a mercy for:",
            options = listOf("The Arabs only", "The Quraish only", "All Creation and Worlds", "The Middle East"),
            correctAnswer = "2", // All Creation and Worlds
            marks = 1
        ),
        Question(
            id = "9eng_1_s1",
            classLevel = 9,
            subject = "English",
            chapterId = 1,
            chapterName = "Hazrat Muhammad Rasulullah ﷺ – A Mercy for All Creation",
            type = QuestionType.SHORT,
            questionText = "How did Hazrat Muhammad Rasulullah ﷺ transform human society?",
            correctAnswer = "He ﷺ abolished ignorance and tribal warfare, established justice and equality, raised the status of women, and united humanity under the message of monotheism and moral virtue.",
            marks = 2
        ),

        // ==================== 9th GRADE URDU ====================
        Question(
            id = "9u_1_m1",
            classLevel = 9,
            subject = "Urdu",
            chapterId = 1,
            chapterName = "Hijrat-e-Nabvi (S.A.W)",
            type = QuestionType.MCQ,
            questionText = "Hijrat-e-Nabvi k waqt Aap (S.A.W) ne kis ko farmaya k un k bistar par soyen?",
            options = listOf("Hazrat Abu Bakr (R.A)", "Hazrat Ali (R.A)", "Hazrat Usman (R.A)", "Hazrat Umar (R.A)"),
            correctAnswer = "1",
            marks = 1
        ),

        // ==================== 9th GRADE TARJUMA-TUL-QURAN ====================
        Question(
            id = "9q_2_m1",
            classLevel = 9,
            subject = "Tarjuma-tul-Quran Majeed",
            chapterId = 2,
            chapterName = "Surah Maryam",
            type = QuestionType.MCQ,
            questionText = "Surah Maryam Quran-e-Pak ki kaunsi Surah hai?",
            options = listOf("Madni", "Makki", "Both", "None"),
            correctAnswer = "1", // Makki
            marks = 1
        ),
        Question(
            id = "9q_2_s1",
            classLevel = 9,
            subject = "Tarjuma-tul-Quran Majeed",
            chapterId = 2,
            chapterName = "Surah Maryam",
            type = QuestionType.SHORT,
            questionText = "Mention the main topic discussed in Surah Maryam.",
            correctAnswer = "Surah Maryam mainly discusses the miracles of Allah Almighty's power, such as the birth of Hazrat Yahya (A.S) to Hazrat Zakariya (A.S) in old age, and the birth of Hazrat Isa (A.S) from Hazrat Maryam (A.S) without a father.",
            marks = 2
        ),

        // ==================== 10th GRADE PHYSICS ====================
        // Chapter 10: Simple Harmonic Motion and Waves
        Question(
            id = "10p_10_m1",
            classLevel = 10,
            subject = "Physics",
            chapterId = 10,
            chapterName = "Simple Harmonic Motion and Waves",
            type = QuestionType.MCQ,
            questionText = "Which of the following forms of waves do not require a material medium for propagation?",
            options = listOf("Sound waves", "Water waves", "Radio waves", "Strings waves"),
            correctAnswer = "2", // Radio waves
            marks = 1
        ),
        Question(
            id = "10p_10_s1",
            classLevel = 10,
            subject = "Physics",
            chapterId = 10,
            chapterName = "Simple Harmonic Motion and Waves",
            type = QuestionType.SHORT,
            questionText = "Define Simple Harmonic Motion (SHM). Highlight its two essential conditions.",
            correctAnswer = "SHM occurs when the net force is directly proportional to the displacement from mean position and is always directed towards the mean position (a ∝ -x). Essential conditions: 1. Presence of restoring force, 2. Inertia.",
            marks = 2
        ),

        // ==================== 10th GRADE COMPUTER SCIENCE ====================
        // Chapter 3: Programming Fundamentals
        Question(
            id = "10cs_1_m1",
            classLevel = 10,
            subject = "Computer Science",
            chapterId = 3,
            chapterName = "Programming Fundamentals",
            type = QuestionType.MCQ,
            questionText = "Which of the following escape sequences is used to produce a newline in C language?",
            options = listOf("\\t", "\\n", "\\b", "\\a"),
            correctAnswer = "1", // \n
            marks = 1
        ),
        Question(
            id = "10cs_1_s1",
            classLevel = 10,
            subject = "Computer Science",
            chapterId = 3,
            chapterName = "Programming Fundamentals",
            type = QuestionType.SHORT,
            questionText = "What is a compiler? Why is it needed in programming?",
            correctAnswer = "A compiler is a language translator that converts high-level programming code (such as C source code) into low-level machine code that the computer's CPU can execute directly.",
            marks = 2
        ),

        // ==================== 11th GRADE PHYSICS ====================
        // Chapter 1: Measurements
        Question(
            id = "11p_1_m1",
            classLevel = 11,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Measurements",
            type = QuestionType.MCQ,
            questionText = "The dimension of force is:",
            options = listOf("[MLT⁻¹]", "[MLT⁻²]", "[ML²T⁻²]", "[M⁻¹LT⁻²]"),
            correctAnswer = "1", // [MLT^-2]
            marks = 1
        ),
        Question(
            id = "11p_1_s1",
            classLevel = 11,
            subject = "Physics",
            chapterId = 1,
            chapterName = "Measurements",
            type = QuestionType.SHORT,
            questionText = "Explain the difference between precision and accuracy in laboratory measurements.",
            correctAnswer = "Precision is determined by the instrument's least count (how close measurements are to each other), while Accuracy is determined by how close the fractional/measured value is to the true/standard value.",
            marks = 2
        ),

        // ==================== 12th GRADE BIOLOGY ====================
        // Chapter 15: Homeostasis
        Question(
            id = "12b_15_m1",
            classLevel = 12,
            subject = "Biology",
            chapterId = 15,
            chapterName = "Homeostasis",
            type = QuestionType.MCQ,
            questionText = "Hydrating plants in highly salted soil will cause them to:",
            options = listOf("Gain water and become turgid", "Lose water and plasmolyse", "Remain unaffected", "Explode internally"),
            correctAnswer = "1", // plasmolyse
            marks = 1
        ),
        Question(
            id = "12b_15_s1",
            classLevel = 12,
            subject = "Biology",
            chapterId = 15,
            chapterName = "Homeostasis",
            type = QuestionType.SHORT,
            questionText = "Differentiate between Osmoregulation and Thermoregulation.",
            correctAnswer = "Osmoregulation is the regulation of water content and salts in body fluids. Thermoregulation is the maintenance of internal body temperature within a tolerable range.",
            marks = 2
        )
    )
}
