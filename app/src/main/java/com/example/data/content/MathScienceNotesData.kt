package com.example.data.content

import com.example.data.ChapterNote
import com.example.data.ImportanceLevel
import com.example.data.ImportantQA
import com.example.data.NoteSection
import com.example.data.SubjectId

object MathScienceNotesData {

    val mathChapters: List<ChapterNote> = listOf(
        ChapterNote(
            id = "mth_1",
            subjectId = SubjectId.MATH,
            chapterNumber = 1,
            title = "Number Systems",
            subtitle = "Rational, Irrational & Rationalisation",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Real numbers = Rational + Irrational. Exam mein sabse zyada √2, √3 ko samajhna, non-terminating decimals ko p/q form mein badalna, aur denominator ka rationalisation aata hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Number Family (Ek Line Mein)",
                    points = listOf(
                        "Natural (N): 1, 2, 3, ... (ginne wale number)",
                        "Whole (W): 0, 1, 2, 3, ... (0 add kar do)",
                        "Integers (Z): ..., -2, -1, 0, 1, 2, ... (minus + plus)",
                        "Rational (Q): p/q form jahan q ≠ 0 (jaise 3/5, 0.25, 0.333...)",
                        "Irrational: p/q nahi ban sakta — non-terminating & non-repeating (jaise √2, √3, π)"
                    )
                ),
                NoteSection(
                    heading = "2. Laws of Exponents (VVIP Formulas)",
                    points = listOf(
                        "a^m × a^n = a^(m+n)",
                        "a^m ÷ a^n = a^(m-n)",
                        "(a^m)^n = a^(m×n)",
                        "a^0 = 1  |  a^(-n) = 1 / a^n",
                        "a^(1/n) = n√a  (jaise 8^(1/3) = 2)"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "3. Rationalisation Shortcut",
                    points = listOf(
                        "Agar denominator √a ho → upar-neeche √a se multiply karo.",
                        "Agar denominator (a + √b) ho → conjugate (a − √b) se multiply karo.",
                        "Identity lagegi: (a + √b)(a − √b) = a² − b (root gayab!)"
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "(a + √b)(a − √b) = a² − b",
                "a^m × a^n = a^(m+n)",
                "Decimal: 0.bar(x) = x/9",
                "π is Irrational, 22/7 is Rational approx"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Express 0.6666... (0.6 bar) in p/q form.",
                    answer = "Let x = 0.666... Multiply by 10 → 10x = 6.666... Subtract: 9x = 6 → x = 6/9 = 2/3.",
                    marksTag = "3 Marks"
                ),
                ImportantQA(
                    question = "Rationalise the denominator of 1 / (√7 − √6).",
                    answer = "Multiply top & bottom by (√7 + √6): (√7 + √6) / (7 − 6) = √7 + √6.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Denominator se root bhagao: bas beech ka SIGN ulta karke upar-neeche multiply kar do!"
        ),
        ChapterNote(
            id = "mth_2",
            subjectId = SubjectId.MATH,
            chapterNumber = 2,
            title = "Polynomials",
            subtitle = "Zeroes, Remainder Theorem & 8 Identities",
            readMinutes = 7,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Algebra ka asli engine! Degree = variable ki sabse badi power. Zero matlab woh value jispe p(x) = 0 ho jaye. Saari 8 algebraic identities exam mein seedhe 3-4 marks dilati hain.",
            sections = listOf(
                NoteSection(
                    heading = "1. Polynomial Types (Power Ke Hisaab Se)",
                    points = listOf(
                        "Linear (Degree 1): ax + b  → max 1 zero",
                        "Quadratic (Degree 2): ax² + bx + c  → max 2 zeroes",
                        "Cubic (Degree 3): ax³ + bx² + cx + d  → max 3 zeroes",
                        "Note: √x ya 1/x polynomial NAHI hote (power whole number chahiye)."
                    )
                ),
                NoteSection(
                    heading = "2. Must-Know Identities (Rat Lo Nahi, Samjho)",
                    points = listOf(
                        "(x + y)² = x² + 2xy + y²",
                        "(x − y)² = x² − 2xy + y²",
                        "x² − y² = (x + y)(x − y)",
                        "(x + a)(x + b) = x² + (a + b)x + ab",
                        "(x + y + z)² = x² + y² + z² + 2xy + 2yz + 2zx",
                        "If x + y + z = 0, then x³ + y³ + z³ = 3xyz ★"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "3. Factor Theorem",
                    points = listOf(
                        "Agar p(a) = 0 ho, toh (x − a) polynomial p(x) ka factor hoga.",
                        "Ulta bhi sach hai: (x − a) factor hai toh p(a) hamesha 0 hoga."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "x³ + y³ = (x+y)(x² − xy + y²)",
                "x³ − y³ = (x−y)(x² + xy + y²)",
                "Zero of ax+b is −b/a"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Without actual cubing, find (−12)³ + (7)³ + (5)³.",
                    answer = "Here x=−12, y=7, z=5. Sum x+y+z = −12+7+5 = 0. So x³+y³+z³ = 3xyz = 3(−12)(7)(5) = −1260.",
                    marksTag = "3 Marks"
                ),
                ImportantQA(
                    question = "Factorise x² + 7x + 12.",
                    answer = "Find two numbers whose sum = 7 and product = 12 → 3 & 4. Answer: (x + 3)(x + 4).",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Jab 3 cubes dikhein, pehle sabka jor (sum) check karo. 0 aaye toh seedha 3 × a × b × c maar do!"
        ),
        ChapterNote(
            id = "mth_4",
            subjectId = SubjectId.MATH,
            chapterNumber = 4,
            title = "Linear Equations in Two Variables",
            subtitle = "ax + by + c = 0 & Infinite Solutions",
            readMinutes = 5,
            importance = ImportanceLevel.HIGH,
            quickSummary = "Do variables (x aur y) aur power 1 — iska graph hamesha ek straight line hota hai. Ek equation ke infinite (anginat) solutions hote hain!",
            sections = listOf(
                NoteSection(
                    heading = "1. Standard Form",
                    points = listOf(
                        "Har equation ko ax + by + c = 0 ke form mein likho.",
                        "Yahan a, b, c real numbers hain aur a, b dono ek saath 0 nahi ho sakte.",
                        "x = k ki line Y-axis ke parallel hoti hai.",
                        "y = k ki line X-axis ke parallel hoti hai."
                    )
                ),
                NoteSection(
                    heading = "2. Solution Nikalne Ka Easy Tarika",
                    points = listOf(
                        "Pehle x = 0 rakho → y mil jayega.",
                        "Phir y = 0 rakho → x mil jayega.",
                        "Graph banane ke liye bas 2-3 points plot karke seedhi line khinch do!"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "ax + by + c = 0",
                "Origin = (0, 0)",
                "Infinite solutions for 1 linear equation"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Find value of k if x = 2, y = 1 is a solution of 2x + 3y = k.",
                    answer = "Put x=2, y=1: 2(2) + 3(1) = k → 4 + 3 = k → k = 7.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "X=0 pe Y milega, Y=0 pe X milega — graph ka sabse mast shortcut!"
        ),
        ChapterNote(
            id = "mth_6",
            subjectId = SubjectId.MATH,
            chapterNumber = 6,
            title = "Lines and Angles",
            subtitle = "Linear Pair, Vertically Opposite & Z-F-C Rules",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Geometry ki bhasha yahi se shuru hoti hai! Bas 4 Golden Rules (Linear pair, VOA, Alternate Z-angle, Corresponding F-angle) se har sawal makkhan ban jata hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Angle Pairs (Seedha Yaad)",
                    points = listOf(
                        "Complementary Angles: sum = 90°",
                        "Supplementary Angles: sum = 180°",
                        "Linear Pair: seedhi line pe do angles → sum = 180°",
                        "Vertically Opposite Angles (X shape): hamesha EQUAL hote hain!"
                    )
                ),
                NoteSection(
                    heading = "2. Parallel Lines + Transversal (Z, F, C Trick)",
                    points = listOf(
                        "Z-shape → Alternate Interior Angles EQUAL",
                        "F-shape → Corresponding Angles EQUAL",
                        "C/U-shape → Co-interior Angles sum = 180°"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Triangle angle sum = 180°",
                "Exterior angle = sum of 2 interior opposite angles",
                "Reflex angle = 360° − acute/obtuse angle"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Two supplementary angles are in ratio 2:3. Find them.",
                    answer = "Let angles be 2x and 3x. 2x + 3x = 180° → 5x = 180° → x = 36°. Angles are 72° and 108°.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Z = Alternate (Equal), F = Corresponding (Equal), C = Co-interior (180°)."
        ),
        ChapterNote(
            id = "mth_7",
            subjectId = SubjectId.MATH,
            chapterNumber = 7,
            title = "Triangles (Congruence)",
            subtitle = "SAS, ASA, AAS, SSS & RHS Criteria",
            readMinutes = 7,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Do triangles exact carbon copy tab hote hain jab woh congruent (≅) hon. Proof wale questions mein bas 3 matching cheezein dhoondho aur CPCT se bacha hua equal proof kar do!",
            sections = listOf(
                NoteSection(
                    heading = "1. 5 Congruence Rules",
                    points = listOf(
                        "SAS: 2 sides + unke BEECH wala angle equal",
                        "ASA: 2 angles + unke beech wali side equal",
                        "AAS: 2 angles + koi bhi side equal",
                        "SSS: Teeno sides equal",
                        "RHS: Right angle (90°) + Hypotenuse + koi ek Side equal"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Isosceles Triangle Magic",
                    points = listOf(
                        "Equal sides ke saamne wale angles hamesha EQUAL hote hain.",
                        "Equal angles ke saamne wali sides bhi EQUAL hoti hain."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "CPCT = Corresponding Parts of Congruent Triangles",
                "Warning: AAA & SSA are NOT congruence rules!"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Show that angles of an equilateral triangle are 60° each.",
                    answer = "All 3 sides equal → all 3 angles equal (say x). x + x + x = 180° → 3x = 180° → x = 60°.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Proof mein sirf 3 items match karo → Congruent likho → bacha hua 'By CPCT'!"
        ),
        ChapterNote(
            id = "mth_10",
            subjectId = SubjectId.MATH,
            chapterNumber = 9,
            title = "Circles",
            subtitle = "Chords, Centre Theorem & Cyclic Quadrilateral",
            readMinutes = 7,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Class 9th Geometry ka sabse high-scoring chapter! Theorems ekdum visual hain: center ka angle hamesha circumference wale ka DOUBLE hota hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Top 5 Theorems (Exam Guarantee)",
                    points = listOf(
                        "Equal chords center pe equal angles banati hain.",
                        "Center se chord pe perpendicular usse exact aadha (bisect) karta hai.",
                        "Angle at center = 2 × Angle at remaining circle part ★",
                        "Angle in a semicircle is ALWAYS 90°.",
                        "Cyclic Quadrilateral: opposite angles ka sum = 180°."
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Longest chord = Diameter",
                "Cyclic quad: ∠A + ∠C = 180°, ∠B + ∠D = 180°"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "If angle at center is 100°, find angle at circumference on the same arc.",
                    answer = "Angle at circumference = ½ × Angle at center = ½ × 100° = 50°.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Center pe bada bhai (2x), boundary pe chhota bhai (x)!"
        ),
        ChapterNote(
            id = "mth_12",
            subjectId = SubjectId.MATH,
            chapterNumber = 10,
            title = "Heron's Formula",
            subtitle = "Area of Any Triangle Using 3 Sides",
            readMinutes = 4,
            importance = ImportanceLevel.EASY,
            quickSummary = "Jab height na di ho aur sirf teen sides (a, b, c) pata hon — Heron's Formula lagao aur 100% free ke full marks le jao!",
            sections = listOf(
                NoteSection(
                    heading = "1. Do Step Formula",
                    points = listOf(
                        "Step 1: Semi-perimeter s = (a + b + c) / 2",
                        "Step 2: Area = √[ s(s − a)(s − b)(s − c) ]",
                        "Equilateral triangle shortcut: (√3 / 4) × a²"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "s = (a + b + c) / 2",
                "Area unit: cm² ya m² likhna mat bhoolna!"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Find area of triangle with sides 3 cm, 4 cm, 5 cm.",
                    answer = "s = (3+4+5)/2 = 6 cm. Area = √[6(6−3)(6−4)(6−5)] = √[6×3×2×1] = √36 = 6 cm².",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Square root ke andar multiply mat karo pehle — PRIME FACTORS ke jode bana ke bahar nikalo!"
        ),
        ChapterNote(
            id = "mth_13",
            subjectId = SubjectId.MATH,
            chapterNumber = 11,
            title = "Surface Areas & Volumes",
            subtitle = "Cone, Sphere & Hemisphere Formulas",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "New syllabus ke hisaab se sabse zaroori shapes hain Right Circular Cone, Sphere aur Hemisphere. Calculation mein π = 22/7 use karke 7 se cancel karna seekho!",
            sections = listOf(
                NoteSection(
                    heading = "1. Cone Formulas (l = slant height)",
                    points = listOf(
                        "l = √(r² + h²)",
                        "CSA (Curved) = π r l",
                        "TSA (Total) = π r (l + r)",
                        "Volume = (1/3) π r² h"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Sphere & Hemisphere Formulas",
                    points = listOf(
                        "Sphere Surface Area = 4 π r²  |  Volume = (4/3) π r³",
                        "Hemisphere CSA = 2 π r²  |  TSA = 3 π r²",
                        "Hemisphere Volume = (2/3) π r³"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "1000 cm³ = 1 Litre",
                "Diameter d → radius r = d/2 pehle nikalo!"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Find CSA of cone with radius 7 cm and slant height 10 cm.",
                    answer = "CSA = πrl = (22/7) × 7 × 10 = 220 cm².",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Hemisphere = Sphere ka aadha! Lekin TSA mein top circle (+πr²) add hoke 3πr² ban jata hai."
        )
    )

    val scienceChapters: List<ChapterNote> = listOf(
        ChapterNote(
            id = "sci_1",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 1,
            title = "Matter in Our Surroundings",
            subtitle = "States of Matter, Evaporation & Latent Heat",
            readMinutes = 5,
            importance = ImportanceLevel.HIGH,
            quickSummary = "Hamare aas-paas jo bhi jagah gherta hai aur jisme mass hota hai, woh Matter hai. Solid, Liquid, Gas ke beech conversion aur evaporation se cooling exam ka favourite topic hai!",
            sections = listOf(
                NoteSection(
                    heading = "1. Particles Ki 3 Superpowers",
                    points = listOf(
                        "Unke beech khaali jagah (space) hoti hai.",
                        "Woh lagatar move karte rehte hain (Kinetic Energy).",
                        "Woh ek dusre ko attract (pakad kar) rakhte hain."
                    )
                ),
                NoteSection(
                    heading = "2. Temperature Conversion & Latent Heat",
                    points = listOf(
                        "Kelvin (K) = Celsius (°C) + 273",
                        "Latent Heat = 'chhupi hui garmi' jo temperature badhaye bina state badalti hai (Ice → Water).",
                        "Evaporation causes COOLING: jaise matke ka paani, cotton clothes, sweating."
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "0°C = 273 K",
                "Sublimation: Solid seedha Gas (Camphor/Dry Ice)",
                "Evaporation ↑ with ↑Temp, ↑Surface area, ↑Wind, ↓Humidity"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why should we wear cotton clothes in summer?",
                    answer = "Cotton absorbs sweat well and exposes it to air for easy evaporation. Evaporation absorbs heat from our body, giving a cooling effect.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "T-S-W badhao, Humidity ghatao → Evaporation rocket ban jayega!"
        ),
        ChapterNote(
            id = "sci_3",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 3,
            title = "Atoms and Molecules",
            subtitle = "Dalton, Laws of Combination & Mole/Formula",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Chemistry ka base! Mass kabhi banta ya khatam nahi hota. Criss-cross method se chemical formula banana (jaise Al₂O₃, MgCl₂) bilkul exam guarantee hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Two Golden Chemical Laws",
                    points = listOf(
                        "Law of Conservation of Mass: Total mass of reactants = Total mass of products.",
                        "Law of Constant Proportions: Water (H₂O) kahin ka bhi ho, H:O mass ratio hamesha 1:8 hi rahega!"
                    )
                ),
                NoteSection(
                    heading = "2. Valency Criss-Cross (Formula Maker)",
                    points = listOf(
                        "Symbol likho, neeche unki valency likho, phir CROSS multiply kar do.",
                        "Example: Mg (2+) aur Cl (1−) → MgCl₂",
                        "Example: Al (3+) aur O (2−) → Al₂O₃"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Sodium = Na, Potassium = K, Iron = Fe, Gold = Au",
                "Atomic masses: H=1, C=12, N=14, O=16, Na=23, Cl=35.5"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Calculate molecular mass of H₂SO₄.",
                    answer = "2(1) + 1(32) + 4(16) = 2 + 32 + 64 = 98 u.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Valency cross karke likh do — koi chemical formula galat nahi hoga!"
        ),
        ChapterNote(
            id = "sci_4",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 4,
            title = "Structure of the Atom",
            subtitle = "Electron, Proton, Neutron, Bohr Model & Isotopes",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Atom chhota nahi, andar ek mini solar system hai! Center mein Nucleus (proton + neutron) aur bahar shells K, L, M, N mein ghoomte electrons.",
            sections = listOf(
                NoteSection(
                    heading = "1. Three Sub-atomic Particles",
                    points = listOf(
                        "Electron (e⁻): −1 charge | Discovered by J.J. Thomson",
                        "Proton (p⁺): +1 charge | Discovered by E. Goldstein",
                        "Neutron (n⁰): 0 charge | Discovered by James Chadwick"
                    )
                ),
                NoteSection(
                    heading = "2. Bohr's 2n² Shell Rule",
                    points = listOf(
                        "K-shell (n=1): max 2 electrons",
                        "L-shell (n=2): max 8 electrons",
                        "M-shell (n=3): max 18 electrons",
                        "Atomic No (Z) = Protons = Electrons (neutral atom)",
                        "Mass No (A) = Protons + Neutrons"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Isotopes: Same Atomic No (Z), different Mass No (A)",
                "Isobars: Same Mass No (A), different Atomic No (Z)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Write electronic configuration and valency of Chlorine (Z=17).",
                    answer = "Config: 2, 8, 7. It needs 1 electron to complete octet (8), so Valency = 1.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "PEN = Proton (+), Electron (−), Neutron (0). IsoTOPes = TOP (mass) alag, IsoBARs = Base (Z) alag!"
        ),
        ChapterNote(
            id = "sci_5",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 5,
            title = "The Fundamental Unit of Life (Cell)",
            subtitle = "Organelles, Osmosis & Plant vs Animal Cell",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Cell zindagi ki eent (brick) hai! Sabse zyada sawal Powerhouse (Mitochondria), Suicide Bag (Lysosome), Kitchen (Chloroplast) aur Plant vs Animal cell ke difference se aate hain.",
            sections = listOf(
                NoteSection(
                    heading = "1. Cell Organelles Ke Nicknames",
                    points = listOf(
                        "Mitochondria → Powerhouse of Cell (ATP energy banata hai)",
                        "Lysosome → Suicide Bag (digestive enzymes hote hain)",
                        "Ribosome → Protein Factory",
                        "Chloroplast → Kitchen of Plant Cell (Photosynthesis)",
                        "Nucleus → Brain / Control Center of Cell",
                        "Golgi Apparatus → Packaging & Dispatch Office"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Osmosis (3 Solutions)",
                    points = listOf(
                        "Hypotonic (zyada paani): Cell phool (swell) jayega!",
                        "Isotonic (barabar paani): No change.",
                        "Hypertonic (gaadha salt/sugar): Cell sikud (shrink) jayega!"
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Robert Hooke (1665) discovered dead cork cell",
                "Cell Wall only in Plants (made of Cellulose)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why is Mitochondria called the powerhouse of the cell?",
                    answer = "It releases energy needed for life activities in the form of ATP (Adenosine Triphosphate) molecules.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Hypo = OOO (cell MOTA/swell ho gaya!), Hyper = shrink ho gaya!"
        ),
        ChapterNote(
            id = "sci_6",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 6,
            title = "Tissues",
            subtitle = "Plant Tissues (Xylem/Phloem) & Animal Tissues",
            readMinutes = 6,
            importance = ImportanceLevel.HIGH,
            quickSummary = "Ek jaise cells milkar Tissue banate hain. Plant mein Xylem (paani) aur Phloem (khana) sabse important hain; Animal mein Neuron, Striated/Smooth/Cardiac muscles zaroori hain.",
            sections = listOf(
                NoteSection(
                    heading = "1. Plant Tissues",
                    points = listOf(
                        "Meristematic (dividing): Apical (height), Lateral (girth/motai), Intercalary (nodes).",
                        "Simple Permanent: Parenchyma (storage), Collenchyma (flexibility), Sclerenchyma (hardness — coconut husk).",
                        "Xylem = Water transport (Jal), Phloem = Food transport (Phal/Food)."
                    )
                ),
                NoteSection(
                    heading = "2. Animal Muscle Types",
                    points = listOf(
                        "Skeletal / Striated: Voluntary (apni marzi se — haath/pair).",
                        "Smooth / Unstriated: Involuntary (stomach, iris).",
                        "Cardiac: Sirf HEART mein — non-stop, involuntary, branched!"
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Blood is a connective tissue",
                "Ligament joins Bone-to-Bone | Tendon joins Muscle-to-Bone"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Write difference between Xylem and Phloem.",
                    answer = "Xylem carries water & minerals upward (mostly dead cells). Phloem carries food in both directions (mostly living cells).",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "XYlem = Jal (water), PHloem = PHal (food). B-L-B = Bone-Ligament-Bone!"
        ),
        ChapterNote(
            id = "sci_7",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 7,
            title = "Motion",
            subtitle = "Speed, Velocity, Graphs & 3 Equations of Motion",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Physics ka number-machine chapter! 3 Equations of Motion aur numericals solve karne ka seedha rule: jo diya hai (u, v, a, t, s) pehle likho, sahi equation chuno!",
            sections = listOf(
                NoteSection(
                    heading = "1. Distance vs Displacement",
                    points = listOf(
                        "Distance: Total rasta (scalar, kabhi 0 ya negative nahi).",
                        "Displacement: Start se End tak shortest seedhi line (vector, 0 ho sakta hai)."
                    )
                ),
                NoteSection(
                    heading = "2. Three Equations of Motion ★",
                    points = listOf(
                        "1st: v = u + at",
                        "2nd: s = ut + ½at²",
                        "3rd: v² − u² = 2as",
                        "Acceleration a = (v − u) / t  (unit: m/s²)",
                        "km/h → m/s: multiply by 5/18"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Start from rest → u = 0",
                "Comes to stop (brakes) → v = 0, a is negative"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "A bus starts from rest and reaches 10 m/s in 5 s. Find acceleration & distance.",
                    answer = "u=0, v=10, t=5. a = (10−0)/5 = 2 m/s². s = ut + ½at² = 0 + ½(2)(25) = 25 m.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Time nahi diya? Seedha 3rd equation (v²−u²=2as) lagao! Distance nahi diya? 1st (v=u+at)!"
        ),
        ChapterNote(
            id = "sci_8",
            subjectId = SubjectId.SCIENCE,
            chapterNumber = 8,
            title = "Force & Laws of Motion",
            subtitle = "Newton's 3 Laws, Inertia & Momentum",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Cricket ball catch karte waqt haath peeche kyun kheench te hain? Bus rukte hi aage kyun girte hain? Sab Newton ke 3 Laws ka khel hai!",
            sections = listOf(
                NoteSection(
                    heading = "1. Newton's 3 Laws (Real Life Examples)",
                    points = listOf(
                        "1st Law (Inertia): Rest wala rest mein, motion wala motion mein — bus brake example.",
                        "2nd Law (F = ma): Force = rate of change of momentum. Catch lete waqt haath peeche karna (time ↑ → force ↓).",
                        "3rd Law (Action = −Reaction): Har action ka equal & opposite reaction — gun recoil, rocket launch!"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Momentum p = m × v  (kg·m/s)",
                "Force F = m × a  (1 Newton = 1 kg·m/s²)",
                "Mass = Inertia ka naap"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why does a fielder pull his hands backward while catching a fast cricket ball?",
                    answer = "To increase the time taken to stop the ball. By Newton's 2nd law F = Δp/t, increasing time reduces force, preventing injury.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "1st = Aalas (Inertia), 2nd = F=ma (Cricket catch), 3rd = Badla (Action-Reaction)!"
        )
    )
}
