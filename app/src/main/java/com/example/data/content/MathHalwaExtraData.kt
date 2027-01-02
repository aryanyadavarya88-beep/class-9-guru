package com.example.data.content

import com.example.data.HalwaCategory
import com.example.data.HalwaLesson
import com.example.data.HalwaStep
import com.example.data.QuizQuestion
import com.example.data.SolvedExample
import com.example.data.SubjectId

object MathHalwaExtraData {

    val extraLessons: List<HalwaLesson> = listOf(
        HalwaLesson(
            id = "halwa_coord",
            chapterRef = "Ch 3 • Coordinate Geometry",
            title = "Ghar Ka Pata — (x, y) Aur Quadrants",
            tagline = "Graph paper pe 2 second mein koi bhi point dhoondho!",
            category = HalwaCategory.STATS,
            difficultyEasyLabel = "FULL HALWA",
            desiAnalogy = "Socho shahar mein kisi ke ghar jana hai: pehle seedha ROAD (X-axis) pe aage/peeche chalo, phir building ke FLOOR (Y-axis) pe upar/neeche jao! Isi (x, y) address ko Coordinate kehte hain — isse aasan chapter pure Class 9th mein nahi hai!",
            hindiAnalogy = "मान लो किसी के घर का पता ढूँढना है: पहले मुख्य सड़क (X-अक्ष) पर दाएँ/बाएँ चलें, फिर मंज़िल (Y-अक्ष) पर ऊपर/नीचे जाएँ! यही (x, y) निर्देशांक है — सबसे आसान और स्कोरिंग अध्याय!",
            englishAnalogy = "Think of coordinates (x, y) as a city street address: first move horizontally along the X-axis (abscissa), then move vertically along the Y-axis (ordinate) to reach the exact point.",
            solvedProblemTitle = "Point (−4, 3) aur (2, −5) kis Quadrant mein hain?",
            steps = listOf(
                HalwaStep(1, "Pehla number = X (Left / Right)", "−4 negative hai → Origin (0,0) se LEFT side 4 steps jao.", "x = −4  (Left)", "−4 ऋणात्मक है, इसलिए मूलबिंदु से बाईं ओर 4 कदम।", "Since x = −4 is negative, move 4 units left."),
                HalwaStep(2, "Dusra number = Y (Up / Down)", "+3 positive hai → wahin se UPAR 3 steps jao.", "y = +3  (Up)", "+3 धनात्मक है, इसलिए वहाँ से ऊपर 3 कदम।", "Since y = +3 is positive, move 3 units up."),
                HalwaStep(3, "4 Quadrants ka Sign Map", "Q1: (+, +) | Q2: (−, +) | Q3: (−, −) | Q4: (+, −)", "(−4, 3) → Q2  |  (2, −5) → Q4  ✓", "Q1(+,+), Q2(−,+), Q3(−,−), Q4(+,−)।", "Match signs: (−,+) is Quadrant II, (+,−) is Quadrant IV.")
            ),
            commonMistake = "X-axis pe koi point hamesha (x, 0) hota hai (Y zero!), aur Y-axis pe (0, y) hota hai (X zero!). Log dono ulta kar dete hain!",
            hindiMistake = "X-अक्ष के बिंदु का रूप (x, 0) और Y-अक्ष का रूप (0, y) होता है — इन्हें आपस में उलटा न लिखें!",
            englishMistake = "Do not confuse axis points: points on the X-axis have y = 0 → (x, 0); points on the Y-axis have x = 0 → (0, y).",
            shortcutTrick = "Anti-clockwise ghoomo: Top-Right Q1 (+,+), Top-Left Q2 (−,+), Bottom-Left Q3 (−,−), Bottom-Right Q4 (+,−)!",
            hindiShortcut = "घड़ी की उलटी दिशा में: Q1(+,+) → Q2(−,+) → Q3(−,−) → Q4(+,−)।",
            englishShortcut = "Go counter-clockwise from top-right: I (+,+), II (−,+), III (−,−), IV (+,−).",
            workedExamples = listOf(
                SolvedExample("1. (3, 4) → Quadrant?", "x=+, y=+ → I Quadrant", "दोनों धनात्मक → प्रथम चतुर्थांश"),
                SolvedExample("2. (−5, 2) → Quadrant?", "x=−, y=+ → II Quadrant", "द्वितीय चतुर्थांश"),
                SolvedExample("3. (−3, −7) → Quadrant?", "x=−, y=− → III Quadrant", "तृतीय चतुर्थांश"),
                SolvedExample("4. (6, −1) → Quadrant?", "x=+, y=− → IV Quadrant", "चतुर्थ चतुर्थांश"),
                SolvedExample("5. (0, 5) kahan hai?", "x=0 → Y-axis par hai!", "Y-अक्ष पर स्थित"),
                SolvedExample("6. (−8, 0) kahan hai?", "y=0 → X-axis par hai!", "X-अक्ष पर स्थित"),
                SolvedExample("7. Abscissa of (−2, 9)?", "Abscissa = x-coordinate = −2", "भुज (Abscissa) = −2"),
                SolvedExample("8. Ordinate of (4, −6)?", "Ordinate = y-coordinate = −6", "कोटि (Ordinate) = −6"),
                SolvedExample("9. Distance of (3, 5) from X-axis?", "X-axis se doori = |y| = 5 units", "X-अक्ष से दूरी = 5 इकाई"),
                SolvedExample("10. Distance of (−7, 2) from Y-axis?", "Y-axis se doori = |x| = 7 units (distance hamesha +)", "Y-अक्ष से दूरी = 7 इकाई")
            ),
            miniQuiz = listOf(
                QuizQuestion("hq_co_1", SubjectId.MATH, "Point (−6, 0) kahan lie karta hai?", listOf("I Quadrant", "X-axis", "Y-axis", "Origin"), 1, "Jab y = 0 ho toh point seedha X-axis par hota hai!", "y zero hai!"),
                QuizQuestion("hq_co_2", SubjectId.MATH, "(4, −3) ka ordinate (y-coordinate) kya hai?", listOf("4", "−3", "3", "−4"), 1, "Dusra number hamesha ordinate (y) hota hai → −3.", "Pehla abscissa, dusra ordinate.")
            ),
            videoSearchQuery = "Class 9 Maths Coordinate Geometry full explanation Hindi"
        ),
        HalwaLesson(
            id = "halwa_euclid",
            chapterRef = "Ch 5 • Euclid's Geometry",
            title = "Euclid Ki Seedhi Baatein (Axioms)",
            tagline = "Jo baat dikhte hi sach lage — bina proof full marks!",
            category = HalwaCategory.GEOMETRY,
            difficultyEasyLabel = "SUPER EASY",
            desiAnalogy = "Socho tum aur tumhare dost ke paas barabar 50-50 rupaye hain. Agar dono ko 10-10 rupaye aur mil jayein, toh phir bhi barabar 60-60 honge na? Bas yahi Euclid ke Axioms hain — dimaag ki common sense wali baatein!",
            hindiAnalogy = "यदि दो दोस्तों के पास बराबर ₹50 हैं और दोनों को ₹10 और दे दिए जाएँ, तो दोनों के पास बराबर ₹60 होंगे। यही यूक्लिड के अभिगृहीत (Axioms) हैं — बिना सिद्ध किए माने गए सरल सत्य!",
            englishAnalogy = "Euclid's axioms are self-evident universal truths (like adding equals to equals gives equals). Postulates are specifically assumptions used in geometry.",
            solvedProblemTitle = "Prove karo: Agar AB = CD aur CD = EF ho, toh AB = EF kaise?",
            steps = listOf(
                HalwaStep(1, "Axiom 1 yaad karo", "Things equal to the same thing are equal to one another.", "AB = CD  aur  CD = EF", "एक ही वस्तु के बराबर वस्तुएं आपस में बराबर होती हैं।", "Two quantities equal to the same third quantity are equal."),
                HalwaStep(2, "Compare karo", "Dono CD ke barabar hain! Isliye aapas mein bhi barabar honge.", "∴ AB = EF  ✓", "इसलिए AB = EF सिद्ध हुआ।", "Hence AB = EF directly by Axiom 1.")
            ),
            commonMistake = "Axiom sabhi maths mein lagta hai (algebra + geometry), lekin Postulate SIRF geometry mein lagta hai!",
            hindiMistake = "अभिगृहीत (Axiom) पूरे गणित में लगते हैं, जबकि अभिधारणा (Postulate) केवल ज्यामिति में।",
            englishMistake = "Axioms apply across all mathematics; postulates apply specifically to geometry.",
            shortcutTrick = "Whole > Part (poora pizza hamesha ek slice se bada hota hai) — Axiom 5 sabse zyada MCQ mein aata hai!",
            hindiShortcut = "पूर्ण अपने भाग से बड़ा होता है (Axiom 5) — परीक्षा में सबसे ज़्यादा पूछा जाता है।",
            englishShortcut = "Remember Axiom 5: 'The whole is greater than the part'—top MCQ favourite.",
            workedExamples = listOf(
                SolvedExample("1. Point ki dimensions?", "0 dimensions (no length, breadth, thickness)", "0 विमा (dimensions)"),
                SolvedExample("2. Line ki dimensions?", "1 dimension (sirf length)", "1 विमा (केवल लंबाई)"),
                SolvedExample("3. Surface ki dimensions?", "2 dimensions (length + breadth)", "2 विमा"),
                SolvedExample("4. Solid ki dimensions?", "3 dimensions (length + breadth + height)", "3 विमा"),
                SolvedExample("5. 2 distinct points se kitni lines?", "Exact 1 unique straight line!", "केवल 1 अद्वितीय रेखा"),
                SolvedExample("6. Postulate 4 kya hai?", "Saare right angles (90°) ek dusre ke equal hote hain.", "सभी समकोण आपस में बराबर होते हैं।"),
                SolvedExample("7. If a + b = 10 & a = c, then?", "c + b = 10 (equals added to equals!)", "बराबर में बराबर जोड़ने पर बराबर मिलता है।"),
                SolvedExample("8. Half of equal things?", "Hamesha equal! (Axiom 7)", "बराबर के आधे भी बराबर होते हैं।"),
                SolvedExample("9. Book 'Elements' mein kitne chapters?", "13 books (chapters) Euclid ne likhe.", "13 अध्याय"),
                SolvedExample("10. Parallel Postulate ka number?", "5th Postulate (interior angles sum < 180° → lines intersect).", "पाँचवीं अभिधारणा")
            ),
            miniQuiz = listOf(
                QuizQuestion("hq_eu_1", SubjectId.MATH, "Two distinct points se kitni straight lines draw ho sakti hain?", listOf("0", "1", "2", "Infinite"), 1, "Postulate 1: Do alag points se sirf EK unique straight line guzarti hai.", "Unique line!")
            ),
            videoSearchQuery = "Class 9 Maths Euclids Geometry one shot Hindi"
        ),
        HalwaLesson(
            id = "halwa_quad",
            chapterRef = "Ch 8 • Quadrilaterals",
            title = "Parallelogram & Mid-Point Magic",
            tagline = "Ek hi family tree se saare 4-side shapes yaad!",
            category = HalwaCategory.GEOMETRY,
            difficultyEasyLabel = "HIGH SCORING",
            desiAnalogy = "Parallelogram ek papa ji hain aur Rectangle (90° corners), Rhombus (4 equal sides) aur Square (dono superpower!) unke 3 bachche hain! Isliye jo rule Parallelogram mein lagta hai, woh in teeno mein FREE milta hai!",
            hindiAnalogy = "समांतर चतुर्भुज (Parallelogram) को परिवार का मुखिया समझो — आयत (90° कोण), समचतुर्भुज (सभी भुजाएँ बराबर) और वर्ग (दोनों गुण) उसके बच्चे हैं, इसलिए मुख्य नियम तीनों पर लागू होते हैं!",
            englishAnalogy = "Every rectangle, rhombus, and square is a special parallelogram—so all parallelogram properties automatically apply to them.",
            solvedProblemTitle = "Parallelogram ABCD mein ∠A = 70° hai, baaki 3 angles nikalo!",
            steps = listOf(
                HalwaStep(1, "Opposite angles EQUAL", "∠A aur ∠C aamne-saamne hain → dono 70°!", "∠C = ∠A = 70°", "विपरीत कोण बराबर होते हैं।", "Opposite angles in a parallelogram are equal."),
                HalwaStep(2, "Adjacent angles sum = 180°", "Baju wale angles (∠A + ∠B) = 180°.", "∠B = 180° − 70° = 110°", "संलग्न कोणों का योग 180° होता है।", "Consecutive angles are supplementary."),
                HalwaStep(3, "Fourth angle", "∠D aur ∠B opposite hain → dono 110°!", "∠D = ∠B = 110°  ✓", "चारों कोण: 70°, 110°, 70°, 110°।", "All four angles: 70°, 110°, 70°, 110°.")
            ),
            commonMistake = "Rhombus mein diagonals 90° pe bisect karte hain par EQUAL nahi hote; Rectangle mein diagonals EQUAL hote hain par 90° zaroori nahi!",
            hindiMistake = "समचतुर्भुज (Rhombus) के विकर्ण 90° पर समद्विभाजित होते हैं, आयत (Rectangle) के विकर्ण बराबर होते हैं।",
            englishMistake = "Remember: Rhombus diagonals are perpendicular (90°); Rectangle diagonals are equal; Square diagonals are BOTH.",
            shortcutTrick = "Mid-Point Theorem: Triangle ki 2 sides ke midpoints ko jodne wali line 3rd side ke PARALLEL aur HALF hoti hai!",
            hindiShortcut = "मध्य-बिंदु प्रमेय: दो भुजाओं के मध्य-बिंदुओं को मिलाने वाली रेखा तीसरी भुजा के समांतर और आधी होती है।",
            englishShortcut = "Mid-Point Theorem: segment joining two midpoints of a triangle is parallel to and half of the third side.",
            workedExamples = listOf(
                SolvedExample("1. Quad ke 4 angles ka sum?", "360° hamesha!", "360°"),
                SolvedExample("2. Angles ratio 3:5:9:13?", "30x = 360° → x = 12° → 36°, 60°, 108°, 156°", "अनुपात को 360° के बराबर रखें"),
                SolvedExample("3. Midpoints of 10 cm base triangle?", "Line = ½ × 10 = 5 cm!", "आधार का आधा = 5 cm"),
                SolvedExample("4. Square diagonals angle?", "Always 90° and equal!", "हमेशा 90° और बराबर"),
                SolvedExample("5. Opposite sides equal + 1 angle 90°?", "It is a Rectangle!", "वह आयत (Rectangle) होगा"),
                SolvedExample("6. All 4 sides equal, angles ≠ 90°?", "It is a Rhombus!", "वह समचतुर्भुज (Rhombus) होगा"),
                SolvedExample("7. Parallelogram angle ∠P = 115° → ∠Q?", "180° − 115° = 65°", "65°"),
                SolvedExample("8. Diagonal of parallelogram divides it into?", "2 Congruent Triangles!", "दो सर्वांगसम त्रिभुज"),
                SolvedExample("9. Midpoints of Rectangle join karne par?", "Rhombus banta hai!", "समचतुर्भुज बनता है"),
                SolvedExample("10. Midpoints of Rhombus join karne par?", "Rectangle banta hai!", "आयत बनता है")
            ),
            miniQuiz = listOf(
                QuizQuestion("hq_qu_1", SubjectId.MATH, "Triangle ki base 14 cm hai. Baki 2 sides ke midpoints ko jodne wali line ki length?", listOf("14 cm", "7 cm", "28 cm", "10 cm"), 1, "Mid-Point Theorem: base ka theek aadha = 14 / 2 = 7 cm!", "Half of 14!")
            ),
            videoSearchQuery = "Class 9 Maths Quadrilaterals Mid Point Theorem one shot Hindi"
        ),
        HalwaLesson(
            id = "halwa_stats",
            chapterRef = "Ch 12 • Statistics",
            title = "Free Ke Full Marks — Mean, Median & Mode",
            tagline = "Class mark, Bar graph aur Histogram 100% halwa!",
            category = HalwaCategory.STATS,
            difficultyEasyLabel = "FULL HALWA",
            desiAnalogy = "Cricket match ka Run Rate ya Average = Mean! Beech mein khada player (sort karne ke baad) = Median! Sabse zyada baar aane wala number = Mode! Dekha, pura chapter cricket commentary nikla!",
            hindiAnalogy = "क्रिकेट में औसत रन (Average) = माध्य (Mean)! संख्याओं को क्रम में रखने पर बीच की संख्या = माध्यक (Median)! जो सबसे ज़्यादा बार आए = बहुलक (Mode)!",
            englishAnalogy = "Mean is the average, Median is the exact middle value after sorting, and Mode is the most frequently occurring observation.",
            solvedProblemTitle = "Data: 4, 8, 2, 8, 6, 10, 8 ka Mean, Median, Mode nikalo!",
            steps = listOf(
                HalwaStep(1, "Mean = Sabka Sum ÷ Total Count", "4+8+2+8+6+10+8 = 46; Total 7 numbers hain.", "Mean = 46 / 7 ≈ 6.57", "योग को कुल संख्या से भाग दें।", "Sum all values and divide by count."),
                HalwaStep(2, "Median = Pehle SORT karo!", "Chhote se bada likho: 2, 4, 6, [8], 8, 8, 10.", "Middle (4th) = 8", "आरोही क्रम में लगाने पर बीच वाला मान।", "Sort ascending and pick the middle value."),
                HalwaStep(3, "Mode = Sabse zyada baar kaun?", "8 teen baar aaya hai!", "Mode = 8  ✓", "जो सबसे अधिक बार आया = 8।", "8 appears 3 times, highest frequency.")
            ),
            commonMistake = "Median nikalte waqt bachche data ko SORT (chhote se bada) karna bhool jate hain — bina sort kiye median hamesha galat aata hai!",
            hindiMistake = "माध्यक (Median) निकालने से पहले आंकड़ों को बढ़ते क्रम में लगाना न भूलें!",
            englishMistake = "Always sort data in ascending order before finding the median.",
            shortcutTrick = "Class Mark = (Lower Limit + Upper Limit) ÷ 2! Jaise class 10–20 ka Class Mark = (10+20)/2 = 15.",
            hindiShortcut = "वर्ग चिह्न (Class Mark) = (निम्न सीमा + उच्च सीमा) ÷ 2।",
            englishShortcut = "Class Mark = (Lower Limit + Upper Limit) / 2.",
            workedExamples = listOf(
                SolvedExample("1. Mean of 10, 20, 30, 40, 50?", "150 / 5 = 30", "30"),
                SolvedExample("2. Class mark of 25–35?", "(25 + 35) / 2 = 30", "30"),
                SolvedExample("3. Range of 12, 4, 29, 7, 18?", "Max − Min = 29 − 4 = 25", "परिसर = अधिकतम − न्यूनतम = 25"),
                SolvedExample("4. Mode of 3, 5, 3, 7, 3, 5?", "3 (teen baar aaya!)", "बहुलक = 3"),
                SolvedExample("5. Median of 1, 2, 3, 4 (even count)?", "Beech ke dono ka avg: (2+3)/2 = 2.5", "(2+3)/2 = 2.5"),
                SolvedExample("6. Histogram mein bars ke beech gap?", "ZERO gap (sate hue bars hote hain!)", "कोई खाली जगह नहीं होती"),
                SolvedExample("7. Bar graph mein bars ke beech gap?", "Haan, equal gap hota hai!", "समान अंतर होता है"),
                SolvedExample("8. Class size of 10–15, 15–20?", "15 − 10 = 5", "वर्ग माप = 5"),
                SolvedExample("9. Tally marks mein 5 kaise?", "4 seedhi lines + 1 tirchhi line (|||| cut)", "4 खड़ी रेखाएँ व 1 तिरछी"),
                SolvedExample("10. Unequal class width histogram formula?", "Adjusted Frequency = (Freq ÷ Width) × Min Width", "आयत की ऊँचाई का सूत्र")
            ),
            miniQuiz = listOf(
                QuizQuestion("hq_st_1", SubjectId.MATH, "Class interval 40–60 ka Class Mark kya hoga?", listOf("20", "40", "50", "100"), 2, "(40 + 60) / 2 = 100 / 2 = 50!", "Dono ko jod ke 2 se bhaag!")
            ),
            videoSearchQuery = "Class 9 Maths Statistics Mean Median Mode Histogram Hindi"
        )
    )

    // Rich 3-language + 10-example enrichment for existing 8 Math Halwa lessons
    data class LessonEnrichment(
        val hindiAnalogy: String,
        val englishAnalogy: String,
        val hindiMistake: String,
        val englishMistake: String,
        val hindiShortcut: String,
        val englishShortcut: String,
        val examples: List<SolvedExample>,
        val videoQuery: String
    )

    val enrichments: Map<String, LessonEnrichment> = mapOf(
        "halwa_rationalise" to LessonEnrichment(
            hindiAnalogy = "मान लो हर (denominator) में √ एक ज़िद्दी मेहमान है जिसे नीचे रहना पसंद नहीं! बस उसका उलटा चिह्न वाला जोड़ीदार (conjugate) ऊपर और नीचे गुणा कर दो — रूट गायब हो जाता है!",
            englishAnalogy = "Rationalising removes the square root from the denominator by multiplying numerator and denominator by the conjugate (flipping the middle sign), using (a+b)(a−b) = a² − b².",
            hindiMistake = "केवल नीचे गुणा करके ऊपर गुणा करना न भूलें — हमेशा ऊपर और नीचे दोनों तरफ गुणा करें!",
            englishMistake = "Always multiply BOTH numerator and denominator by the conjugate so the fraction's value remains unchanged.",
            hindiShortcut = "अगर नीचे √a − √b हो तो नीचे हमेशा (a − b) ही बचता है!",
            englishShortcut = "For 1/(√a − √b), the rationalised denominator always simplifies to (a − b).",
            examples = listOf(
                SolvedExample("1. 1 / √2", "Multiply √2/√2 → √2 / 2", "√2 / 2"),
                SolvedExample("2. 1 / √5", "Multiply √5/√5 → √5 / 5", "√5 / 5"),
                SolvedExample("3. 3 / √3", "3√3 / 3 = √3", "√3"),
                SolvedExample("4. 1 / (√3 − √2)", "(√3+√2)/(3−2) = √3 + √2", "√3 + √2"),
                SolvedExample("5. 1 / (√7 − 2)", "(√7+2)/(7−4) = (√7+2)/3", "(√7 + 2)/3"),
                SolvedExample("6. 1 / (2 + √3)", "(2−√3)/(4−3) = 2 − √3", "2 − √3"),
                SolvedExample("7. 5 / (√3 − √5)", "5(√3+√5)/(3−5) = −5(√3+√5)/2", "नीचे 3−5 = −2"),
                SolvedExample("8. 1 / (√11 + √10)", "(√11−√10)/1 = √11 − √10", "√11 − √10"),
                SolvedExample("9. 2 / (√5 + √3)", "2(√5−√3)/(5−3) = √5 − √3", "2 से 2 कट गया!"),
                SolvedExample("10. (√5 + √2)²", "5 + 2√10 + 2 = 7 + 2√10", "7 + 2√10")
            ),
            videoQuery = "Class 9 Maths Rationalisation of Denominator easy trick Hindi"
        ),
        "halwa_identities" to LessonEnrichment(
            hindiAnalogy = "एक बड़े वर्ग की भुजा (a + b) मान लो। उसे बाँटने पर 1 छोटा वर्ग a², 1 छोटा वर्ग b², और 2 आयत (ab + ab = 2ab) मिलते हैं। यही (a+b)² = a² + 2ab + b² का असली राज़ है!",
            englishAnalogy = "Geometrically, a square of side (a+b) splits into four regions: a², b², and two ab rectangles—proving visually why (a+b)² = a² + 2ab + b².",
            hindiMistake = "(a + b)² को कभी a² + b² न लिखें — बीच वाला 2ab हमेशा रहता है!",
            englishMistake = "Never forget the middle term ±2ab when expanding (a ± b)².",
            hindiShortcut = "जब x + y + z = 0 दिखे तो x³ + y³ + z³ को सीधे 3xyz लिख दो!",
            englishShortcut = "Whenever x + y + z = 0, immediately compute x³ + y³ + z³ as 3xyz.",
            examples = listOf(
                SolvedExample("1. 102²", "(100+2)² = 10000 + 400 + 4 = 10,404", "10,404"),
                SolvedExample("2. 99²", "(100−1)² = 10000 − 200 + 1 = 9,801", "9,801"),
                SolvedExample("3. 95 × 96", "(100−5)(100−4) = 10000 − 900 + 20 = 9,120", "9,120"),
                SolvedExample("4. 104 × 96", "(100+4)(100−4) = 10000 − 16 = 9,984", "9,984"),
                SolvedExample("5. 49a² − 36b²", "(7a + 6b)(7a − 6b)", "a²−b² सूत्र"),
                SolvedExample("6. (2x + 3y)²", "4x² + 12xy + 9y²", "4x² + 12xy + 9y²"),
                SolvedExample("7. (3a − 2b)²", "9a² − 12ab + 4b²", "9a² − 12ab + 4b²"),
                SolvedExample("8. (−12)³ + 7³ + 5³", "Sum=0 → 3(−12)(7)(5) = −1,260", "−1,260"),
                SolvedExample("9. 28³ + (−15)³ + (−13)³", "Sum=0 → 3(28)(−15)(−13) = 16,380", "16,380"),
                SolvedExample("10. (x + 2)³", "x³ + 6x² + 12x + 8", "(a+b)³ = a³+b³+3ab(a+b)")
            ),
            videoQuery = "Class 9 Maths Algebraic Identities Polynomials trick Hindi"
        ),
        "halwa_splitting" to LessonEnrichment(
            hindiAnalogy = "ऐसे 2 जादुई नंबर ढूँढो जिन्हें जोड़ने पर बीच वाली संख्या (b) मिले और गुणा करने पर पहला × आखिरी (ac) मिले!",
            englishAnalogy = "Find two numbers whose sum equals the middle coefficient b and whose product equals a × c, then factor by grouping.",
            hindiMistake = "अगर दोनों ब्रैकेट एक जैसे न बनें तो चिह्न (+/−) की जाँच करें।",
            englishMistake = "The two binomial brackets after grouping must always be identical.",
            hindiShortcut = "जब a = 1 हो, तो दो नंबर मिलते ही सीधा (x + n1)(x + n2) लिख दें!",
            englishShortcut = "For monic quadratics (a = 1), jump straight to (x + n1)(x + n2).",
            examples = listOf(
                SolvedExample("1. x² + 5x + 6", "Pairs 2 & 3 → (x+2)(x+3)", "(x+2)(x+3)"),
                SolvedExample("2. x² + 7x + 12", "Pairs 3 & 4 → (x+3)(x+4)", "(x+3)(x+4)"),
                SolvedExample("3. x² − 5x + 6", "Pairs −2 & −3 → (x−2)(x−3)", "(x−2)(x−3)"),
                SolvedExample("4. x² + x − 12", "Pairs +4 & −3 → (x+4)(x−3)", "(x+4)(x−3)"),
                SolvedExample("5. x² − x − 6", "Pairs −3 & +2 → (x−3)(x+2)", "(x−3)(x+2)"),
                SolvedExample("6. x² + 10x + 21", "Pairs 3 & 7 → (x+3)(x+7)", "(x+3)(x+7)"),
                SolvedExample("7. x² + 11x + 24", "Pairs 3 & 8 → (x+3)(x+8)", "(x+3)(x+8)"),
                SolvedExample("8. 2x² + 7x + 3", "P=6, S=7 → 6 & 1 → (2x+1)(x+3)", "(2x+1)(x+3)"),
                SolvedExample("9. 6x² + 5x − 6", "P=−36, S=5 → 9 & −4 → (3x−2)(2x+3)", "(3x−2)(2x+3)"),
                SolvedExample("10. 3x² − x − 4", "P=−12, S=−1 → −4 & 3 → (3x−4)(x+1)", "(3x−4)(x+1)")
            ),
            videoQuery = "Middle term splitting Class 9 Polynomials easy trick Hindi"
        ),
        "halwa_zfc" to LessonEnrichment(
            hindiAnalogy = "समांतर रेखाओं और तिर्यक रेखा के बीच अंग्रेजी के Z, F और C अक्षर छुपी रहती हैं: Z=एकांतर(बराबर), F=संगत(बराबर), C=सहांतर(योग 180°)!",
            englishAnalogy = "Spot Z (Alternate Interior = equal), F (Corresponding = equal), and C (Co-interior = sum 180°) when a transversal cuts parallel lines.",
            hindiMistake = "Z/F नियम तभी लागू होता है जब रेखाएँ वास्तव में समांतर (∥) हों।",
            englishMistake = "Only apply alternate/corresponding angle equality when lines are confirmed parallel.",
            hindiShortcut = "सभी 8 कोणों के सिर्फ 2 मान होते हैं: x और (180° − x)।",
            englishShortcut = "A transversal cutting parallel lines creates only two angle sizes: x and 180° − x.",
            examples = listOf(
                SolvedExample("1. Complement of 35°?", "90° − 35° = 55°", "55°"),
                SolvedExample("2. Supplement of 112°?", "180° − 112° = 68°", "68°"),
                SolvedExample("3. Linear pair: x & 2x?", "3x = 180° → x = 60° & 120°", "60° और 120°"),
                SolvedExample("4. Reflex angle of 100°?", "360° − 100° = 260°", "260°"),
                SolvedExample("5. Triangle 2 angles 40°, 70° → 3rd?", "180° − 110° = 70°", "70°"),
                SolvedExample("6. Exterior angle (interior opp 50°, 60°)?", "50° + 60° = 110°", "110°"),
                SolvedExample("7. Z-angle of 48°?", "Equal = 48°", "48°"),
                SolvedExample("8. C-angle of 125°?", "180° − 125° = 55°", "55°"),
                SolvedExample("9. Supplementary ratio 4:5?", "9x = 180° → 80° & 100°", "80° और 100°"),
                SolvedExample("10. Complementary ratio 1:2?", "3x = 90° → 30° & 60°", "30° और 60°")
            ),
            videoQuery = "Class 9 Lines and Angles Z F C trick one shot Hindi"
        ),
        "halwa_triangles" to LessonEnrichment(
            hindiAnalogy = "दो बिल्कुल एक जैसे बिस्किट को एक के ऊपर एक रखने पर वे पूरी तरह ढक लेते हैं — यही सर्वांगसमता (Congruence) है!",
            englishAnalogy = "Congruent triangles have identical shape and size. Match 3 valid elements (SAS, ASA, AAS, SSS, RHS) and conclude remaining parts equal by CPCT.",
            hindiMistake = "AAA से त्रिभुज सर्वांगसम (congruent) नहीं, केवल समरूप (similar) होते हैं।",
            englishMistake = "Never write AAA or SSA as a congruence criterion.",
            hindiShortcut = "Proof में सबसे पहले उभयनिष्ठ भुजा (Common Side) पकड़ो!",
            englishShortcut = "Spot shared/common sides and vertically opposite angles first in every proof.",
            examples = listOf(
                SolvedExample("1. Equilateral △ each angle?", "180°/3 = 60°", "60°"),
                SolvedExample("2. Isosceles △ vertex = 80° → base?", "(180−80)/2 = 50° each", "50° प्रत्येक"),
                SolvedExample("3. Right △ + Hypotenuse + 1 side?", "RHS Congruence Rule", "RHS नियम"),
                SolvedExample("4. 3 sides equal?", "SSS Congruence Rule", "SSS नियम"),
                SolvedExample("5. 2 sides + included angle?", "SAS Congruence Rule", "SAS नियम"),
                SolvedExample("6. 2 angles + included side?", "ASA Congruence Rule", "ASA नियम"),
                SolvedExample("7. 2 angles + non-included side?", "AAS Congruence Rule", "AAS नियम"),
                SolvedExample("8. Equal sides ke opposite angles?", "Hamesha EQUAL hote hain!", "बराबर होते हैं"),
                SolvedExample("9. CPCT full form?", "Corresponding Parts of Congruent Triangles", "CPCT पूरा नाम"),
                SolvedExample("10. Is △ABC ≅ △DEF with AB=DE, ∠B=∠E, BC=EF?", "YES, by SAS!", "हाँ, SAS से")
            ),
            videoQuery = "Class 9 Triangles Congruence Proofs easy trick Hindi"
        ),
        "halwa_circles" to LessonEnrichment(
            hindiAnalogy = "केंद्र (Center) का कोण बड़ा भाई (2x) है और परिधि (Boundary) का कोण छोटा भाई (x) है — एक ही चाप (arc) पर!",
            englishAnalogy = "An arc subtends double the angle at the center compared to any point on the remaining circle circumference.",
            hindiMistake = "अर्धवृत्त (semicircle) में बना कोण हमेशा 90° होता है — इसे मत भूलना!",
            englishMistake = "Angle in a semicircle is always 90° because the diameter subtends 180° at the center.",
            hindiShortcut = "चक्रीय चतुर्भुज (Cyclic Quad) में आमने-सामने के कोणों का योग 180° होता है।",
            englishShortcut = "Opposite angles of a cyclic quadrilateral always add up to 180°.",
            examples = listOf(
                SolvedExample("1. Center angle 120° → Boundary?", "120° / 2 = 60°", "60°"),
                SolvedExample("2. Boundary angle 35° → Center?", "2 × 35° = 70°", "70°"),
                SolvedExample("3. Semicircle angle?", "Always 90°", "90°"),
                SolvedExample("4. Cyclic quad ∠A = 85° → ∠C?", "180° − 85° = 95°", "95°"),
                SolvedExample("5. Longest chord of circle?", "Diameter (2r)", "व्यास (Diameter)"),
                SolvedExample("6. Radius = 5 cm, chord = 8 cm → dist from center?", "√(5²−4²) = √9 = 3 cm", "3 cm"),
                SolvedExample("7. Chord dist = 6 cm, r = 10 cm → chord length?", "2 × √(10²−6²) = 2 × 8 = 16 cm", "16 cm"),
                SolvedExample("8. Equal chords at center make?", "Equal angles!", "बराबर कोण"),
                SolvedExample("9. Cyclic parallelogram hamesha?", "Rectangle banta hai!", "आयत बनता है"),
                SolvedExample("10. Same segment angles?", "Hamesha EQUAL!", "बराबर होते हैं")
            ),
            videoQuery = "Class 9 Maths Circles Theorems easy trick Hindi"
        ),
        "halwa_heron" to LessonEnrichment(
            hindiAnalogy = "तीनों भुजाओं को जोड़कर आधा कर दो — वही अर्धपरिमाप (s) है। फिर √ के अंदर अभाज्य गुणनखंड के जोड़े बनाकर बाहर निकाल लो!",
            englishAnalogy = "Compute semi-perimeter s = (a+b+c)/2, then factor terms inside √[s(s−a)(s−b)(s−c)] into prime pairs to avoid messy large multiplication.",
            hindiMistake = "अंत में वर्गमूल निकालना और cm² / m² इकाई लिखना कभी न भूलें।",
            englishMistake = "Never forget the square root or the square unit (cm² / m²) in your final answer.",
            hindiShortcut = "√ के अंदर गुणा मत करो — जोड़े (pairs) बनाकर बाहर निकालो!",
            englishShortcut = "Factorize inside the square root instead of multiplying huge numbers.",
            examples = listOf(
                SolvedExample("1. Sides 3, 4, 5 cm?", "s=6 → √(6×3×2×1) = 6 cm²", "6 cm²"),
                SolvedExample("2. Sides 6, 8, 10 cm?", "s=12 → √(12×6×4×2) = 24 cm²", "24 cm²"),
                SolvedExample("3. Sides 5, 12, 13 cm?", "s=15 → √(15×10×3×2) = 30 cm²", "30 cm²"),
                SolvedExample("4. Equilateral side 6 cm?", "(√3/4)×36 = 9√3 cm²", "9√3 cm²"),
                SolvedExample("5. Equilateral side 10 cm?", "(√3/4)×100 = 25√3 cm²", "25√3 cm²"),
                SolvedExample("6. Sides 13, 14, 15 cm?", "s=21 → √(21×8×7×6) = 84 cm²", "84 cm²"),
                SolvedExample("7. Perimeter 32, a=8, b=11?", "c = 32−19 = 13; s=16 → 8√30 cm²", "8√30 cm²"),
                SolvedExample("8. Isosceles sides 5, 5, 6?", "s=8 → √(8×3×3×2) = 12 cm²", "12 cm²"),
                SolvedExample("9. Ratio 3:4:5, perim=24?", "Sides 6, 8, 10 → Area 24 cm²", "24 cm²"),
                SolvedExample("10. Sides 7, 24, 25 cm?", "s=28 → √(28×21×4×3) = 84 cm²", "84 cm²")
            ),
            videoQuery = "Class 9 Herons Formula solved examples Hindi"
        ),
        "halwa_mensuration" to LessonEnrichment(
            hindiAnalogy = "शंकु (Cone) = जन्मदिन की टोपी, और अर्धगोला (Hemisphere) = आधा तरबूज! बाहर पेंट करना = क्षेत्रफल, अंदर पानी भरना = आयतन!",
            englishAnalogy = "Use surface area (CSA/TSA) for painting, wrapping, or cloth problems, and volume for water, air, or capacity problems.",
            hindiMistake = "व्यास (Diameter) दिया हो तो पहले r = d/2 ज़रूर निकालें!",
            englishMistake = "Always halve the diameter first (r = d/2) before plugging into formulas.",
            hindiShortcut = "r = 7 या 14 हो तो π = 22/7 लो — तुरंत कट जाएगा!",
            englishShortcut = "Use π = 22/7 when radius or height is a multiple of 7 for instant cancellation.",
            examples = listOf(
                SolvedExample("1. Cone r=7, l=10 → CSA?", "(22/7)×7×10 = 220 cm²", "220 cm²"),
                SolvedExample("2. Cone r=7, h=24 → l?", "√(49+576) = √625 = 25 cm", "25 cm"),
                SolvedExample("3. Cone r=7, h=24 → Vol?", "⅓×(22/7)×7×7×24 = 1232 cm³", "1232 cm³"),
                SolvedExample("4. Sphere r=7 → SA?", "4×(22/7)×7×7 = 616 cm²", "616 cm²"),
                SolvedExample("5. Sphere r=7 → Vol?", "(4/3)×(22/7)×343 ≈ 1437.33 cm³", "1437.33 cm³"),
                SolvedExample("6. Hemisphere r=7 → CSA?", "2×(22/7)×49 = 308 cm²", "308 cm²"),
                SolvedExample("7. Hemisphere r=7 → TSA?", "3×(22/7)×49 = 462 cm²", "462 cm²"),
                SolvedExample("8. Hemisphere r=3.5 → Vol?", "(2/3)×(22/7)×(3.5)³ ≈ 89.83 cm³", "89.83 cm³"),
                SolvedExample("9. 2000 cm³ = ? Litres", "2000 / 1000 = 2 Litres", "2 लीटर"),
                SolvedExample("10. Sphere radius doubled → SA?", "4 times bada ho jata hai!", "4 गुना")
            ),
            videoQuery = "Class 9 Surface Area Volume Cone Sphere numericals Hindi"
        )
    )
}
