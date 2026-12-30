package com.example.data.content

import com.example.data.FlashcardItem
import com.example.data.MatchPair
import com.example.data.MemoryTrick
import com.example.data.QuizQuestion
import com.example.data.SubjectId
import com.example.data.TrueFalseItem

object QuizAndFunData {

    val quizQuestions: List<QuizQuestion> = listOf(
        // MATHEMATICS (10)
        QuizQuestion(
            id = "q_m1", subjectId = SubjectId.MATH,
            question = "Which of the following is an IRRATIONAL number?",
            options = listOf("√16", "22/7", "√3", "0.25"),
            correctIndex = 2,
            explanation = "√3 = 1.73205... is non-terminating and non-repeating, so it is irrational. √16 = 4 and 22/7 is rational.",
            hint = "Jiska exact square root na nikle!"
        ),
        QuizQuestion(
            id = "q_m2", subjectId = SubjectId.MATH,
            question = "Degree of the zero polynomial is:",
            options = listOf("0", "1", "Not defined", "Infinity"),
            correctIndex = 2,
            explanation = "Zero polynomial (p(x) = 0) can be written as 0·x^n for any n, so its degree is NOT defined.",
            hint = "Zero ko kisi bhi power se multiply kar sakte hain."
        ),
        QuizQuestion(
            id = "q_m3", subjectId = SubjectId.MATH,
            question = "If x + y + z = 0, then x³ + y³ + z³ equals:",
            options = listOf("0", "3xyz", "xyz", "x+y+z"),
            correctIndex = 1,
            explanation = "Standard algebraic identity: whenever x+y+z = 0, x³+y³+z³ = 3xyz.",
            hint = "Teen ke saath xyz!"
        ),
        QuizQuestion(
            id = "q_m4", subjectId = SubjectId.MATH,
            question = "Point (−3, 5) lies in which quadrant?",
            options = listOf("I Quadrant", "II Quadrant", "III Quadrant", "IV Quadrant"),
            correctIndex = 1,
            explanation = "Sign pattern: I (+,+), II (−,+), III (−,−), IV (+,−). Here x is negative and y is positive → II Quadrant.",
            hint = "Left side (x−) aur upar (y+)."
        ),
        QuizQuestion(
            id = "q_m5", subjectId = SubjectId.MATH,
            question = "Sum of opposite angles of a cyclic quadrilateral is:",
            options = listOf("90°", "120°", "180°", "360°"),
            correctIndex = 2,
            explanation = "Opposite angles of any cyclic quadrilateral are supplementary, so their sum is 180°.",
            hint = "Ek straight line jitna!"
        ),
        QuizQuestion(
            id = "q_m6", subjectId = SubjectId.MATH,
            question = "Value of 125^(1/3) is:",
            options = listOf("25", "5", "15", "3"),
            correctIndex = 1,
            explanation = "125 = 5 × 5 × 5 = 5³. So (5³)^(1/3) = 5.",
            hint = "Kaun se number ko 3 baar multiply karne se 125 aata hai?"
        ),
        QuizQuestion(
            id = "q_m7", subjectId = SubjectId.MATH,
            question = "Angle in a semicircle is always:",
            options = listOf("60°", "90°", "120°", "180°"),
            correctIndex = 1,
            explanation = "Diameter makes 180° at the center, so half of it at the circle boundary is 90°.",
            hint = "Right angle!"
        ),
        QuizQuestion(
            id = "q_m8", subjectId = SubjectId.MATH,
            question = "Volume of a sphere of radius r is:",
            options = listOf("4πr²", "(2/3)πr³", "(4/3)πr³", "(1/3)πr²h"),
            correctIndex = 2,
            explanation = "Sphere volume formula is (4/3)πr³, while (2/3)πr³ is for a hemisphere.",
            hint = "Fraction 4/3 aur r cube!"
        ),
        QuizQuestion(
            id = "q_m9", subjectId = SubjectId.MATH,
            question = "Area of an equilateral triangle of side 4 cm is:",
            options = listOf("4√3 cm²", "8√3 cm²", "16 cm²", "2√3 cm²"),
            correctIndex = 0,
            explanation = "(√3 / 4) × a² = (√3 / 4) × 16 = 4√3 cm².",
            hint = "Formula: (√3 / 4) × side²"
        ),
        QuizQuestion(
            id = "q_m10", subjectId = SubjectId.MATH,
            question = "Graph of x = 5 is a straight line parallel to:",
            options = listOf("X-axis", "Y-axis", "Origin", "Diagonal"),
            correctIndex = 1,
            explanation = "For x = 5, x stays constant while y changes up and down — making a vertical line parallel to Y-axis.",
            hint = "x fixed hai, line seedhi khadi rahegi."
        ),

        // SCIENCE (10)
        QuizQuestion(
            id = "q_s1", subjectId = SubjectId.SCIENCE,
            question = "25°C on the Kelvin scale is equal to:",
            options = listOf("248 K", "273 K", "298 K", "300 K"),
            correctIndex = 2,
            explanation = "K = °C + 273 = 25 + 273 = 298 K.",
            hint = "Bas 273 add kar do!"
        ),
        QuizQuestion(
            id = "q_s2", subjectId = SubjectId.SCIENCE,
            question = "Which organelle is known as the 'Powerhouse of the Cell'?",
            options = listOf("Ribosome", "Lysosome", "Mitochondria", "Golgi body"),
            correctIndex = 2,
            explanation = "Mitochondria produces ATP (energy currency) during cellular respiration.",
            hint = "ATP energy generator!"
        ),
        QuizQuestion(
            id = "q_s3", subjectId = SubjectId.SCIENCE,
            question = "Which tissue transports water in plants?",
            options = listOf("Phloem", "Xylem", "Collenchyma", "Parenchyma"),
            correctIndex = 1,
            explanation = "Xylem carries water & minerals upward from roots to leaves.",
            hint = "Xylem = Jal (water)!"
        ),
        QuizQuestion(
            id = "q_s4", subjectId = SubjectId.SCIENCE,
            question = "SI unit of Force is:",
            options = listOf("Joule", "Watt", "Newton", "Pascal"),
            correctIndex = 2,
            explanation = "Force = mass × acceleration (kg·m/s²), called 1 Newton (N).",
            hint = "Apple girne wale scientist ka naam!"
        ),
        QuizQuestion(
            id = "q_s5", subjectId = SubjectId.SCIENCE,
            question = "Who discovered the Neutron?",
            options = listOf("J.J. Thomson", "Rutherford", "James Chadwick", "Dalton"),
            correctIndex = 2,
            explanation = "James Chadwick discovered the neutral particle Neutron in 1932.",
            hint = "Name starts with C!"
        ),
        QuizQuestion(
            id = "q_s6", subjectId = SubjectId.SCIENCE,
            question = "Chemical formula of Aluminium Oxide is:",
            options = listOf("AlO", "Al₂O₃", "Al₃O₂", "AlO₃"),
            correctIndex = 1,
            explanation = "Valency of Al is 3 and O is 2. Criss-cross gives Al₂O₃.",
            hint = "Al(3) aur O(2) ko cross karo!"
        ),
        QuizQuestion(
            id = "q_s7", subjectId = SubjectId.SCIENCE,
            question = "What is the molecular mass of H₂O?",
            options = listOf("16 u", "17 u", "18 u", "20 u"),
            correctIndex = 2,
            explanation = "2 × H(1) + 1 × O(16) = 2 + 16 = 18 u.",
            hint = "Hydrogen=1, Oxygen=16."
        ),
        QuizQuestion(
            id = "q_s8", subjectId = SubjectId.SCIENCE,
            question = "If a body starts from rest, its initial velocity (u) is:",
            options = listOf("1 m/s", "9.8 m/s", "0 m/s", "10 m/s"),
            correctIndex = 2,
            explanation = "'Starts from rest' always means u = 0 m/s.",
            hint = "Ruka hua matlab speed zero!"
        ),
        QuizQuestion(
            id = "q_s9", subjectId = SubjectId.SCIENCE,
            question = "Which cell organelle is called the 'Suicide Bag'?",
            options = listOf("Vacuole", "Lysosome", "Nucleus", "Chloroplast"),
            correctIndex = 1,
            explanation = "When a cell gets damaged, Lysosomes burst and digest their own cell using enzymes.",
            hint = "Starts with L!"
        ),
        QuizQuestion(
            id = "q_s10", subjectId = SubjectId.SCIENCE,
            question = "Which muscle is found ONLY in the heart?",
            options = listOf("Smooth muscle", "Striated muscle", "Cardiac muscle", "Voluntary muscle"),
            correctIndex = 2,
            explanation = "Cardiac muscles are involuntary, branched, and work tirelessly throughout life.",
            hint = "Heart doctor ko Cardiologist kehte hain."
        ),

        // SOCIAL SCIENCE (8)
        QuizQuestion(
            id = "q_sst1", subjectId = SubjectId.SST,
            question = "On which date did the Storming of the Bastille take place?",
            options = listOf("14 July 1789", "15 August 1789", "26 January 1791", "10 May 1793"),
            correctIndex = 0,
            explanation = "The French Revolution symbolically began on 14 July 1789 when crowds stormed the Bastille fortress.",
            hint = "July ka 14 tareekh, 1789!"
        ),
        QuizQuestion(
            id = "q_sst2", subjectId = SubjectId.SST,
            question = "Which tax was paid directly to the Church in France?",
            options = listOf("Taille", "Tithe", "GST", "Livre"),
            correctIndex = 1,
            explanation = "Tithe was the 1/10th produce tax levied by the Church; Taille was the direct state tax.",
            hint = "T-I-T-H-E = Church tax!"
        ),
        QuizQuestion(
            id = "q_sst3", subjectId = SubjectId.SST,
            question = "What is the Standard Meridian of India?",
            options = listOf("23°30'N", "82°30'E", "68°7'E", "97°25'E"),
            correctIndex = 1,
            explanation = "82°30'E passing through Mirzapur (UP) is India's Standard Meridian (IST).",
            hint = "Mirzapur, UP se guzarti hai!"
        ),
        QuizQuestion(
            id = "q_sst4", subjectId = SubjectId.SST,
            question = "India is the _____ largest country in the world by area.",
            options = listOf("5th", "6th", "7th", "8th"),
            correctIndex = 2,
            explanation = "India covers 3.28 million sq km (2.4% of world area) and ranks 7th largest.",
            hint = "Lucky number seven!"
        ),
        QuizQuestion(
            id = "q_sst5", subjectId = SubjectId.SST,
            question = "The new, fertile alluvial soil renewed every year by floods is:",
            options = listOf("Bhangar", "Khadar", "Regur", "Laterite"),
            correctIndex = 1,
            explanation = "Khadar is younger, fine, and super fertile compared to older Bhangar soil.",
            hint = "Khad (fertilizer) se yaad rakho!"
        ),
        QuizQuestion(
            id = "q_sst6", subjectId = SubjectId.SST,
            question = "Which of these is NOT a feature of true Democracy?",
            options = listOf("Free & fair elections", "One person one vote", "Military rule", "Rule of law"),
            correctIndex = 2,
            explanation = "Military rule is dictatorship, not democracy where people elect their rulers.",
            hint = "Jahan fauj shasan kare!"
        ),
        QuizQuestion(
            id = "q_sst7", subjectId = SubjectId.SST,
            question = "Which book was written by Jean Jacques Rousseau?",
            options = listOf("The Social Contract", "Das Kapital", "Two Treatises", "Discovery of India"),
            correctIndex = 0,
            explanation = "Rousseau proposed a government based on a social contract between people and representatives.",
            hint = "Social Contract!"
        ),
        QuizQuestion(
            id = "q_sst8", subjectId = SubjectId.SST,
            question = "Which of these is Working Capital in farming?",
            options = listOf("Tractor", "Tube-well", "Seeds & cash", "Land"),
            correctIndex = 2,
            explanation = "Seeds, fertilizers, and cash get consumed during production — so they are working capital.",
            hint = "Jo ek season mein kharch ho jaye!"
        ),

        // ENGLISH (7)
        QuizQuestion(
            id = "q_e1", subjectId = SubjectId.ENGLISH,
            question = "Who wrote 'The Fun They Had'?",
            options = listOf("Robert Frost", "Isaac Asimov", "Vikram Seth", "Katherine Mansfield"),
            correctIndex = 1,
            explanation = "Isaac Asimov wrote this famous sci-fi story set in the year 2157.",
            hint = "Sci-fi legend author!"
        ),
        QuizQuestion(
            id = "q_e2", subjectId = SubjectId.ENGLISH,
            question = "What is the rhyme scheme of 'The Road Not Taken'?",
            options = listOf("ababa", "aabb", "abaab", "abcb"),
            correctIndex = 2,
            explanation = "Each 5-line stanza follows the rhyme pattern A-B-A-A-B.",
            hint = "5 letters: 1st, 3rd, 4th match!"
        ),
        QuizQuestion(
            id = "q_e3", subjectId = SubjectId.ENGLISH,
            question = "In which year was Ustad Bismillah Khan awarded the Bharat Ratna?",
            options = listOf("1995", "2001", "2005", "1947"),
            correctIndex = 1,
            explanation = "He received India's highest civilian honour, the Bharat Ratna, in 2001.",
            hint = "Nayi century ka dusra saal!"
        ),
        QuizQuestion(
            id = "q_e4", subjectId = SubjectId.ENGLISH,
            question = "Indirect speech of: She said, \"I will play tomorrow.\"",
            options = listOf(
                "She said that she will play tomorrow.",
                "She said that she would play the next day.",
                "She said she played yesterday.",
                "She says she would play today."
            ),
            correctIndex = 1,
            explanation = "will → would and tomorrow → the next day in reported speech.",
            hint = "will ka past + tomorrow ka next day!"
        ),
        QuizQuestion(
            id = "q_e5", subjectId = SubjectId.ENGLISH,
            question = "In 'The Sound of Music', who was Evelyn Glennie's mentor?",
            options = listOf("Ron Forbes", "Tommy", "Subramania", "Robert Frost"),
            correctIndex = 0,
            explanation = "Percussionist Ron Forbes noticed Evelyn's potential and taught her to feel vibrations.",
            hint = "Starts with Ron!"
        ),
        QuizQuestion(
            id = "q_e6", subjectId = SubjectId.ENGLISH,
            question = "What does 'Wind' symbolize in Subramania Bharati's poem?",
            options = listOf("Lazy sleep", "Life's challenges", "Summer heat", "Silence"),
            correctIndex = 1,
            explanation = "Wind represents hardships and adversities that break the weak but strengthen the strong.",
            hint = "Mushkilein / Challenges!"
        ),
        QuizQuestion(
            id = "q_e7", subjectId = SubjectId.ENGLISH,
            question = "Choose the correct modal: You _____ obey traffic rules.",
            options = listOf("might", "must", "could", "may"),
            correctIndex = 1,
            explanation = "'must' expresses strong obligation and compulsory rules.",
            hint = "Compulsory rule ke liye!"
        ),

        // HINDI (7)
        QuizQuestion(
            id = "q_h1", subjectId = SubjectId.HINDI,
            question = "'Do Bailon Ki Katha' ke lekhak kaun hain?",
            options = listOf("Kabir Das", "Munshi Premchand", "Rahul Sankrityayan", "Mahadevi Verma"),
            correctIndex = 1,
            explanation = "Munshi Premchand ne Heera-Moti ki yeh amar kahani likhi hai.",
            hint = "Upanyas Samrat!"
        ),
        QuizQuestion(
            id = "q_h2", subjectId = SubjectId.HINDI,
            question = "'Chauraha' shabd mein kaun sa samas hai?",
            options = listOf("Dvandva", "Dvigu", "Tatpurush", "Avyayibhav"),
            correctIndex = 1,
            explanation = "Chauraha = chaar raahon ka samuh. Pehla pad sankhya (4) hai → Dvigu Samas!",
            hint = "Sankhya (number) aaye toh?"
        ),
        QuizQuestion(
            id = "q_h3", subjectId = SubjectId.HINDI,
            question = "'Pratyay' shabd ke kahan lagta hai?",
            options = listOf("Shuru (aage)", "Ant (peeche)", "Beech mein", "Kahin nahi"),
            correctIndex = 1,
            explanation = "Upsarg aage lagta hai, aur Pratyay shabd ke peeche lagkar naya arth banata hai.",
            hint = "P se Peeche = Pratyay!"
        ),
        QuizQuestion(
            id = "q_h4", subjectId = SubjectId.HINDI,
            question = "Tibet yatra mein lekhak ke mangol bhikshu dost ka naam kya tha?",
            options = listOf("Gaya", "Jhuri", "Sumati", "Heera"),
            correctIndex = 2,
            explanation = "Sumati ne Tibet mein lekhak ki poori madad ki thi.",
            hint = "S se shuru hota hai!"
        ),
        QuizQuestion(
            id = "q_h5", subjectId = SubjectId.HINDI,
            question = "Kabir ne sacche Ishwar ka niwas kahan bataya hai?",
            options = listOf("Sirf mandir mein", "Sirf masjid mein", "Har insaan ke dil/saans mein", "Pahadon par"),
            correctIndex = 2,
            explanation = "'Main toh tere paas mein' — Ishwar bahari dikhawe mein nahi, andar hai.",
            hint = "Apne andar!"
        ),
        QuizQuestion(
            id = "q_h6", subjectId = SubjectId.HINDI,
            question = "'Mata-Pita' shabd mein kaun sa samas hai?",
            options = listOf("Dvigu", "Dvandva", "Bahuvrihi", "Karmadharaya"),
            correctIndex = 1,
            explanation = "Dono pad pradhan hain aur beech mein 'aur' (mata aur pita) chhupa hai → Dvandva!",
            hint = "Jahan dash (−) ya 'aur' aaye!"
        ),
        QuizQuestion(
            id = "q_h7", subjectId = SubjectId.HINDI,
            question = "Sant Lallded kis bhasha/region ki kavayitri thin?",
            options = listOf("Kashmir", "Bengal", "Punjab", "Gujarat"),
            correctIndex = 0,
            explanation = "Sant Lallded 14th century ki famous Kashmiri kavayitri thin.",
            hint = "Bharat ka swarg kaha jata hai!"
        )
    )

    val flashcards: List<FlashcardItem> = listOf(
        FlashcardItem("f1", SubjectId.MATH, "(a + b + c)² = ?", "a² + b² + c² + 2ab + 2bc + 2ca", "Algebra"),
        FlashcardItem("f2", SubjectId.MATH, "Heron's Formula", "s = (a+b+c)/2\nArea = √[s(s−a)(s−b)(s−c)]", "Mensuration"),
        FlashcardItem("f3", SubjectId.MATH, "Cone TSA & Volume", "TSA = πr(l + r)\nVol = (1/3)πr²h", "3D Shapes"),
        FlashcardItem("f4", SubjectId.MATH, "Hemisphere CSA & TSA", "CSA = 2πr²\nTSA = 3πr²\nVol = (2/3)πr³", "3D Shapes"),
        FlashcardItem("f5", SubjectId.MATH, "Angle at Center vs Boundary", "Angle at center = 2 × Angle at circumference (same arc)", "Circles"),
        FlashcardItem("f6", SubjectId.MATH, "5 Congruence Criteria", "SAS • ASA • AAS • SSS • RHS (AAA/SSA ❌)", "Triangles"),
        FlashcardItem("f7", SubjectId.SCIENCE, "3 Equations of Motion", "1. v = u + at\n2. s = ut + ½at²\n3. v² − u² = 2as", "Physics"),
        FlashcardItem("f8", SubjectId.SCIENCE, "Celsius → Kelvin", "K = °C + 273\n(0°C = 273 K, 100°C = 373 K)", "Chemistry"),
        FlashcardItem("f9", SubjectId.SCIENCE, "Mitochondria vs Lysosome", "Mitochondria = Powerhouse (ATP)\nLysosome = Suicide Bag", "Biology"),
        FlashcardItem("f10", SubjectId.SCIENCE, "Xylem vs Phloem", "Xylem → Water (Jal)\nPhloem → Food (Phal)", "Tissues"),
        FlashcardItem("f11", SubjectId.SCIENCE, "Isotopes vs Isobars", "Isotopes: Same Z, diff A\nIsobars: Same A, diff Z", "Atom"),
        FlashcardItem("f12", SubjectId.SCIENCE, "Newton's 2nd Law", "F = m × a\nMomentum p = m × v", "Physics"),
        FlashcardItem("f13", SubjectId.SST, "Bastille Stormed Date", "14 July 1789 — French Revolution ki shuruat!", "History"),
        FlashcardItem("f14", SubjectId.SST, "India IST Meridian", "82°30' East (Mirzapur, UP)", "Geography"),
        FlashcardItem("f15", SubjectId.SST, "Bhangar vs Khadar", "Bhangar = Purani mitti\nKhadar = Nayi fertile mitti", "Geography"),
        FlashcardItem("f16", SubjectId.SST, "4 Factors of Production", "Land • Labour • Capital • Human Capital", "Economics"),
        FlashcardItem("f17", SubjectId.ENGLISH, "The Road Not Taken Rhyme", "a b a a b (Poet: Robert Frost)", "Poetry"),
        FlashcardItem("f18", SubjectId.ENGLISH, "Direct → Indirect Words", "today → that day\ntomorrow → next day\nwill → would", "Grammar"),
        FlashcardItem("f19", SubjectId.ENGLISH, "Evelyn Glennie Mentor", "Ron Forbes (feel music via vibrations!)", "Prose"),
        FlashcardItem("f20", SubjectId.HINDI, "Upsarg vs Pratyay", "Upsarg = AAGE lagta hai\nPratyay = PEECHE lagta hai", "Vyakaran"),
        FlashcardItem("f21", SubjectId.HINDI, "Dvigu vs Dvandva Samas", "Dvigu = Number (chauraha)\nDvandva = 'aur' (mata-pita)", "Vyakaran"),
        FlashcardItem("f22", SubjectId.HINDI, "Heera & Moti Ke Maalik", "Jhuri (dayalu) — Lekhak: Premchand", "Kshitij")
    )

    val matchPairs: List<MatchPair> = listOf(
        MatchPair("mp1", SubjectId.SCIENCE, "Mitochondria", "Powerhouse (ATP)"),
        MatchPair("mp2", SubjectId.SCIENCE, "Xylem", "Water Transport"),
        MatchPair("mp3", SubjectId.SCIENCE, "James Chadwick", "Neutron"),
        MatchPair("mp4", SubjectId.MATH, "Sphere Volume", "(4/3)πr³"),
        MatchPair("mp5", SubjectId.MATH, "Cyclic Quad Sum", "180°"),
        MatchPair("mp6", SubjectId.MATH, "x+y+z = 0", "x³+y³+z³ = 3xyz"),
        MatchPair("mp7", SubjectId.SST, "14 July 1789", "Bastille Fort"),
        MatchPair("mp8", SubjectId.SST, "82°30'E", "India IST"),
        MatchPair("mp9", SubjectId.ENGLISH, "Robert Frost", "Road Not Taken"),
        MatchPair("mp10", SubjectId.HINDI, "Chauraha", "Dvigu Samas"),
        MatchPair("mp11", SubjectId.HINDI, "Premchand", "Do Bailon Ki Katha"),
        MatchPair("mp12", SubjectId.SCIENCE, "Lysosome", "Suicide Bag")
    )

    val trueFalseItems: List<TrueFalseItem> = listOf(
        TrueFalseItem("tf1", SubjectId.MATH, "22/7 is an irrational number.", false, "22/7 p/q form mein hai, isliye woh Rational hai! Sirf π irrational hai."),
        TrueFalseItem("tf2", SubjectId.MATH, "Angle in a semicircle is always 90°.", true, "Diameter center pe 180° banata hai, toh boundary pe 90° pakka!"),
        TrueFalseItem("tf3", SubjectId.MATH, "AAA is a valid congruence rule for triangles.", false, "No! AAA se triangles Similar hote hain, Congruent (same size) nahi."),
        TrueFalseItem("tf4", SubjectId.SCIENCE, "Plant cells have a cell wall made of cellulose.", true, "Animal cells mein cell wall nahi hoti, sirf plant cells mein hoti hai!"),
        TrueFalseItem("tf5", SubjectId.SCIENCE, "Displacement can be zero even if distance is not zero.", true, "Ek gol chakkar lagao aur wapas start pe aao: displacement = 0!"),
        TrueFalseItem("tf6", SubjectId.SCIENCE, "Neutron carries a +1 positive charge.", false, "Neutron neutral (0 charge) hota hai! Proton +1 hota hai."),
        TrueFalseItem("tf7", SubjectId.SST, "Tropic of Cancer passes through 8 Indian states.", true, "GJ, RJ, MP, CG, JH, WB, TR, MZ — total 8 states!"),
        TrueFalseItem("tf8", SubjectId.SST, "In France, the 1st and 2nd Estates paid most of the taxes.", false, "Bilkul ulta! Sirf 3rd Estate (90% aam log) tax bharte the."),
        TrueFalseItem("tf9", SubjectId.ENGLISH, "Bismillah Khan won the Bharat Ratna in 2001.", true, "Shehnai maestro ko 2001 mein Bharat Ratna mila tha!"),
        TrueFalseItem("tf10", SubjectId.HINDI, "Pratyay shabd ke aage (shuru mein) lagta hai.", false, "Upsarg aage lagta hai, Pratyay hamesha PEECHE lagta hai!")
    )

    val memoryTricks: List<MemoryTrick> = listOf(
        MemoryTrick(
            id = "mt1", subjectId = SubjectId.SST,
            title = "Tropic of Cancer — 8 States",
            trickText = "\"Garam Chai PiKar Jhansi Wapas Tum Milo\"",
            whatItHelps = "Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram!"
        ),
        MemoryTrick(
            id = "mt2", subjectId = SubjectId.MATH,
            title = "Parallel Lines Z-F-C Hack",
            trickText = "Z = Alternate (Equal) • F = Corresponding (Equal) • C = Co-interior (Sum 180°)",
            whatItHelps = "Lines & Angles ke saare tricky drawing questions 5 second mein!"
        ),
        MemoryTrick(
            id = "mt3", subjectId = SubjectId.SCIENCE,
            title = "Xylem vs Phloem",
            trickText = "Xylem = Jal (water) • Phloem = Phal (food) • B-L-B = Bone-Ligament-Bone",
            whatItHelps = "Tissues chapter mein kabhi confusion nahi hoga!"
        ),
        MemoryTrick(
            id = "mt4", subjectId = SubjectId.MATH,
            title = "Heron's Prime Factor Shortcut",
            trickText = "Square root ke andar lamba multiply mat karo — chhote pairs bana ke bahar nikalo!",
            whatItHelps = "Calculation mistakes 99% khatam ho jati hain!"
        ),
        MemoryTrick(
            id = "mt5", subjectId = SubjectId.SCIENCE,
            title = "Atom Particles — P.E.N",
            trickText = "P = Proton (+), E = Electron (−), N = Neutron (0 charge!)",
            whatItHelps = "Structure of the Atom basic instant recall."
        ),
        MemoryTrick(
            id = "mt6", subjectId = SubjectId.HINDI,
            title = "Samas 1-Second Pehchan",
            trickText = "Dvigu = Digit (Number) • Dvandva = Dash/Aur (Do barabar) • Bahuvrihi = VIP teesra arth",
            whatItHelps = "Hindi Vyakaran ke full marks guaranteed!"
        ),
        MemoryTrick(
            id = "mt7", subjectId = SubjectId.ENGLISH,
            title = "Direct to Indirect Time Machine",
            trickText = "Har present verb aur future modal ko ek kadam PEECCHE (Past) mein dhakel do!",
            whatItHelps = "is→was, can→could, will→would, today→that day!"
        ),
        MemoryTrick(
            id = "mt8", subjectId = SubjectId.SCIENCE,
            title = "Osmosis Balloon Trick",
            trickText = "Hypo = OOO (cell MOTA/swell) • Hyper = SIKUD (shrink) • Iso = Same size!",
            whatItHelps = "Cell chapter ke 3 solutions bilkul pakke!"
        )
    )
}
