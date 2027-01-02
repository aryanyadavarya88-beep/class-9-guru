package com.example.data.content

import com.example.data.GrammarChapter
import com.example.data.GrammarExample
import com.example.data.GrammarRuleBlock
import com.example.data.MultiLangText

object EnglishGrammarPart2Data {

    val chapters: List<GrammarChapter> = listOf(
        GrammarChapter(
            id = "gr_sva",
            number = 5,
            title = "Subject-Verb Concord",
            subtitle = "Agreement Rules — Exam Editing Gold (12 Examples)",
            badge = "VVIP ★",
            intro = MultiLangText(
                hinglish = "Rule ekdum simple hai: Singular subject → Singular verb (is/was/has/goes), Plural subject → Plural verb (are/were/have/go). Error Editing mein 3–4 marks seedhe isi chapter se pakke hote hain!",
                hindi = "मुख्य नियम बिल्कुल सरल है: एकवचन कर्ता के साथ एकवचन क्रिया (is/was/has/V+s) और बहुवचन कर्ता के साथ बहुवचन क्रिया (are/were/have/V1)।",
                english = "A verb must agree with its subject in number and person. Singular subjects take singular verbs; plural subjects take plural verbs."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Each / Every / Neither / Either / Everyone",
                    formula = "Always SINGULAR verb (is / was / has / V+s)",
                    hinglish = "Chahe aage 'of the boys' plural dikhe — asli subject 'Each / One / Neither' hai, isliye verb hamesha SINGULAR!",
                    hindi = "Each, Every, Someone, Nobody, One of the... के साथ क्रिया हमेशा एकवचन होती है।",
                    english = "Indefinite pronouns like each, every, everyone, nobody, either, neither take singular verbs."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Either...or / Neither...nor",
                    formula = "Verb agrees with the NEAREST subject",
                    hinglish = "Verb ke sabse paas wala subject dekho! Agar woh singular hai toh singular verb, plural ho toh plural verb.",
                    hindi = "क्रिया अपने सबसे नज़दीक वाले कर्ता के अनुसार लगती है।",
                    english = "With correlative pairs (either...or, neither...nor), match the verb to the closest subject."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Along with / As well as / Together with",
                    formula = "Verb agrees with the FIRST subject",
                    hinglish = "'The teacher along with the students IS here.' — pehle subject (teacher) ko dekho, students ko ignore karo!",
                    hindi = "as well as / along with होने पर पहले कर्ता के अनुसार क्रिया लगाएं।",
                    english = "Phrases like 'along with', 'as well as', 'besides' do not make the subject plural—follow the first subject."
                )
            ),
            examples = listOf(
                GrammarExample("1. Each of the students has a notebook.", "'Each' singular hai → has.", "'Each' एकवचन है → has।", "Singular pronoun 'Each' governs 'has'."),
                GrammarExample("2. Everyone in the class knows the answer.", "'Everyone' hamesha singular → knows.", "'Everyone' हमेशा एकवचन → knows।", "'Everyone' takes singular verb."),
                GrammarExample("3. Neither Rahul nor his friends are coming.", "Nearest subject 'his friends' (plural) → are.", "नज़दीकी कर्ता 'friends' बहुवचन → are।", "Nearest-subject agreement."),
                GrammarExample("4. Either the girls or their coach is late.", "Nearest subject 'coach' (singular) → is.", "नज़दीकी कर्ता 'coach' एकवचन → is।", "Nearest subject is singular."),
                GrammarExample("5. The captain, along with his players, was praised.", "First subject 'captain' singular → was.", "पहला कर्ता 'captain' एकवचन → was।", "Follow the primary subject with 'along with'."),
                GrammarExample("6. Bread and butter is my favourite breakfast.", "Dono milkar EK dish banate hain → is!", "दोनों मिलकर एक ही नाश्ता हैं → is।", "Two nouns forming one single idea take singular verb."),
                GrammarExample("7. Mathematics is an easy subject now!", "Naam mein 's' hai par subject EK hai → is.", "विषय एक ही है → is।", "Subjects ending in -s (Physics, Maths) are singular."),
                GrammarExample("8. Ten kilometres is a long walk.", "Ek single distance/amount/time unit → is.", "एक निश्चित दूरी/मात्रा के रूप में एकवचन → is।", "Quantities of time, distance, or money take singular verbs."),
                GrammarExample("9. A pair of shoes is lying under the table.", "Asli subject 'A pair' (1 jodi) hai → is!", "'A pair' एकवचन है → is।", "Collective singular 'pair' takes singular verb."),
                GrammarExample("10. The news about the match is exciting.", "'News' hamesha singular uncountable hai → is.", "'News' हमेशा एकवचन होता है → is।", "'News' is grammatically singular."),
                GrammarExample("11. One of my best friends lives in Delhi.", "'One' subject hai → lives (singular).", "मुख्य कर्ता 'One' है → lives।", "'One of + plural noun' always takes singular verb."),
                GrammarExample("12. Slow and steady wins the race.", "Proverb (ek hi vichaar) → wins.", "एक कहावत/विचार → wins।", "Unified proverb takes singular verb.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'One of my friends live...' galat! Yahan 'friends' nahi, 'ONE' asli subject hai. Sahi: 'One of my friends LIVES...'",
                hindi = "❌ 'One of my friends live' गलत है। सही: 'One of my friends lives' (क्योंकि कर्ता One है)।",
                english = "❌ Don't match the verb to the plural noun inside 'of my friends'—match it to 'One'."
            ),
            memoryHack = MultiLangText(
                hinglish = "OR/NOR = PAAS wala subject dekho! | WITH/AS WELL AS = PEHLA subject dekho! | EACH/ONE/EVERY = SINGULAR pakka!",
                hindi = "OR/NOR = पास वाला | WITH/AS WELL AS = पहला | EACH/ONE = एकवचन।",
                english = "Near-rule for OR/NOR; First-rule for WITH/AS WELL AS; Singular-rule for EACH/EVERY/ONE."
            ),
            videoSearchQuery = "Subject Verb Concord Class 9 English Grammar Hindi"
        ),

        GrammarChapter(
            id = "gr_determiners",
            number = 6,
            title = "Determiners & Articles",
            subtitle = "A, An, The, Some, Any, Much, Many, Few, Little",
            badge = "HIGH",
            intro = MultiLangText(
                hinglish = "Determiners noun se PEHLE aakar batate hain ki woh cheez KITNI hai ya KAUN SI hai — jaise 'a book', 'the Taj Mahal', 'some water', 'many friends'. Gap filling ke liye yeh chapter jackpot hai!",
                hindi = "Determiners संज्ञा (noun) से पहले लगकर उसकी संख्या, मात्रा या निश्चितता बताते हैं — जैसे a, an, the, some, any, much, many, few, little।",
                english = "Determiners precede nouns to clarify identity, quantity, or possession (articles, demonstratives, possessives, quantifiers)."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Articles: A / An / The",
                    formula = "Consonant SOUND → a | Vowel SOUND (अ-औ) → an | Unique/Specific → the",
                    hinglish = "Letter nahi, SOUND dekho! 'an hour' (sound: आवर), 'a university' (sound: यू)!",
                    hindi = "अक्षर नहीं, ध्वनि (sound) देखें — an hour, an honest man, a university।",
                    english = "Choose 'a'/'an' strictly by sound, not spelling; use 'the' for unique or previously mentioned nouns."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Few vs A Few  |  Little vs A Little",
                    formula = "Countable → few | Uncountable → little | 'a' lagao = positive 'thoda hai!'",
                    hinglish = "few/little = lagbhag ZERO (negative). a few/a little = thoda hai (kaam chal jayega!). the few/the little = jo bhi bacha hai sab.",
                    hindi = "few (गिनने योग्य), little (न गिनने योग्य)। 'a' लगाने पर सकारात्मक अर्थ (कुछ मात्रा उपलब्ध)।",
                    english = "'Few/little' mean almost none; 'a few/a little' mean some; 'the few/the little' mean all that exists."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Some vs Any  |  Much vs Many",
                    formula = "Positive → some | Neg/Q → any | Uncountable → much | Countable → many",
                    hinglish = "Paani, doodh, waqt (gin nahi sakte) = much/little. Books, dost, seb (gin sakte) = many/few.",
                    hindi = "सकारात्मक में some, नकारात्मक/प्रश्न में any। न गिनने योग्य के लिए much, गिनने योग्य के लिए many।",
                    english = "Use 'some' in affirmative sentences and polite offers; 'any' in negatives/questions."
                )
            ),
            examples = listOf(
                GrammarExample("1. He is an honest officer.", "'honest' ki sound 'ऑ' (vowel) hai → an!", "'honest' का उच्चारण स्वर से होता है → an।", "Silent 'h' creates vowel sound."),
                GrammarExample("2. She studies at a university in Delhi.", "'university' ki sound 'य' (consonant) hai → a!", "'य' व्यंजन ध्वनि → a।", "Initial /j/ sound takes 'a'."),
                GrammarExample("3. The Ganga is a sacred river.", "Rivers, mountains, unique things → The.", "नदियों व विशिष्ट नामों से पहले The।", "Definite article before river names."),
                GrammarExample("4. I bought a book. The book is very interesting.", "Pehli baar 'a book', dubara baat hui toh 'The book'!", "दोबारा ज़िक्र होने पर 'The' लगता है।", "Use 'the' when a noun is mentioned again."),
                GrammarExample("5. There is some milk in the fridge.", "Positive sentence + uncountable → some.", "सकारात्मक वाक्य → some।", "Affirmative sentence takes 'some'."),
                GrammarExample("6. Do you have any questions?", "Question sentence → any.", "प्रश्नवाचक वाक्य → any।", "Interrogative sentence uses 'any'."),
                GrammarExample("7. How much water do you drink daily?", "Water gin nahi sakte → much.", "पानी अगणनीय है → much।", "Uncountable noun uses 'much'."),
                GrammarExample("8. How many students are absent today?", "Students gin sakte hain → many.", "छात्र गिने जा सकते हैं → many।", "Countable plural uses 'many'."),
                GrammarExample("9. A little knowledge is a dangerous thing.", "Thoda gyan (positive sense) → a little.", "थोड़ा ज्ञान → a little।", "'A little' conveys small positive amount."),
                GrammarExample("10. I have a few close friends in school.", "Gin sakte hain + kuch dost hain → a few.", "कुछ दोस्त हैं (सकारात्मक) → a few।", "Positive small count uses 'a few'."),
                GrammarExample("11. Few people know the real truth.", "Lagbhag koi nahi (negative sense) → few.", "लगभग कोई नहीं → few।", "'Few' conveys scarcity/almost none."),
                GrammarExample("12. Every child deserves love and education.", "Singular noun 'child' → Every.", "प्रत्येक बच्चे के लिए → Every।", "'Every' modifies a singular countable noun.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'He is a M.L.A.' galat! 'M' bolne mein 'एम' (vowel sound) aata hai → Sahi: 'an M.L.A.'!",
                hindi = "❌ 'a MLA' और 'an university' गलत हैं! हमेशा हिंदी ध्वनि से चेक करें: अ-औ = an, क-ज्ञ = a।",
                english = "❌ Always check pronunciation—'an MBA', 'an hour', 'a European', 'a one-rupee coin'."
            ),
            memoryHack = MultiLangText(
                hinglish = "Hindi Trick: Shabd bol ke dekho — agar pehli aawaaz 'अ से औ' ke beech aaye → AN, warna A!",
                hindi = "उच्चारण में पहली ध्वनि अ–औ हो तो AN, क–ज्ञ हो तो A।",
                english = "Sound beats spelling every time for a/an!"
            ),
            videoSearchQuery = "Determiners Class 9 English Grammar full chapter Hindi"
        ),

        GrammarChapter(
            id = "gr_prepositions",
            number = 7,
            title = "Prepositions & Conjunctions",
            subtitle = "In, On, At, Since, For, Between, Among (12 Examples)",
            badge = "SCORING",
            intro = MultiLangText(
                hinglish = "Prepositions time aur position jodte hain (in, on, at, under, between). Conjunctions do sentences ko jodte hain (and, but, because, although). Ek chhota shabd pura meaning crystal clear kar deta hai!",
                hindi = "Prepositions समय और स्थान का संबंध बताते हैं और Conjunctions दो शब्दों या वाक्यों को जोड़ते हैं।",
                english = "Prepositions show relationships of time, place, or direction; conjunctions join words, phrases, or clauses."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "IN / ON / AT (Time Pyramid)",
                    formula = "AT (exact clock time) < ON (day/date) < IN (month/year/season)",
                    hinglish = "Chhota exact time = at (at 7 a.m.), din/tareekh = on (on Monday), bada time = in (in 2026, in June).",
                    hindi = "सटीक समय के लिए at, दिन/तारीख के लिए on, महीने/साल के लिए in।",
                    english = "Triangle rule: AT for precise times, ON for days/dates, IN for months, years, and centuries."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Between vs Among | Beside vs Besides",
                    formula = "2 log → between | 3+ log → among | Paas → beside | Iske alawa → besides",
                    hinglish = "Do doston mein chocolate baanto = between. Poori class mein = among!",
                    hindi = "दो के लिए between, दो से अधिक के लिए among; पास में = beside, इसके अतिरिक्त = besides।",
                    english = "'Between' is used for two entities; 'among' for more than two."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Although...yet  |  No sooner...than",
                    formula = "Although → yet (kabhi 'but' nahi!) | Because → reason | So → result",
                    hinglish = "Exam trap: 'Although he is poor, but he is honest' GALAT hai! 'but' hata kar comma ya 'yet' lagao.",
                    hindi = "Although के साथ 'but' कभी नहीं लगता — हमेशा 'yet' या अल्पविराम लगाएं।",
                    english = "Never pair 'although' with 'but'; use 'yet' or a comma."
                )
            ),
            examples = listOf(
                GrammarExample("1. The train arrives at 6:30 a.m.", "Exact clock time → at.", "सटीक समय → at।", "Precise clock time uses 'at'."),
                GrammarExample("2. Our exam starts on Monday.", "Din ka naam → on.", "दिन/तारीख → on।", "Specific day uses 'on'."),
                GrammarExample("3. India became independent in 1947.", "Year (bada time) → in.", "वर्ष के लिए → in।", "Years take 'in'."),
                GrammarExample("4. The cat jumped into the well.", "Bahar se andar motion → into.", "गति के साथ अंदर → into।", "Movement inward takes 'into'."),
                GrammarExample("5. Share these sweets between Riya and Aman.", "Sirf 2 log → between.", "दो के बीच → between।", "Two people take 'between'."),
                GrammarExample("6. The teacher distributed books among the students.", "2 se zyada students → among.", "दो से अधिक → among।", "Group of three or more takes 'among'."),
                GrammarExample("7. Sit beside me on this bench.", "Bagal mein (next to) → beside.", "बगल में → beside।", "'Beside' means next to."),
                GrammarExample("8. Besides Hindi, she speaks English and French.", "Iske alawa (in addition) → besides.", "इसके अतिरिक्त → besides।", "'Besides' means in addition to."),
                GrammarExample("9. He has been playing cricket since morning.", "Fixed point (morning) → since.", "निश्चित समय → since।", "Point of time takes 'since'."),
                GrammarExample("10. We waited for two hours.", "Duration (2 hours) → for.", "अवधि → for।", "Duration of time takes 'for'."),
                GrammarExample("11. Although he worked hard, he missed the bus.", "Contrast, bina 'but' lagaye!", "विरोधाभास — 'but' का प्रयोग नहीं।", "Subordinating conjunction 'although'."),
                GrammarExample("12. She stayed home because it was raining heavily.", "Reason batane ke liye → because.", "कारण दर्शाने के लिए → because।", "Conjunction of reason.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'I am good in Maths' galat hai! Sahi preposition hai: 'good AT Maths', 'fond OF music', 'afraid OF dogs'!",
                hindi = "❌ 'good in Maths' गलत है। सही: 'good AT Maths'।",
                english = "❌ Watch fixed prepositions: good at, interested in, afraid of, proud of, depend on."
            ),
            memoryHack = MultiLangText(
                hinglish = "AT (Point) → ON (Surface/Day) → IN (Box/Month/Year)!",
                hindi = "AT (सटीक बिंदु) → ON (सतह/दिन) → IN (महीना/वर्ष/अंदर)।",
                english = "Zoom out: AT (spot/time) → ON (surface/day) → IN (space/month/year)."
            ),
            videoSearchQuery = "Prepositions and Conjunctions Class 9 Grammar Hindi Dear Sir"
        ),

        GrammarChapter(
            id = "gr_clauses",
            number = 8,
            title = "Clauses & Error Editing Practice",
            subtitle = "Who/Which/Whose/Where + 12 Exam Corrections",
            badge = "EXAM GOLD",
            intro = MultiLangText(
                hinglish = "Clause ek aisa group of words hai jisme apna Subject aur Verb hota hai! Class 9th ke exam mein Gap Filling aur Error Correction questions isi se sabse zyada aate hain. Neeche 12 real exam corrections diye hain — har ek dhyan se padho!",
                hindi = "उपवाक्य (Clause) शब्दों का वह समूह है जिसमें अपना कर्ता और क्रिया होती है। परीक्षा के Gap Filling और Error Editing प्रश्नों में यह अध्याय बहुत उपयोगी है।",
                english = "A clause contains a subject and a finite verb. Relative clauses (who, which, whose, where) and error editing frequently appear in Class 9 grammar sections."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Relative Pronouns (Who / Which / Whose / Where)",
                    formula = "Person → who | Thing/Animal → which | Possession → whose | Place → where",
                    hinglish = "Insaan ke liye 'who', cheez ke liye 'which', kiska/jiska ke liye 'whose', jagah ke liye 'where'.",
                    hindi = "व्यक्ति=who, वस्तु/जानवर=which, संबंध/स्वामित्व=whose, स्थान=where।",
                    english = "Match relative words precisely to antecedent nouns: person, object, ownership, or location."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Top 3 Error Editing Traps",
                    formula = "1. did + V1 (not V2!) | 2. doesn't + V1 (no s/es!) | 3. more + better ❌",
                    hinglish = "Double comparative ('more taller') aur 'did went' sabse zyada aane wali galtiyan hain — turant pakad lo!",
                    hindi = "did के साथ हमेशा V1, doesn't के साथ V1, और 'more better' जैसी दोहरी तुलना से बचें।",
                    english = "Watch for double past ('did went'), double comparatives ('more better'), and mismatched prepositions."
                )
            ),
            examples = listOf(
                GrammarExample("1. The boy who won the race is my brother.", "Insaan (boy) ke liye relative clause → who.", "व्यक्ति के लिए → who।", "Relative clause identifying a person."),
                GrammarExample("2. This is the book which I lost yesterday.", "Cheez (book) → which.", "वस्तु के लिए → which।", "Relative clause modifying a thing."),
                GrammarExample("3. I met a girl whose father is a pilot.", "Possession (jiske papa) → whose.", "स्वामित्व बताने के लिए → whose।", "Possessive relative pronoun."),
                GrammarExample("4. That is the park where we play football.", "Jagah (park) → where.", "स्थान के लिए → where।", "Relative adverb of place."),
                GrammarExample("5. Error: He did not went. → Correct: He did not go.", "'did' ke baad hamesha V1 (go) aata hai!", "'did' के साथ V1 लगता है।", "Auxiliary 'did' takes base verb."),
                GrammarExample("6. Error: She don't like tea. → Correct: She doesn't like tea.", "Singular 'She' ke saath doesn't!", "एकवचन 'She' के साथ doesn't।", "Subject-verb agreement in negative."),
                GrammarExample("7. Error: He is more taller than me. → Correct: He is taller than me.", "Double comparative mana hai!", "दोहरी तुलना गलत है।", "Remove redundant 'more'."),
                GrammarExample("8. Error: One of the boy is absent. → Correct: One of the boys is absent.", "'One of the' ke baad hamesha PLURAL noun!", "'One of the' के बाद बहुवचन संज्ञा।", "Plural noun follows 'one of the'."),
                GrammarExample("9. Error: I prefer tea than coffee. → Correct: I prefer tea to coffee.", "'prefer' ke saath hamesha 'to' lagta hai!", "'prefer' के साथ 'to' लगता है।", "Fixed collocation 'prefer X to Y'."),
                GrammarExample("10. Error: She returned back yesterday. → Correct: She returned yesterday.", "'return' mein 'back' chhupa hota hai!", "'returned' के साथ 'back' अनावश्यक है।", "Avoid tautology 'return back'."),
                GrammarExample("11. Error: Everyone have done their work. → Correct: Everyone has done his/her work.", "'Everyone' singular → has.", "'Everyone' एकवचन है → has।", "Singular verb with indefinite pronoun."),
                GrammarExample("12. Error: He is senior than me. → Correct: He is senior to me.", "senior/junior/superior ke saath 'to' aata hai!", "senior/junior के साथ 'to' लगता है।", "Latin comparatives take 'to', not 'than'.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'senior than', 'prefer than', 'did went', 'more better', 'return back' — ye 5 classic exam traps yaad rakhna, pakka 100% score hoga!",
                hindi = "❌ senior than, prefer than, did went, more better, return back — ये 5 सबसे सामान्य परीक्षा जाल हैं।",
                english = "❌ Check every editing passage for: did+V2, double comparatives, wrong preposition after senior/prefer, and redundancy."
            ),
            memoryHack = MultiLangText(
                hinglish = "Editing Check-List: 1) Tense check → 2) Subject-Verb → 3) Preposition → 4) Article (a/an/the)!",
                hindi = "जाँच क्रम: 1) काल → 2) कर्ता-क्रिया → 3) Preposition → 4) Article।",
                english = "4-Pass Editing Scan: Tense → Concord → Preposition → Determiner."
            ),
            videoSearchQuery = "Error Editing and Gap Filling Class 9 English Grammar Hindi"
        )
    )

    val allChapters: List<GrammarChapter> =
        EnglishGrammarPart1Data.chapters + chapters
}
