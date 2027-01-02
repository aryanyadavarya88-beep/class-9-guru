package com.example.data.content

import com.example.data.ChapterNote
import com.example.data.SolvedExample

object ChapterEnrichmentData {

    data class NoteEnrichment(
        val hindiSummary: String,
        val englishSummary: String,
        val hindiTrick: String,
        val englishTrick: String,
        val videoQuery: String,
        val examples: List<SolvedExample> = emptyList()
    )

    val byChapterId: Map<String, NoteEnrichment> = mapOf(
        "mth_1" to NoteEnrichment(
            hindiSummary = "वास्तविक संख्याएँ = परिमेय (Rational) + अपरिमेय (Irrational)। परीक्षा में √2, √3 का परिमेयीकरण, आवर्ती दशमलव को p/q रूप में बदलना और घातांक के नियम सबसे महत्वपूर्ण हैं।",
            englishSummary = "Real numbers combine rational (terminating or repeating decimals, expressible as p/q) and irrational numbers (non-terminating, non-repeating like √2, π). Focus on exponent laws and denominator rationalisation.",
            hindiTrick = "हर (denominator) से वर्गमूल हटाने के लिए बीच का चिह्न उलटकर ऊपर-नीचे गुणा कर दें!",
            englishTrick = "Multiply top and bottom by the conjugate (opposite middle sign) to clear square roots from the denominator.",
            videoQuery = "Class 9 Maths Chapter 1 Number Systems one shot Hindi",
            examples = listOf(
                SolvedExample("0.333... in p/q", "x=0.333... → 10x−x = 3 → x = 3/9 = 1/3", "1/3"),
                SolvedExample("0.4747... in p/q", "100x−x = 47 → x = 47/99", "47/99"),
                SolvedExample("64^(1/2)", "√64 = 8", "8"),
                SolvedExample("32^(1/5)", "(2^5)^(1/5) = 2", "2"),
                SolvedExample("125^(−1/3)", "1 / 5 = 1/5", "1/5"),
                SolvedExample("Rationalise 1/√5", "√5 / 5", "√5 / 5"),
                SolvedExample("Rationalise 1/(√7−2)", "(√7+2) / (7−4) = (√7+2)/3", "(√7+2)/3"),
                SolvedExample("2^(2/3) × 2^(1/3)", "2^(3/3) = 2¹ = 2", "2"),
                SolvedExample("Is √25 rational?", "YES, √25 = 5 = 5/1", "हाँ, परिमेय है"),
                SolvedExample("Between 1 & 2, 1 irrational?", "1.1010010001... (non-repeating)", "कोई भी अनंत अनावर्ती")
            )
        ),
        "mth_2" to NoteEnrichment(
            hindiSummary = "बहुपद (Polynomial) की घात (degree) चर की सबसे बड़ी पूर्ण संख्या शक्ति होती है। सभी 8 बीजीय सर्वसमिकाएँ और गुणनखंड प्रमेय परीक्षा में सीधे 3–4 अंक दिलाते हैं।",
            englishSummary = "A polynomial has whole-number exponents. Master degree, zeroes, the Factor Theorem, and all 8 algebraic identities for high-mark exam questions.",
            hindiTrick = "तीन घनों (cubes) का योग दिखे तो पहले a+b+c = 0 जांचो — हो तो सीधा 3abc लिख दो!",
            englishTrick = "Whenever a + b + c = 0, remember a³ + b³ + c³ = 3abc.",
            videoQuery = "Class 9 Maths Chapter 2 Polynomials one shot Hindi",
            examples = listOf(
                SolvedExample("Zero of 2x + 5", "2x+5=0 → x = −5/2", "−5/2"),
                SolvedExample("Degree of constant 7", "7 = 7·x⁰ → Degree = 0", "शून्य"),
                SolvedExample("Degree of zero poly", "Not defined!", "अपरिभाषित"),
                SolvedExample("Coeff of x² in 2−x²+x³", "−1", "−1"),
                SolvedExample("p(x)=x²−1 at x=−1", "(−1)²−1 = 0 → −1 is a zero!", "शून्यक है"),
                SolvedExample("103 × 107", "10000 + 1000 + 21 = 11,021", "11,021"),
                SolvedExample("Factor x²+5x+6", "(x+2)(x+3)", "(x+2)(x+3)"),
                SolvedExample("Factor 49x²−25y²", "(7x+5y)(7x−5y)", "(7x+5y)(7x−5y)"),
                SolvedExample("(−12)³+7³+5³", "3(−12)(7)(5) = −1,260", "−1,260"),
                SolvedExample("Remainder: x³+1 by x+1", "p(−1) = −1+1 = 0", "0")
            )
        ),
        "mth_4" to NoteEnrichment(
            hindiSummary = "दो चरों वाले रैखिक समीकरण (ax + by + c = 0) का ग्राफ हमेशा एक सीधी रेखा होता है और इसके अनंत (infinite) हल होते हैं।",
            englishSummary = "A linear equation in two variables (ax + by + c = 0) has infinitely many solutions and always graphs as a straight line.",
            hindiTrick = "एक बार x=0 रखकर y निकालो, फिर y=0 रखकर x निकालो — ग्राफ 10 सेकंड में तैयार!",
            englishTrick = "Plug x = 0 to get the y-intercept, then y = 0 to get the x-intercept for instant graphing.",
            videoQuery = "Class 9 Maths Linear Equations in Two Variables Hindi",
            examples = listOf(
                SolvedExample("2x + 3y = 6 at x=0", "3y = 6 → y = 2 → (0,2)", "(0, 2)"),
                SolvedExample("2x + 3y = 6 at y=0", "2x = 6 → x = 3 → (3,0)", "(3, 0)"),
                SolvedExample("Equation of X-axis", "y = 0", "y = 0"),
                SolvedExample("Equation of Y-axis", "x = 0", "x = 0"),
                SolvedExample("Line y = 4 parallel to?", "X-axis", "X-अक्ष के समांतर")
            )
        ),
        "mth_6" to NoteEnrichment(
            hindiSummary = "Z-आकार (एकांतर कोण बराबर), F-आकार (संगत कोण बराबर), और C-आकार (सहांतर कोण योग 180°) से रेखाएँ और कोण के हर प्रश्न आसानी से हल होते हैं।",
            englishSummary = "Master linear pairs, vertically opposite angles, triangle angle-sum (180°), and Z/F/C parallel line transversal rules.",
            hindiTrick = "Z = बराबर, F = बराबर, C = जोड़ 180°!",
            englishTrick = "Z (alternate = equal), F (corresponding = equal), C (co-interior = 180°).",
            videoQuery = "Class 9 Maths Lines and Angles Hindi",
            examples = listOf(
                SolvedExample("Complement of 40°", "90° − 40° = 50°", "50°"),
                SolvedExample("Supplement of 130°", "180° − 130° = 50°", "50°"),
                SolvedExample("Linear pair x+50°=180°", "x = 130°", "130°"),
                SolvedExample("Ext angle (45°, 65°)", "45° + 65° = 110°", "110°"),
                SolvedExample("Reflex of 140°", "360° − 140° = 220°", "220°")
            )
        ),
        "mth_7" to NoteEnrichment(
            hindiSummary = "दो त्रिभुज सर्वांगसम (≅) तब होते हैं जब वे SAS, ASA, AAS, SSS या RHS नियमों को संतुष्ट करें। इसके बाद CPCT से शेष भाग बराबर सिद्ध किए जाते हैं।",
            englishSummary = "Use SAS, ASA, AAS, SSS, or RHS to prove triangles congruent, then apply CPCT to prove corresponding sides or angles equal.",
            hindiTrick = "3 बराबर जोड़े ढूँढो → Congruent सिद्ध करो → बाकी 'CPCT से'!",
            englishTrick = "Match 3 valid parts, state the rule, and finish with CPCT.",
            videoQuery = "Class 9 Maths Triangles Congruence Hindi"
        ),
        "mth_10" to NoteEnrichment(
            hindiSummary = "केंद्र पर बना कोण परिधि के कोण का दुगना होता है, अर्धवृत्त का कोण हमेशा 90° होता है, और चक्रीय चतुर्भुज के विपरीत कोणों का योग 180° होता है।",
            englishSummary = "Core circle theorems: center angle = 2 × circumference angle, angle in a semicircle = 90°, cyclic quadrilateral opposite angles sum to 180°.",
            hindiTrick = "केंद्र = बड़ा भाई (2x), परिधि = छोटा भाई (x)!",
            englishTrick = "Center angle is always twice the inscribed angle on the same arc.",
            videoQuery = "Class 9 Maths Circles one shot Hindi"
        ),
        "mth_12" to NoteEnrichment(
            hindiSummary = "जब ऊँचाई न दी हो और केवल तीनों भुजाएँ पता हों, तो s = (a+b+c)/2 निकालकर √[s(s−a)(s−b)(s−c)] सूत्र लगाएँ।",
            englishSummary = "Find semi-perimeter s = (a+b+c)/2 and compute triangle area using √[s(s−a)(s−b)(s−c)].",
            hindiTrick = "गुणा करने से पहले अभाज्य गुणनखंड के जोड़े बनाकर बाहर निकालें!",
            englishTrick = "Prime-factorize inside the radical to take clean pairs outside.",
            videoQuery = "Class 9 Maths Herons Formula Hindi"
        ),
        "mth_13" to NoteEnrichment(
            hindiSummary = "शंकु (Cone), गोला (Sphere) और अर्धगोला (Hemisphere) के पृष्ठीय क्षेत्रफल व आयतन के सूत्र याद रखें और π = 22/7 से गणना सरल बनाएँ।",
            englishSummary = "Know CSA, TSA, and Volume formulas for Cone, Sphere, and Hemisphere, converting diameter to radius (r = d/2) first.",
            hindiTrick = "पेंट/कपड़ा = क्षेत्रफल, पानी/हवा/लीटर = आयतन!",
            englishTrick = "Painting/wrapping = Surface Area; liquid/capacity = Volume.",
            videoQuery = "Class 9 Maths Surface Area and Volume Hindi"
        ),
        "sci_1" to NoteEnrichment(
            hindiSummary = "पदार्थ (Matter) सूक्ष्म कणों से बना है जो लगातार गति करते हैं। वाष्पीकरण (Evaporation) से ठंडक मिलती है और केल्विन = सेल्सियस + 273 होता है।",
            englishSummary = "Matter consists of tiny moving particles with spaces and attraction between them. Evaporation causes cooling; K = °C + 273.",
            hindiTrick = "ताप, सतह और हवा बढ़ाओ, नमी घटाओ → वाष्पीकरण तेज़!",
            englishTrick = "Higher temperature, surface area, and wind speed up evaporation; humidity slows it.",
            videoQuery = "Class 9 Science Matter in Our Surroundings Hindi",
            examples = listOf(
                SolvedExample("0°C in Kelvin", "0 + 273 = 273 K", "273 K"),
                SolvedExample("100°C in Kelvin", "100 + 273 = 373 K", "373 K"),
                SolvedExample("300 K in Celsius", "300 − 273 = 27°C", "27°C"),
                SolvedExample("573 K in Celsius", "573 − 273 = 300°C", "300°C"),
                SolvedExample("Sublimation examples", "Camphor, Naphthalene, Dry Ice (CO₂)", "कपूर, सूखी बर्फ")
            )
        ),
        "sci_3" to NoteEnrichment(
            hindiSummary = "द्रव्यमान संरक्षण व स्थिर अनुपात के नियम और क्रिस-क्रॉस संयोजकता (Valency) से रासायनिक सूत्र बनाना इस अध्याय की जान है।",
            englishSummary = "Core laws of chemical combination and writing accurate chemical formulas using valency criss-cross.",
            hindiTrick = "संकेत लिखो → संयोजकता लिखो → तिरछा (cross) गुणा करो!",
            englishTrick = "Write symbols, put valencies underneath, and criss-cross to get the formula.",
            videoQuery = "Class 9 Science Atoms and Molecules Hindi",
            examples = listOf(
                SolvedExample("NaCl formula", "Na(1) + Cl(1) → NaCl", "नमक"),
                SolvedExample("MgCl₂ formula", "Mg(2) + Cl(1) → MgCl₂", "मैग्नीशियम क्लोराइड"),
                SolvedExample("Al₂O₃ formula", "Al(3) + O(2) → Al₂O₃", "एल्युमीनियम ऑक्साइड"),
                SolvedExample("CaO formula", "Ca(2) + O(2) → CaO (cancel 2)", "बुझा बिना चूना"),
                SolvedExample("Molecular mass CO₂", "12 + 2(16) = 44 u", "44 u")
            )
        ),
        "sci_4" to NoteEnrichment(
            hindiSummary = "परमाणु के केंद्र में नाभिक (प्रोटॉन + न्यूट्रॉन) और बाहर K, L, M, N कोशों (2n²) में इलेक्ट्रॉन घूमते हैं। समस्थानिक (Isotopes) व समभारिक (Isobars) ज़रूर याद करें।",
            englishSummary = "Atoms contain protons (+), neutrons (0) in the nucleus, and electrons (−) in shells following 2n². Distinguish isotopes from isobars.",
            hindiTrick = "PEN = Proton(+), Electron(−), Neutron(0)!",
            englishTrick = "Isotopes = same Z, different A; Isobars = same A, different Z.",
            videoQuery = "Class 9 Science Structure of the Atom Hindi"
        ),
        "sci_5" to NoteEnrichment(
            hindiSummary = "कोशिका जीवन की मूल इकाई है। माइटोकॉन्ड्रिया = ऊर्जा घर (ATP), लाइसोसोम = आत्मघाती थैली, क्लोरोप्लास्ट = पादप की रसोई।",
            englishSummary = "Cells are the structural and functional unit of life. Learn organelle nicknames, osmosis solutions, and plant vs animal cell differences.",
            hindiTrick = "Hypo = कोशिका फूलेगी, Hyper = कोशिका सिकुड़ेगी!",
            englishTrick = "Hypotonic swells the cell; hypertonic shrinks it; isotonic keeps size steady.",
            videoQuery = "Class 9 Science Fundamental Unit of Life Cell Hindi"
        ),
        "sci_6" to NoteEnrichment(
            hindiSummary = "पौधों में जाइलम पानी और फ्लोएम भोजन पहुँचाता है। जंतुओं में हृदय पेशी (Cardiac) जीवन भर बिना थके धड़कती है।",
            englishSummary = "Compare plant meristematic/permanent tissues (xylem vs phloem) and animal tissues (muscular, nervous, connective).",
            hindiTrick = "Xylem = जल (Water), Phloem = फल/भोजन (Food)!",
            englishTrick = "Xylem moves water upward; Phloem moves food bidirectionally.",
            videoQuery = "Class 9 Science Tissues one shot Hindi"
        ),
        "sci_7" to NoteEnrichment(
            hindiSummary = "गति के 3 समीकरण (v=u+at, s=ut+½at², v²−u²=2as) हर संख्यात्मक प्रश्न की चाबी हैं।",
            englishSummary = "Apply distance vs displacement, uniform acceleration, graphs, and the three equations of motion.",
            hindiTrick = "समय (t) न दिया हो → 3rd समीकरण! दूरी (s) न दी हो → 1st समीकरण!",
            englishTrick = "No time given → v²−u²=2as; no distance given → v=u+at.",
            videoQuery = "Class 9 Science Motion one shot numericals Hindi"
        ),
        "sci_8" to NoteEnrichment(
            hindiSummary = "न्यूटन के 3 नियम: पहला (जड़त्व), दूसरा (F = ma, कैच वाला उदाहरण), तीसरा (क्रिया-प्रतिक्रिया, रॉकेट)।",
            englishSummary = "Newton's 3 laws cover inertia, F = ma (rate of change of momentum), and equal/opposite action-reaction pairs.",
            hindiTrick = "पहला = आलस (Inertia), दूसरा = F=ma, तीसरा = बराबर बदला!",
            englishTrick = "1st: Inertia, 2nd: F = ma, 3rd: Action = −Reaction.",
            videoQuery = "Class 9 Science Force and Laws of Motion Hindi"
        ),
        "sst_1" to NoteEnrichment(
            hindiSummary = "14 जुलाई 1789 को बास्तील किले के पतन से फ्रांसीसी क्रांति शुरू हुई। तीसरे एस्टेट की आम जनता ने समानता और आज़ादी के लिए भारी करों का विरोध किया।",
            englishSummary = "Sparked by unfair 3-Estate taxation and subsistence crisis, the French Revolution began on 14 July 1789 and championed Liberty, Equality, and Fraternity.",
            hindiTrick = "1789 = बास्तील गिरा, 1793 = आतंक का राज, 1804 = नेपोलियन सम्राट!",
            englishTrick = "1789 Bastille → 1793 Reign of Terror → 1804 Napoleon Emperor.",
            videoQuery = "Class 9 History French Revolution one shot Hindi"
        ),
        "sst_2" to NoteEnrichment(
            hindiSummary = "भारत विश्व का 7वाँ सबसे बड़ा देश है (3.28 मिलियन वर्ग किमी)। मानक याम्योत्तर 82°30'E मिर्ज़ापुर (UP) से गुज़रती है।",
            englishSummary = "India spans 8°4'N–37°6'N and 68°7'E–97°25'E, ranking 7th largest globally with IST at 82°30'E.",
            hindiTrick = "कर्क रेखा (8 राज्य): 'गरम चाय पीकर झांसी वापस तुम मिलो'!",
            englishTrick = "Remember 8 Tropic of Cancer states: GJ, RJ, MP, CG, JH, WB, TR, MZ.",
            videoQuery = "Class 9 Geography India Size and Location Hindi"
        ),
        "sst_3" to NoteEnrichment(
            hindiSummary = "हिमालय की तीन श्रेणियाँ (हिमाद्रि, हिमाचल, शिवालिक), उपजाऊ उत्तरी मैदान (खादर व भांगर), प्रायद्वीपीय पठार और द्वीप समूह भारत की विशेषताएँ हैं।",
            englishSummary = "India features 6 major physiographic divisions including the 3 Himalayan ranges, Northern Plains (Bhangar vs Khadar), Plateau, Desert, Coasts, and Islands.",
            hindiTrick = "खादर = 'खाद' जैसी नई उपजाऊ मिट्टी!",
            englishTrick = "Khadar is newer, flood-renewed fertile alluvium; Bhangar is older alluvium.",
            videoQuery = "Class 9 Geography Physical Features of India Hindi"
        ),
        "sst_4" to NoteEnrichment(
            hindiSummary = "लोकतंत्र वह शासन व्यवस्था है जिसमें जनता अपने शासक चुनती है, चुनाव निष्पक्ष होते हैं, एक व्यक्ति-एक वोट का नियम है और संविधान सर्वोच्च होता है।",
            englishSummary = "True democracy rests on elected authority, free and fair elections, one person-one vote-one value, and rule of law.",
            hindiTrick = "E-F-O-R: Elected, Free elections, One vote, Rule of law!",
            englishTrick = "Check all 4 pillars: Elected leaders, Fair elections, Equal vote value, Rule of law.",
            videoQuery = "Class 9 Civics What is Democracy Why Democracy Hindi"
        ),
        "sst_5" to NoteEnrichment(
            hindiSummary = "किसी भी उत्पादन के 4 मुख्य कारक हैं: भूमि (Land), श्रम (Labour), भौतिक पूँजी (Fixed/Working Capital) और मानव पूँजी (Human Capital)।",
            englishSummary = "Production requires Land, Labour, Physical Capital (fixed & working), and Human Capital.",
            hindiTrick = "4 स्तंभ: L-L-C-H (भूमि, श्रम, पूँजी, मानव मस्तिष्क)!",
            englishTrick = "Fixed capital lasts years (tractors); working capital is consumed (seeds, cash).",
            videoQuery = "Class 9 Economics Story of Village Palampur Hindi"
        ),
        "eng_1" to NoteEnrichment(
            hindiSummary = "वर्ष 2157 में मार्गी और टॉमी को एक पुरानी कागज़ की किताब मिलती है। उन्हें एहसास होता है कि पुराने स्कूलों में दोस्तों के साथ मिलकर पढ़ने में असली मज़ा था।",
            englishSummary = "Set in 2157, Isaac Asimov's story contrasts lonely robotic homeschooling with the warmth, friendship, and shared joy of traditional classrooms.",
            hindiTrick = "असली स्कूल = दोस्त + मानवीय शिक्षक + साथ सीखने का मज़ा!",
            englishTrick = "Theme: Technology teaches facts, but real schools nurture friendship and empathy.",
            videoQuery = "Class 9 English The Fun They Had explanation Hindi"
        ),
        "eng_2" to NoteEnrichment(
            hindiSummary = "एवलिन ग्लेनी ने बधिर होकर भी कंपन महसूस कर संगीत जीता, और उस्ताद बिस्मिल्लाह खाँ ने शहनाई को विश्व पहचान दिलाकर 2001 में भारत रत्न पाया।",
            englishSummary = "Celebrates two legends: Evelyn Glennie feeling music vibrations and Ustad Bismillah Khan elevating the Shehnai to global renown.",
            hindiTrick = "एवलिन = Vibrations, बिस्मिल्लाह खाँ = शहनाई + 2001 भारत रत्न!",
            englishTrick = "Mentors & milestones: Ron Forbes mentored Evelyn; Bharat Ratna (2001) honoured Bismillah Khan.",
            videoQuery = "Class 9 English The Sound of Music explanation Hindi"
        ),
        "eng_3" to NoteEnrichment(
            hindiSummary = "कवि रॉबर्ट फ्रॉस्ट बताते हैं कि जीवन में चुने गए हमारे फ़ैसले ही हमारा भविष्य बनाते हैं — कम चला हुआ रास्ता हिम्मत और अनोखी पहचान देता है।",
            englishSummary = "Robert Frost uses two diverging forest roads as a metaphor for life's choices, encouraging individuality and thoughtful decisions.",
            hindiTrick = "Rhyme Scheme हमेशा: A-B-A-A-B!",
            englishTrick = "Every 5-line stanza uses the rhyme scheme abaab.",
            videoQuery = "Class 9 English The Road Not Taken explanation Hindi"
        ),
        "eng_4" to NoteEnrichment(
            hindiSummary = "तेज़ हवा जीवन की कठिनाइयों का प्रतीक है — यह कमज़ोर को तोड़ देती है लेकिन मज़बूत इरादों को और अधिक निखार देती है।",
            englishSummary = "Subramania Bharati compares wind to life's adversities: build strength within so challenges fuel your fire instead of extinguishing it.",
            hindiTrick = "कमज़ोर टूटते हैं, मज़बूत निखरते हैं!",
            englishTrick = "Key devices: Anaphora ('Don't...') and Personification of the Wind.",
            videoQuery = "Class 9 English Wind poem explanation Hindi"
        ),
        "eng_5" to NoteEnrichment(
            hindiSummary = "अंग्रेज़ी व्याकरण में Tenses, Modals और Reported Speech के लिए अब अलग से पूरा 'English Grammar Lab' सेक्शन भी जोड़ दिया गया है!",
            englishSummary = "Quick recap of Tenses, Modals, and Reported Speech. Open the dedicated English Grammar Lab for 8 deep chapters with 12 examples each!",
            hindiTrick = "डायरेक्ट से इनडायरेक्ट में सभी क्रियाओं को एक कदम भूतकाल में ले जाएँ!",
            englishTrick = "Explore the full English Grammar Lab from Home or English Hub for deep rules + 96 examples!",
            videoQuery = "Class 9 English Grammar one shot Tenses Modals Reported Speech"
        ),
        "hin_1" to NoteEnrichment(
            hindiSummary = "मुंशी प्रेमचंद की अमर कहानी में हीरा (शांत) और मोती (साहसी) की दोस्ती हमें सिखाती है कि आज़ादी सबसे अनमोल है और एकता में अपार शक्ति है।",
            englishSummary = "Premchand's classic tale of two oxen, Heera and Moti, celebrates unbreakable friendship, dignity, and the struggle for freedom.",
            hindiTrick = "हीरा = शांत दिमाग, मोती = बहादुर दिल!",
            englishTrick = "Moral: Unity and perseverance always triumph over oppression.",
            videoQuery = "Class 9 Hindi Do Bailon Ki Katha full explanation"
        ),
        "hin_2" to NoteEnrichment(
            hindiSummary = "राहुल सांकृत्यायन की तिब्बत यात्रा में वहाँ के समाज (बिना जाति-पाति और पर्दा प्रथा), मेहमाननवाज़ी और बौद्ध ग्रंथों (कंजुर पोथियाँ) का रोचक वर्णन है।",
            englishSummary = "Travelogue describing Rahul Sankrityayan's daring journey to Tibet disguised as a beggar, highlighting Tibetan culture and Buddhist manuscripts.",
            hindiTrick = "ल्हासा = तिब्बत यात्रा + मित्र सुमति + 103 पोथियाँ!",
            englishTrick = "Key points: No caste/purdah system, warm hospitality, companion Sumati, 103 Kanjur scriptures.",
            videoQuery = "Class 9 Hindi Lhasa Ki Aur explanation"
        ),
        "hin_3" to NoteEnrichment(
            hindiSummary = "कबीर ने बाहरी आडंबर व धर्म-जाति के भेदभाव को त्यागकर सच्चे मन और अच्छे कर्मों से ईश्वर को अपने भीतर खोजने का संदेश दिया है।",
            englishSummary = "Kabir rejects religious hypocrisy and caste pride, teaching that true devotion lives inside a pure heart and noble deeds.",
            hindiTrick = "दिखावे से दूर, कर्म और दिल साफ़ रखो!",
            englishTrick = "Core message: Seek the divine within through love, humility, and equality.",
            videoQuery = "Class 9 Hindi Kabir Sakhiyan Sabad explanation"
        ),
        "hin_4" to NoteEnrichment(
            hindiSummary = "उपसर्ग शब्द के आगे लगता है, प्रत्यय पीछे लगता है, और 6 समास के नियम हिंदी व्याकरण में पूरे अंक दिलाते हैं।",
            englishSummary = "Prefix (Upsarg) joins before a word, suffix (Pratyay) after, and 6 Samas types make Hindi grammar effortless.",
            hindiTrick = "द्विगु = संख्या (चौराहा), द्वंद्व = 'और' (माता-पिता), बहुव्रीहि = तीसरा अर्थ!",
            englishTrick = "Remember: Upsarg = Front, Pratyay = Back, Dvigu = Digit/Number.",
            videoQuery = "Class 9 Hindi Vyakaran Upsarg Pratyay Samas trick",
            examples = listOf(
                SolvedExample("उपसर्ग: प्र + हार", "प्रहार", "प्र उपसर्ग"),
                SolvedExample("उपसर्ग: अ + सत्य", "असत्य", "अ उपसर्ग"),
                SolvedExample("उपसर्ग: सु + पुत्र", "सुपुत्र", "सु उपसर्ग"),
                SolvedExample("प्रत्यय: पढ़ + आई", "पढ़ाई", "आई प्रत्यय"),
                SolvedExample("प्रत्यय: दया + लु", "दयालु", "लु प्रत्यय"),
                SolvedExample("द्विगु: चौराहा", "चार राहों का समूह", "संख्या = द्विगु"),
                SolvedExample("द्वंद्व: दिन-रात", "दिन और रात", "योजक चिह्न"),
                SolvedExample("कर्मधारय: नीलकमल", "नीला है जो कमल", "विशेषण-विशेष्य"),
                SolvedExample("तत्पुरुष: राजपुत्र", "राजा का पुत्र", "कारक चिह्न"),
                SolvedExample("बहुव्रीहि: दशानन", "दस आनन (रावण)", "तीसरा अर्थ")
            )
        ),
        "hin_5" to NoteEnrichment(
            hindiSummary = "कश्मीरी संत ललद्यद कहती हैं कि जीवन कच्ची रस्सी जैसी नाव है; अहंकार छोड़कर संभाव (संतुलन) रखने से ही सच्चा ज्ञान मिलता है।",
            englishSummary = "Kashmiri mystic Lallded compares life to a fragile boat pulled by raw threads, advocating balance and humility over ego.",
            hindiTrick = "न ज़्यादा भोग, न ज़्यादा त्याग — बीच का संतुलन ही सही मार्ग!",
            englishTrick = "Theme: Stay humble, balanced, and recognize the divine within all beings.",
            videoQuery = "Class 9 Hindi Vaakh Lallded full explanation"
        )
    )

    fun enrich(note: ChapterNote): ChapterNote {
        val e = byChapterId[note.id] ?: return note
        return note.copy(
            hindiSummary = e.hindiSummary,
            englishSummary = e.englishSummary,
            hindiTrick = e.hindiTrick,
            englishTrick = e.englishTrick,
            videoSearchQuery = e.videoQuery,
            extraExamples = e.examples
        )
    }
}
