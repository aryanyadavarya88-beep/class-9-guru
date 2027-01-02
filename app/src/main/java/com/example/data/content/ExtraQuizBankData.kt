package com.example.data.content

import com.example.data.QuizQuestion
import com.example.data.SubjectId

object ExtraQuizBankData {

    val extraQuestions: List<QuizQuestion> = listOf(
        // EXTRA MATHEMATICS (16 new → total 26 Math Qs!)
        QuizQuestion("q_m11", SubjectId.MATH, "Value of (√5 + √2)(√5 − √2) is:", listOf("3", "7", "√3", "25"), 0, "(a+b)(a−b) = a²−b² = 5 − 2 = 3.", "Root ud jayega: 5 minus 2!"),
        QuizQuestion("q_m12", SubjectId.MATH, "Decimal expansion of 1/3 is:", listOf("Terminating", "Non-terminating repeating", "Irrational", "Integer"), 1, "1/3 = 0.3333... (non-terminating recurring).", "3 baar-baar repeat hota hai."),
        QuizQuestion("q_m13", SubjectId.MATH, "Zero of linear polynomial p(x) = 3x − 9 is:", listOf("−3", "3", "9", "0"), 1, "3x − 9 = 0 → 3x = 9 → x = 3.", "p(x) = 0 rakho."),
        QuizQuestion("q_m14", SubjectId.MATH, "Which of these is NOT a polynomial?", listOf("x² + 1", "5", "x + 1/x", "2y³"), 2, "1/x = x^(−1) has a negative exponent, not a whole number.", "Power minus nahi honi chahiye."),
        QuizQuestion("q_m15", SubjectId.MATH, "Abscissa of the point (−7, 4) is:", listOf("4", "−4", "−7", "7"), 2, "Abscissa = x-coordinate = −7.", "Pehla number abscissa hota hai."),
        QuizQuestion("q_m16", SubjectId.MATH, "Coordinates of the Origin are:", listOf("(1, 1)", "(0, 1)", "(1, 0)", "(0, 0)"), 3, "Origin is the intersection of X and Y axes at (0, 0).", "Dono zero!"),
        QuizQuestion("q_m17", SubjectId.MATH, "If y = 2x + 1 passes through (2, k), value of k is:", listOf("3", "4", "5", "6"), 2, "k = 2(2) + 1 = 5.", "x ki jagah 2 rakho."),
        QuizQuestion("q_m18", SubjectId.MATH, "Two distinct points determine how many unique lines?", listOf("0", "1", "2", "Infinite"), 1, "Euclid's Postulate 1: exactly 1 unique straight line.", "Sirf ek seedhi line!"),
        QuizQuestion("q_m19", SubjectId.MATH, "Complement of an angle of 37° is:", listOf("53°", "143°", "63°", "47°"), 0, "Complementary sum = 90° → 90° − 37° = 53°.", "90° mein se minus karo."),
        QuizQuestion("q_m20", SubjectId.MATH, "Supplement of an angle of 105° is:", listOf("85°", "75°", "65°", "15°"), 1, "Supplementary sum = 180° → 180° − 105° = 75°.", "180° mein se minus karo."),
        QuizQuestion("q_m21", SubjectId.MATH, "Angles of an equilateral triangle are each:", listOf("45°", "60°", "90°", "120°"), 1, "180° / 3 = 60° each.", "Teen barabar hisse."),
        QuizQuestion("q_m22", SubjectId.MATH, "Sum of all four interior angles of a quadrilateral is:", listOf("180°", "270°", "360°", "540°"), 2, "A quad splits into 2 triangles: 2 × 180° = 360°.", "Do triangles milakar."),
        QuizQuestion("q_m23", SubjectId.MATH, "Longest chord of a circle is called:", listOf("Radius", "Tangent", "Diameter", "Arc"), 2, "Diameter passes through the center and is the longest chord.", "Center se guzarne wali chord."),
        QuizQuestion("q_m24", SubjectId.MATH, "Slant height of a cone with r=3 cm and h=4 cm is:", listOf("5 cm", "6 cm", "7 cm", "12 cm"), 0, "l = √(3² + 4²) = √25 = 5 cm.", "Pythagoras 3-4-5!"),
        QuizQuestion("q_m25", SubjectId.MATH, "Total Surface Area of a solid hemisphere is:", listOf("2πr²", "3πr²", "4πr²", "(2/3)πr³"), 1, "CSA (2πr²) + flat circular top (πr²) = 3πr².", "2+1 = 3πr²!"),
        QuizQuestion("q_m26", SubjectId.MATH, "Class mark of the interval 30–50 is:", listOf("20", "30", "40", "80"), 2, "Class mark = (30 + 50) / 2 = 40.", "Dono limits ka average!"),

        // EXTRA SCIENCE (14 new → total 24 Science Qs!)
        QuizQuestion("q_s11", SubjectId.SCIENCE, "Direct change of solid into gas without becoming liquid is:", listOf("Evaporation", "Sublimation", "Condensation", "Fusion"), 1, "Example: Camphor (kapoor) and Dry Ice.", "Kapoor wala process!"),
        QuizQuestion("q_s12", SubjectId.SCIENCE, "Which factor DECREASES the rate of evaporation?", listOf("High temperature", "High wind speed", "High humidity", "Large surface area"), 2, "Humid air already holds moisture, slowing evaporation.", "Chipchipi nami!"),
        QuizQuestion("q_s13", SubjectId.SCIENCE, "Mass ratio of Hydrogen to Oxygen in water (H₂O) is:", listOf("2:1", "1:8", "1:16", "8:1"), 1, "2×1 : 1×16 = 2:16 = 1:8 always (Constant Proportions).", "2:16 ko simplify karo."),
        QuizQuestion("q_s14", SubjectId.SCIENCE, "Chemical symbol of Potassium is:", listOf("P", "Pt", "K", "Po"), 2, "From Latin name 'Kalium' → K.", "Latin naam Kalium!"),
        QuizQuestion("q_s15", SubjectId.SCIENCE, "Maximum electrons allowed in the L-shell (n=2) are:", listOf("2", "8", "18", "32"), 1, "Bohr's 2n² rule: 2 × 2² = 8 electrons.", "Formula 2n²!"),
        QuizQuestion("q_s16", SubjectId.SCIENCE, "Isotopes have the same:", listOf("Mass number", "Neutron count", "Atomic number", "Weight"), 2, "Same atomic number (Z), different mass number (A).", "Neeche wala number Z same!"),
        QuizQuestion("q_s17", SubjectId.SCIENCE, "Who discovered the living cell first? No—dead cork cell in 1665?", listOf("Robert Hooke", "Newton", "Mendel", "Dalton"), 0, "Robert Hooke observed honeycomb-like dead cork cells in 1665.", "1665 mein Hooke!"),
        QuizQuestion("q_s18", SubjectId.SCIENCE, "Which solution causes a cell to SWELL (phoolna)?", listOf("Hypertonic", "Hypotonic", "Isotonic", "Saturated"), 1, "Water enters the cell from dilute hypotonic solution.", "Hypo = OOO mota!"),
        QuizQuestion("q_s19", SubjectId.SCIENCE, "Which tissue connects bone to bone?", listOf("Tendon", "Ligament", "Cartilage", "Neuron"), 1, "Ligament connects Bone-to-Bone; Tendon connects Muscle-to-Bone.", "B-L-B yaad rakho!"),
        QuizQuestion("q_s20", SubjectId.SCIENCE, "To convert km/h into m/s, multiply by:", listOf("18/5", "5/18", "10", "3.6"), 1, "1000 / 3600 = 5/18.", "Chhoti unit chahiye → 5 upar!"),
        QuizQuestion("q_s21", SubjectId.SCIENCE, "Slope of a velocity-time graph gives:", listOf("Distance", "Speed", "Acceleration", "Mass"), 2, "Acceleration = Δv / Δt = slope of v-t graph.", "v/t = ?"),
        QuizQuestion("q_s22", SubjectId.SCIENCE, "Newton's 1st Law is also called the Law of:", listOf("Gravitation", "Inertia", "Momentum", "Energy"), 1, "Objects resist any change in rest or motion (Inertia).", "Aalas wala niyam!"),
        QuizQuestion("q_s23", SubjectId.SCIENCE, "SI unit of Momentum (p = mv) is:", listOf("kg·m/s", "N/m²", "m/s²", "Joule"), 0, "Mass (kg) × velocity (m/s) = kg·m/s.", "p = m × v!"),
        QuizQuestion("q_s24", SubjectId.SCIENCE, "Which organelle is called the 'Protein Factory'?", listOf("Vacuole", "Ribosome", "Lysosome", "Chloroplast"), 1, "Ribosomes synthesize proteins inside the cell.", "R se shuru!"),

        // EXTRA SOCIAL SCIENCE (10 new → total 18 SST Qs!)
        QuizQuestion("q_sst9", SubjectId.SST, "Who wrote 'Two Treatises of Government'?", listOf("John Locke", "Rousseau", "Montesquieu", "Napoleon"), 0, "John Locke challenged the divine right of kings.", "Starts with John!"),
        QuizQuestion("q_sst10", SubjectId.SST, "Reign of Terror (1793–94) was led by:", listOf("Louis XVI", "Robespierre", "Napoleon", "Voltaire"), 1, "Maximilien Robespierre used strict controls and the guillotine.", "Starts with R!"),
        QuizQuestion("q_sst11", SubjectId.SST, "Which state does the Tropic of Cancer NOT pass through?", listOf("Gujarat", "Rajasthan", "Odisha", "Tripura"), 2, "The 8 states are GJ, RJ, MP, CG, JH, WB, TR, MZ — not Odisha.", "Garam Chai trick check karo!"),
        QuizQuestion("q_sst12", SubjectId.SST, "Time gap between Gujarat and Arunachal Pradesh is:", listOf("1 hour", "2 hours", "3 hours", "30 min"), 1, "Around 30° longitude difference × 4 min = 120 min = 2 hours.", "Do ghante ka farq!"),
        QuizQuestion("q_sst13", SubjectId.SST, "Outer-most range of the Himalayas is called:", listOf("Himadri", "Himachal", "Shiwalik", "Aravalli"), 2, "Shiwalik is the southernmost, youngest Himalayan range.", "S se outer range!"),
        QuizQuestion("q_sst14", SubjectId.SST, "Which Indian islands are of coral origin?", listOf("Andaman", "Nicobar", "Lakshadweep", "Sri Lanka"), 2, "Lakshadweep is composed of small coral islands in the Arabian Sea.", "L se start!"),
        QuizQuestion("q_sst15", SubjectId.SST, "What is India's share of total world geographical area?", listOf("1.2%", "2.4%", "4.8%", "7.0%"), 1, "3.28 million sq km = about 2.4% of world area.", "2.4 percent!"),
        QuizQuestion("q_sst16", SubjectId.SST, "Growing more than one crop on the same land in a year is:", listOf("Mixed farming", "Multiple cropping", "Inter-trading", "Pastoralism"), 1, "Multiple cropping boosts annual output without new land.", "Ek saal mein kai faslein!"),
        QuizQuestion("q_sst17", SubjectId.SST, "Which country follows 'One person, One vote, One value'?", listOf("Absolute monarchy", "True democracy", "Dictatorship", "Military junta"), 1, "Every adult citizen gets one equal vote in a real democracy.", "Asli loktantra!"),
        QuizQuestion("q_sst18", SubjectId.SST, "Who became Emperor of France in 1804?", listOf("Louis XVI", "Robespierre", "Napoleon Bonaparte", "Mirabeau"), 2, "Napoleon crowned himself Emperor in 1804 and introduced the Napoleonic Code.", "1804 = N!"),

        // EXTRA ENGLISH & GRAMMAR LAB (15 new → total 22 English Qs!)
        QuizQuestion("q_e8", SubjectId.ENGLISH, "Choose correct verb: Each of the boys ____ a prize.", listOf("have", "has", "are", "were"), 1, "'Each' is singular → takes singular verb 'has'.", "Each = singular!"),
        QuizQuestion("q_e9", SubjectId.ENGLISH, "Fill in: He is ____ honest man.", listOf("a", "an", "the", "no article"), 1, "'honest' starts with a vowel sound ('ऑ') → 'an'.", "Sound dekho, spelling nahi!"),
        QuizQuestion("q_e10", SubjectId.ENGLISH, "Fill in: She studies at ____ university.", listOf("a", "an", "many", "few"), 0, "'university' begins with consonant sound 'y' (यू) → 'a'.", "Sound 'यू' hai!"),
        QuizQuestion("q_e11", SubjectId.ENGLISH, "Change to Passive: 'Ravi writes a story.'", listOf("A story wrote Ravi.", "A story is written by Ravi.", "A story was written by Ravi.", "A story has written."), 1, "Simple Present passive = is/am/are + V3 → 'is written'.", "Tense mat badlo!"),
        QuizQuestion("q_e12", SubjectId.ENGLISH, "Modal for moral duty: We ____ respect our elders.", listOf("might", "ought to", "can", "dare"), 1, "'ought to' expresses moral responsibility.", "Naitik kartavya!"),
        QuizQuestion("q_e13", SubjectId.ENGLISH, "Fill in: I have lived here ____ 2018.", listOf("for", "since", "from", "by"), 1, "Fixed starting year (2018) → 'since'.", "Exact starting point!"),
        QuizQuestion("q_e14", SubjectId.ENGLISH, "Fill in: Divide the mangoes ____ the two sisters.", listOf("among", "between", "into", "across"), 1, "For exactly 2 people → 'between'.", "Sirf do log!"),
        QuizQuestion("q_e15", SubjectId.ENGLISH, "Correct sentence:", listOf("He did not went home.", "He did not go home.", "He did not gone home.", "He doesn't went home."), 1, "'did' is ALWAYS followed by base verb V1 ('go').", "did + V1 rule!"),
        QuizQuestion("q_e16", SubjectId.ENGLISH, "Fill in: Neither Rohan nor his friends ____ ready.", listOf("is", "was", "are", "has"), 2, "Verb agrees with nearest subject 'his friends' (plural) → 'are'.", "Paas wala subject dekho!"),
        QuizQuestion("q_e17", SubjectId.ENGLISH, "Indirect speech of: He said, \"I can swim.\"", listOf("He said he can swim.", "He said that he could swim.", "He says he could swim.", "He told he can swim."), 1, "Backshift 'can' → 'could'.", "can ka past!"),
        QuizQuestion("q_e18", SubjectId.ENGLISH, "Fill in: She prefers tea ____ coffee.", listOf("than", "over", "to", "from"), 2, "Fixed collocation: prefer X 'to' Y.", "senior/prefer ke saath 'to'!"),
        QuizQuestion("q_e19", SubjectId.ENGLISH, "Look! The birds ____ in the sky.", listOf("fly", "are flying", "flew", "have flown"), 1, "'Look!' signals an action happening right now → Present Continuous.", "Abhi chal raha hai!"),
        QuizQuestion("q_e20", SubjectId.ENGLISH, "What is the setting year of 'The Fun They Had'?", listOf("2057", "2157", "2257", "1957"), 1, "Margie writes in her diary on 17 May 2157.", "21st nahi, 22nd century!"),
        QuizQuestion("q_e21", SubjectId.ENGLISH, "Poet of 'Wind' is:", listOf("Robert Frost", "Subramania Bharati", "W.B. Yeats", "Vikram Seth"), 1, "Originally written in Tamil by Subramania Bharati.", "Tamil legend poet!"),
        QuizQuestion("q_e22", SubjectId.ENGLISH, "The boy ____ won the medal is my cousin.", listOf("which", "who", "whose", "where"), 1, "Use 'who' for people in relative clauses.", "Insaan ke liye!"),

        // EXTRA HINDI (10 new → total 17 Hindi Qs!)
        QuizQuestion("q_h8", SubjectId.HINDI, "'Heera' aur 'Moti' kiske bail the?", listOf("Gaya", "Jhuri", "Sumati", "Kabir"), 1, "Jhuri dono bailon se bahut pyaar karta tha.", "Dayalu maalik!"),
        QuizQuestion("q_h9", SubjectId.HINDI, "'Lhasa Ki Aur' ke lekhak kaun hain?", listOf("Premchand", "Rahul Sankrityayan", "Kabir Das", "Lallded"), 1, "Rahul Sankrityayan ne Tibet yatra ka varnan kiya.", "Yatra vrittant lekhak!"),
        QuizQuestion("q_h10", SubjectId.HINDI, "'प्रहार' shabd mein kaun sa upsarg hai?", listOf("हार", "प्र", "पर", "प"), 1, "'प्र' + 'हार' = प्रहार (upsarg aage lagta hai).", "Aage wala tukda!"),
        QuizQuestion("q_h11", SubjectId.HINDI, "'पढ़ाई' shabd mein kaun sa pratyay hai?", listOf("पढ़", "ई", "आई", "ाई"), 2, "'पढ़' + 'आई' = पढ़ाई (pratyay peeche lagta hai).", "Peeche wala tukda!"),
        QuizQuestion("q_h12", SubjectId.HINDI, "'नीलकमल' mein kaun sa samas hai?", listOf("Dvigu", "Dvandva", "Karmadharaya", "Avyayibhav"), 2, "Neela (visheshan) + kamal (visheshya) → Karmadharaya.", "Visheshan-visheshya!"),
        QuizQuestion("q_h13", SubjectId.HINDI, "'दशानन' (Ravan) kis samas ka udaharan hai?", listOf("Dvigu", "Bahuvrihi", "Tatpurush", "Dvandva"), 1, "Jab teesra vishesh arth (Ravan) nikle → Bahuvrihi Samas.", "VIP teesra naam!"),
        QuizQuestion("q_h14", SubjectId.HINDI, "'राजपुत्र' (raja ka putra) ka samas hai:", listOf("Tatpurush", "Dvigu", "Dvandva", "Avyayibhav"), 0, "Karak chinh 'ka' lupt hai → Tatpurush Samas.", "'ka/ki/ke' chhupa ho!"),
        QuizQuestion("q_h15", SubjectId.HINDI, "Kabir kis bhakti dhara ke kavi hain?", listOf("Sagun", "Nirgun", "Reetikal", "Aadhunik"), 1, "Kabir Nirgun Bhakti ke mahan sant kavi the.", "Bina murti-roop bhakti!"),
        QuizQuestion("q_h16", SubjectId.HINDI, "Shekar Vihar mein lekhak ko kitni pothiyan mili thin?", listOf("50", "103", "200", "18"), 1, "Buddha Vachan ki 103 bhari hastlikhit pothiyan mili thin.", "100 se 3 zyada!"),
        QuizQuestion("q_h17", SubjectId.HINDI, "'नौ दो ग्यारह होना' muhavare ka sahi arth hai:", listOf("Ginti karna", "Bhag jana", "Ruk jana", "Jhagda karna"), 1, "Yeh prachlit Hindi muhavara 'tezi se bhag jana' ke liye aata hai.", "Chori karke...!")
    )
}
