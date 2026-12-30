package com.example.data.content

import com.example.data.HalwaCategory
import com.example.data.HalwaLesson
import com.example.data.HalwaStep
import com.example.data.QuizQuestion
import com.example.data.SubjectId

object MathHalwaData {

    val halwaLessons: List<HalwaLesson> = listOf(
        HalwaLesson(
            id = "halwa_rationalise",
            chapterRef = "Ch 1 • Number Systems",
            title = "Root Hatane Ka Jaadu (Rationalisation)",
            tagline = "Denominator se √ ko 10 second mein bhagao!",
            category = HalwaCategory.BASICS,
            difficultyEasyLabel = "BILKUL HALWA",
            desiAnalogy = "Socho denominator mein √ (square root) ek ziddi mehmaan hai jise neeche rehna bilkul pasand nahi! Bas uska dost bulao (ulta sign wala conjugate) aur upar-neeche multiply kar do — √ neeche se chup-chaap gayab ho jata hai!",
            solvedProblemTitle = "Solve: 1 / (√5 − √2)",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Neeche ka SIGN palat do",
                    explanation = "Neeche (√5 − √2) hai na? Minus ko PLUS bana do → (√5 + √2). Isi ko conjugate kehte hain.",
                    mathLine = "Conjugate = √5 + √2"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "Upar aur Neeche dono se multiply",
                    explanation = "Math mein rule hai: kisi number ki value nahi badalni chahiye, isliye same cheez upar aur neeche dono taraf multiply karo.",
                    mathLine = "[1 × (√5 + √2)] / [(√5 − √2)(√5 + √2)]"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Identity magic lagao",
                    explanation = "Neeche dekho: (a − b)(a + b) = a² − b²! Square karte hi dono root ud jayenge!",
                    mathLine = "(√5)² − (√2)² = 5 − 2 = 3"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "Final Halwa Answer!",
                    explanation = "Upar bacha √5 + √2 aur neeche seedha 3. Ek bhi root neeche nahi bacha — ho gaya 2/2 marks!",
                    mathLine = "Answer = (√5 + √2) / 3  ✓"
                )
            ),
            commonMistake = "Bachche aksar sirf neeche conjugate multiply karke upar multiply karna bhool jate hain. Yaad rakho: upar-neeche DONO taraf!",
            shortcutTrick = "Agar neeche √a − √b ho → final answer mein neeche hamesha (a − b) aayega!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_rat_1",
                    subjectId = SubjectId.MATH,
                    question = "1 / (√7 − √6) ko rationalise karne par kya milega?",
                    options = listOf("√7 − √6", "√7 + √6", "1 / (√7 + √6)", "7 + 6"),
                    correctIndex = 1,
                    explanation = "Neeche (√7)² − (√6)² = 7 − 6 = 1 ho jata hai, toh seedha answer √7 + √6!",
                    hint = "7 minus 6 kitna hota hai?"
                ),
                QuizQuestion(
                    id = "hq_rat_2",
                    subjectId = SubjectId.MATH,
                    question = "(3 + √2) ka conjugate kya hoga?",
                    options = listOf("3 + √2", "−3 + √2", "3 − √2", "√2 − 3"),
                    correctIndex = 2,
                    explanation = "Sirf beech ka sign palatna hai: + ko − bana do → 3 − √2!",
                    hint = "Bas beech wala plus minus ban jata hai."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_identities",
            chapterRef = "Ch 2 • Polynomials",
            title = "(a + b)² Aur 3xyz Ka Asli Secret",
            tagline = "Formula ratna band — dabbe (box) se dekho!",
            category = HalwaCategory.ALGEBRA,
            difficultyEasyLabel = "SUPER EASY",
            desiAnalogy = "Maan lo tumhare paas ek bada square khet hai jiski side (a + b) hai. Jab tum usme line khinch ke 4 chhote hisse banate ho: ek a×a ka square (a²), ek b×b ka square (b²), aur DO a×b ke rectangles (2ab)! Isi liye (a+b)² = a² + 2ab + b² hota hai — koi jadoo nahi, seedha aasan dimaag!",
            solvedProblemTitle = "Evaluate: 103 × 107 bina lamba multiply kiye!",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "100 ke aas-paas tod do",
                    explanation = "103 ko likho (100 + 3) aur 107 ko likho (100 + 7). Ab multiplication ekdum bachchon ka khel lagta hai!",
                    mathLine = "103 × 107 = (100 + 3)(100 + 7)"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "Identity (x+a)(x+b) lagao",
                    explanation = "x = 100, a = 3, b = 7. Formula bolta hai: x² + (a+b)x + ab.",
                    mathLine = "100² + (3 + 7)×100 + (3 × 7)"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Teeno pieces ko mind mein calculate karo",
                    explanation = "100² = 10,000 | 10×100 = 1,000 | 3×7 = 21. Kitna aasan hai na?",
                    mathLine = "10000 + 1000 + 21"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "Sabko jod do → Winner!",
                    explanation = "Lo bhai, 5 second mein bina rough work ke exact answer taiyaar!",
                    mathLine = "Answer = 11,021  ✓"
                )
            ),
            commonMistake = "Bahut students (a + b)² ko galti se a² + b² likh dete hain aur 2ab kha jate hain! Hamesha middle term 2ab yaad rakho.",
            shortcutTrick = "Exam mein jab (x)³ + (y)³ + (z)³ dikhe → pehle check karo x+y+z = 0 hai kya? Hai toh seedha 3×x×y×z!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_id_1",
                    subjectId = SubjectId.MATH,
                    question = "(a − b)² ka sahi formula kaun sa hai?",
                    options = listOf("a² − b²", "a² − 2ab + b²", "a² + 2ab − b²", "a² − 2ab − b²"),
                    correctIndex = 1,
                    explanation = "Square wali dono terms hamesha PLUS rehti hain, sirf 2ab minus hota hai!",
                    hint = "(−b) × (−b) = +b² hota hai."
                ),
                QuizQuestion(
                    id = "hq_id_2",
                    subjectId = SubjectId.MATH,
                    question = "Agar x + y + z = 0 ho, toh x³ + y³ + z³ = ?",
                    options = listOf("0", "xyz", "3xyz", "3(x+y+z)"),
                    correctIndex = 2,
                    explanation = "Yeh Class 9th ki sabse famous identity hai: sum 0 toh cubes ka sum seedha 3xyz!",
                    hint = "3 ke saath teeno multiply ho jate hain."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_splitting",
            chapterRef = "Ch 2 • Polynomials",
            title = "Middle Term Split (Factorisation Hack)",
            tagline = "Sum aur Product ka mast puzzle game!",
            category = HalwaCategory.ALGEBRA,
            difficultyEasyLabel = "MAST TRICK",
            desiAnalogy = "Socho do dost hain — dono ko JODNE (sum) par beech wala number aana chahiye, aur dono ko GUNA (multiply) karne par pehla × aakhiri number aana chahiye! Bas yeh detective puzzle solve karo aur quadratic factorise chutki mein!",
            solvedProblemTitle = "Factorise: x² + 9x + 20",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Target set karo (Sum & Product)",
                    explanation = "Beech mein 9 hai → Sum = 9. Kinare 1 × 20 = 20 → Product = 20.",
                    mathLine = "Sum = 9  |  Product = 20"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "Do magic numbers dhoondho",
                    explanation = "20 ke factors socho: (1,20) sum 21 no, (2,10) sum 12 no, (4,5) sum 9 YES!!",
                    mathLine = "4 + 5 = 9  aur  4 × 5 = 20  ★"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Beech wale 9x ko tod kar likho",
                    explanation = "9x ki jagah 4x + 5x likh do. Phir do-do ke jode (pairs) banao.",
                    mathLine = "(x² + 4x) + (5x + 20)"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "Common bahar nikalo → Done!",
                    explanation = "Pehle pair se x common, dusre se 5 common. Dono bracket EXACT same aane chahiye!",
                    mathLine = "x(x+4) + 5(x+4) = (x+4)(x+5)  ✓"
                )
            ),
            commonMistake = "Agar dono brackets same na aayein, samajh jao sign (+ / −) ya numbers mein chhoti galti hui hai!",
            shortcutTrick = "Agar x² ke aage koi number nahi (sirf 1 hai), toh magic numbers milte hi seedha (x + n1)(x + n2) likh sakte ho!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_sp_1",
                    subjectId = SubjectId.MATH,
                    question = "x² + 7x + 12 ke liye kaun se 2 magic numbers sahi hain?",
                    options = listOf("2 aur 6", "3 aur 4", "1 aur 12", "5 aur 2"),
                    correctIndex = 1,
                    explanation = "3 + 4 = 7 (sum) aur 3 × 4 = 12 (product) — ekdum perfect match!",
                    hint = "Sum 7 chahiye aur multiply 12."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_zfc",
            chapterRef = "Ch 6 • Lines & Angles",
            title = "Z, F Aur C Shape Angle Trick",
            tagline = "Drawing mein alphabets dhoondho, angle pakdo!",
            category = HalwaCategory.GEOMETRY,
            difficultyEasyLabel = "BILKUL HALWA",
            desiAnalogy = "Rail ki do patariyan (parallel lines) ko ek seedha pool (transversal) kaate, toh geometry darati nahi — balki English ke 3 letters Z, F aur C chhupa kar rakhti hai! Jo letter dikhe, uska rule laga do!",
            solvedProblemTitle = "Agar parallel lines mein ek angle 65° hai, toh baki angles kaise nikalein?",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Z-Shape dhoondho (Alternate Interior)",
                    explanation = "Parallel lines ke beech jo Z banta hai, uske dono kone wale angles humesha EQUAL hote hain.",
                    mathLine = "Z-Angle: ∠1 = ∠2 = 65°"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "F-Shape dhoondho (Corresponding)",
                    explanation = "Seedha ya ulta F dikhe? Dono 'matching shelf' wale angles hamesha EQUAL hote hain.",
                    mathLine = "F-Angle: Upper = Lower = 65°"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "C-Shape dhoondho (Co-interior)",
                    explanation = "Ek hi side ke andar wale dono angles milkar C banate hain — unka jor hamesha 180° hota hai!",
                    mathLine = "C-Angle: 65° + x = 180° → x = 115°"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "X-Shape (Vertically Opposite)",
                    explanation = "Jahan bhi X bane, aamne-saamne wale angles bilkul judwa (equal) hote hain!",
                    mathLine = "Opposite of 115° = 115°  ✓"
                )
            ),
            commonMistake = "Z aur F rule sirf tabhi lagta hai jab lines PARALLEL (∥) hon! Question mein parallel symbol zaroor check karo.",
            shortcutTrick = "Parallel + transversal ke saare 8 angles sirf 2 hi values ke hote hain: ek chhota (x) aur ek bada (180 − x)!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_zfc_1",
                    subjectId = SubjectId.MATH,
                    question = "Parallel lines ke beech C-shape (co-interior) angles ka sum kitna hota hai?",
                    options = listOf("90°", "120°", "180°", "360°"),
                    correctIndex = 2,
                    explanation = "Co-interior angles supplementary hote hain, isliye unka sum hamesha 180° hota hai.",
                    hint = "Seedhi line ke barabar wala angle!"
                )
            )
        ),
        HalwaLesson(
            id = "halwa_triangles",
            chapterRef = "Ch 7 • Triangles",
            title = "Copy-Paste Triangles (Congruence)",
            tagline = "Proof likhne ka 3-item easy formula!",
            category = HalwaCategory.GEOMETRY,
            difficultyEasyLabel = "SUPER EASY",
            desiAnalogy = "Do ek jaise Parle-G biscuits ko ek ke upar ek rakho — exact chipak jate hain na? Bas wahi 'Congruence' hai! Exam proof mein bas 3 barabar cheezein dhoondh kar list banao aur theorem chipka do!",
            solvedProblemTitle = "Two Triangles ko congruent prove karne ka 3-line template",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Shuruat: Dono triangles ka naam likho",
                    explanation = "Hamesha line 1 mein likho: 'In △ABC and △DEF:' — aadha number toh style se mil jata hai!",
                    mathLine = "In △ABC and △DEF:"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "3 Matching Pairs Dhoondho (Reason ke saath)",
                    explanation = "Har barabar cheez ke aage bracket mein reason zaroor likho: (Given), (Common side), ya (Vertically Opposite).",
                    mathLine = "1. AB=DE (Given)  2. ∠B=∠E (90°)  3. BC=EF (Common)"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Sahi Rule Pehchano",
                    explanation = "Do sides aur beech wala angle = SAS. Right angle + hypotenuse + side = RHS. Teeno side = SSS.",
                    mathLine = "∴ △ABC ≅ △DEF  (By SAS)"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "Magic Ending: CPCT!",
                    explanation = "Ab jo bhi prove karna tha (jaise AC = DF), woh seedha likh do aur reason do 'By CPCT'.",
                    mathLine = "∴ AC = DF  (By CPCT)  ✓"
                )
            ),
            commonMistake = "AAA (teeno angle equal) se congruence kabhi prove nahi hota — chhota aur bada equilateral triangle same angles ke hote hain par size alag!",
            shortcutTrick = "Drawing mein 'Common Side' (jo dono triangles ki diwaar ho) ko sabse pehle pakdo — 1 point free mil jata hai!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_tri_1",
                    subjectId = SubjectId.MATH,
                    question = "Inme se kaun sa Congruence Rule NAHI hai?",
                    options = listOf("SAS", "RHS", "AAA", "SSS"),
                    correctIndex = 2,
                    explanation = "AAA se triangles sirf Similar hote hain, Congruent (exact equal size) nahi!",
                    hint = "Teen angles milne se size barabar hona zaroori nahi."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_circles",
            chapterRef = "Ch 9 • Circles",
            title = "Center Wala Double, Boundary Wala Half!",
            tagline = "Circle ke saare theorems ek diagram mein dimaag mein!",
            category = HalwaCategory.GEOMETRY,
            difficultyEasyLabel = "BILKUL HALWA",
            desiAnalogy = "Ghar ka bada bhai (Center) hamesha double power rakhta hai, aur colony ki boundary (Circle circumference) pe khada chhota bhai uska theek aadha hota hai! Same arc pe dekho — double-half game khatam!",
            solvedProblemTitle = "Agar ∠AOB (center) = 130° hai, toh ∠ACB (circle boundary) kya hoga?",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Check karo dono same arc AB pe hain?",
                    explanation = "∠AOB ke pair A & B par hain, aur ∠ACB ke pair bhi A & B par hain — yes, ek hi arc!",
                    mathLine = "Common arc = AB"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "Bada Bhai = 2 × Chhota Bhai rule",
                    explanation = "Center angle = 2 × Boundary angle.",
                    mathLine = "∠AOB = 2 × ∠ACB"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Value daalo aur 2 se divide karo",
                    explanation = "130° ko seedha 2 se kaat do — dimaag mein hi answer!",
                    mathLine = "∠ACB = 130° / 2 = 65°  ✓"
                )
            ),
            commonMistake = "Agar semicircle (diameter) diya ho, toh boundary wala angle hamesha 90° hota hai kyunki center pe straight line 180° banati hai!",
            shortcutTrick = "Cyclic Quadrilateral dikhe (4 corners circle ko touch karein) → aamne-saamne wale corners ko jod ke seedha 180° ke barabar rakh do!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_cir_1",
                    subjectId = SubjectId.MATH,
                    question = "Semicircle ke andar bana angle kitne degree ka hota hai?",
                    options = listOf("45°", "60°", "90°", "180°"),
                    correctIndex = 2,
                    explanation = "Center pe diameter 180° banata hai, toh boundary pe uska aadha = 90°!",
                    hint = "180° ka theek aadha."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_heron",
            chapterRef = "Ch 10 • Heron's Formula",
            title = "Heron's Formula (Free Ke Full Marks)",
            tagline = "3 sides pata hon toh bina height ke area nikalo!",
            category = HalwaCategory.MENSURATION,
            difficultyEasyLabel = "FULL HALWA",
            desiAnalogy = "Jaise sabzi kaatne se pehle saari sabzi jama karke aadha hissa nikalte hain — waise hi teeno sides (a, b, c) ko jod ke aadha kar do → wahi 's' hai! Phir root ke andar s aur (s−side) ke jode bana ke bahar nikalo!",
            solvedProblemTitle = "Sides 5 cm, 12 cm, 13 cm wale triangle ka area nikalo",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Semi-perimeter 's' nikalo",
                    explanation = "Teeno sides ko jod kar 2 se divide karo.",
                    mathLine = "s = (5 + 12 + 13) / 2 = 30 / 2 = 15 cm"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "Teeno gaps (s−a), (s−b), (s−c) nikalo",
                    explanation = "15 mein se ek-ek side minus karo.",
                    mathLine = "15−5 = 10  |  15−12 = 3  |  15−13 = 2"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Root ke andar sabko chhote tukdon mein tod do",
                    explanation = "Multiply mat karo (time waste!). Seedha factors bana ke jode (pairs) banao.",
                    mathLine = "√(15 × 10 × 3 × 2) = √(5×3 × 5×2 × 3 × 2)"
                ),
                HalwaStep(
                    stepNumber = 4,
                    title = "Har jode se 1 number bahar → Boom!",
                    explanation = "Ek 5 bahar, ek 3 bahar, ek 2 bahar → 5 × 3 × 2 = 30!",
                    mathLine = "Area = 30 cm²  ✓"
                )
            ),
            commonMistake = "Log square root lagana ya final answer mein cm² (square unit) likhna bhool jate hain — 0.5 mark bacha lo!",
            shortcutTrick = "Bada multiply bilkul mat karo — Prime Factor pair banaoge toh kabhi galti nahi hogi!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_her_1",
                    subjectId = SubjectId.MATH,
                    question = "Triangle sides 6 cm, 8 cm, 10 cm ka semi-perimeter 's' kya hai?",
                    options = listOf("24 cm", "12 cm", "10 cm", "16 cm"),
                    correctIndex = 1,
                    explanation = "s = (6 + 8 + 10) / 2 = 24 / 2 = 12 cm!",
                    hint = "Teeno ko jodo aur 2 se bhaag do."
                )
            )
        ),
        HalwaLesson(
            id = "halwa_mensuration",
            chapterRef = "Ch 11 • Surface Areas & Volumes",
            title = "Cone & Sphere Ko Dimaag Mein Basao",
            tagline = "Birthday cap aur Football se saare formula yaad!",
            category = HalwaCategory.MENSURATION,
            difficultyEasyLabel = "SUPER EASY",
            desiAnalogy = "Cone matlab birthday party wali topi (jiska kinara slant height 'l' hai) aur Hemisphere matlab aadha kaata hua tarbooz! Jab paint bahar karna ho = Surface Area, jab andar paani/juice bharna ho = Volume!",
            solvedProblemTitle = "Cone radius = 7 cm, height = 24 cm ka CSA aur Volume",
            steps = listOf(
                HalwaStep(
                    stepNumber = 1,
                    title = "Pehle Slant Height 'l' nikalo",
                    explanation = "Pythagoras laga do: l² = r² + h². (7, 24, 25 famous triplet hai!)",
                    mathLine = "l = √(7² + 24²) = √(49 + 576) = √625 = 25 cm"
                ),
                HalwaStep(
                    stepNumber = 2,
                    title = "CSA = π r l (Topi ka kagaz)",
                    explanation = "r = 7 hai na? π = 22/7 rakhte hi 7 se 7 mast cut jayega!",
                    mathLine = "CSA = (22/7) × 7 × 25 = 22 × 25 = 550 cm²"
                ),
                HalwaStep(
                    stepNumber = 3,
                    title = "Volume = (1/3) π r² h (Andar ki jagah)",
                    explanation = "Cylinder ka ek-tihai (1/3) hota hai Cone! 7 se 7, aur 3 se 24 kaato.",
                    mathLine = "Vol = (1/3)×(22/7)×7×7×24 = 22×7×8 = 1232 cm³  ✓"
                )
            ),
            commonMistake = "Exam mein DIAMETER diya hota hai (jaise d=14 cm) aur log galti se r=14 rakh dete hain! Pehle hamesha r = d/2 nikalo.",
            shortcutTrick = "Paint/Cloth/Canvas puchhe → CSA/TSA. Capacity/Water/Litres/Air puchhe → VOLUME!",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "hq_men_1",
                    subjectId = SubjectId.MATH,
                    question = "Hemisphere ka Total Surface Area (TSA) kitna hota hai?",
                    options = listOf("2πr²", "3πr²", "4πr²", "(2/3)πr³"),
                    correctIndex = 1,
                    explanation = "Neeche ka gol hissa (2πr²) + upar ka flat circle (πr²) = total 3πr²!",
                    hint = "Curved (2πr²) mein upar wala circle (πr²) jod do."
                )
            )
        )
    )
}
