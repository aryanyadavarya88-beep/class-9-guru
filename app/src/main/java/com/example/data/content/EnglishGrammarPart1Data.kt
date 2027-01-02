package com.example.data.content

import com.example.data.GrammarChapter
import com.example.data.GrammarExample
import com.example.data.GrammarRuleBlock
import com.example.data.MultiLangText

object EnglishGrammarPart1Data {

    val chapters: List<GrammarChapter> = listOf(
        GrammarChapter(
            id = "gr_tenses",
            number = 1,
            title = "Tenses (All 12 Complete)",
            subtitle = "Present, Past & Future — 12 Examples + Charts",
            badge = "VVIP ★",
            intro = MultiLangText(
                hinglish = "Tense batata hai ki koi kaam KAB hua (Present, Past, Future) aur KITNA hua (Simple, Continuous, Perfect, Perfect Continuous). Bas verb ka sahi form (V1/V2/V3/V-ing) aur helping verb pakad lo — poora sentence apne aap sahi ban jayega!",
                hindi = "काल (Tense) यह बताता है कि कोई कार्य कब हुआ (वर्तमान, भूत, भविष्य) और कितना पूरा हुआ। केवल सही सहायक क्रिया (helping verb) और क्रिया का रूप (V1, V2, V3, V-ing) याद कर लें तो हर वाक्य बिल्कुल सही बनेगा।",
                english = "Tense expresses the time of an action (Present, Past, Future) and its state of completion (Simple, Continuous, Perfect, Perfect Continuous). Mastering helping verbs and verb forms (V1/V2/V3/V-ing) guarantees accuracy in exams."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "1. Present Simple (Daily Habit / Truth)",
                    formula = "S + V1(s/es) + O  |  Neg: do/does + not + V1",
                    hinglish = "He/She/It/singular ke saath verb mein s ya es lagta hai. Daily routine aur universal truth hamesha isi mein likhe jate hain.",
                    hindi = "एकवचन कर्ता (He/She/It) के साथ क्रिया में s/es लगता है। रोज़ की आदत और सार्वभौमिक सत्य इसी काल में लिखे जाते हैं।",
                    english = "Use base verb (V1) with plural subjects and V1+s/es with third-person singular subjects for habits and universal truths."
                ),
                GrammarRuleBlock(
                    ruleTitle = "2. Present Continuous (Abhi Chal Raha Hai)",
                    formula = "S + is/am/are + V1-ing + O",
                    hinglish = "Jo kaam abhi is waqt ho raha ho (now, at present, look!). I→am, He/She→is, You/We/They→are.",
                    hindi = "जो कार्य अभी बोलते समय चल रहा हो, उसमें is/am/are + V-ing का प्रयोग होता है।",
                    english = "Indicates an ongoing action happening at the moment of speaking or around the present time."
                ),
                GrammarRuleBlock(
                    ruleTitle = "3. Present Perfect (Abhi-Abhi Khatam)",
                    formula = "S + has/have + V3 + O",
                    hinglish = "Kaam khatam ho chuka hai par asar abhi bhi hai. Signal words: just, already, yet, ever, never.",
                    hindi = "कार्य अभी-अभी पूरा हुआ हो लेकिन उसका प्रभाव वर्तमान में बना रहे।",
                    english = "Describes completed actions with present relevance; commonly used with just, already, yet, since, for."
                ),
                GrammarRuleBlock(
                    ruleTitle = "4. Past Simple vs Past Continuous",
                    formula = "Simple: S + V2  |  Cont: S + was/were + V-ing",
                    hinglish = "Kal ki seedhi khatam baat → V2 (went, saw, played). Us waqt chal raha tha → was/were + V-ing.",
                    hindi = "भूतकाल की पूर्ण घटना के लिए V2 और किसी समय चल रहे कार्य के लिए was/were + V-ing लगता है।",
                    english = "Use V2 for finished past events with definite time (yesterday, ago, in 2020); use was/were + V-ing for ongoing past actions."
                ),
                GrammarRuleBlock(
                    ruleTitle = "5. Past Perfect (Do Purane Kaam Mein Pehle Wala)",
                    formula = "S + had + V3 + O",
                    hinglish = "Jab past mein 2 kaam hon — jo PEHLE hua usme 'had + V3', jo baad mein hua usme 'V2'!",
                    hindi = "भूतकाल के दो कार्यों में जो कार्य पहले पूरा हुआ उसमें had + V3 और बाद वाले में V2 लगता है।",
                    english = "Shows the earlier of two past actions (e.g., The train had left before we reached the station)."
                ),
                GrammarRuleBlock(
                    ruleTitle = "6. Future Forms (Simple, Cont, Perfect)",
                    formula = "will/shall + V1  |  will be + V-ing  |  will have + V3",
                    hinglish = "Simple: aane wala kaam. Continuous: us time chal raha hoga. Perfect: us time tak khatam ho chuka hoga.",
                    hindi = "भविष्य के सामान्य कार्य के लिए will + V1, जारी कार्य के लिए will be + V-ing, और पूर्ण कार्य के लिए will have + V3।",
                    english = "Use will+V1 for future facts/decisions, will be+V-ing for actions in progress at a future time, and will have+V3 for actions completed before a future deadline."
                )
            ),
            examples = listOf(
                GrammarExample(
                    "1. She reads the newspaper every morning.",
                    "Daily habit + singular 'She' → 'reads' (V1 + s).",
                    "रोज़ की आदत + एकवचन कर्ता 'She' → reads।",
                    "Present Simple for habitual action with singular subject."
                ),
                GrammarExample(
                    "2. The Sun rises in the east.",
                    "Universal truth hamesha Present Simple mein hota hai.",
                    "सार्वभौमिक सत्य हमेशा Present Simple में लिखा जाता है।",
                    "Universal fact always takes Simple Present tense."
                ),
                GrammarExample(
                    "3. Look! It is raining outside right now.",
                    "'Look!' aur 'right now' → Present Continuous (is raining).",
                    "अभी चल रही क्रिया → is + V-ing (is raining)।",
                    "Immediate ongoing action signalled by 'Look!' and 'right now'."
                ),
                GrammarExample(
                    "4. I have already finished my homework.",
                    "'already' + I → have + V3 (finished).",
                    "'already' के साथ Present Perfect: have + V3।",
                    "Present Perfect showing completion before now."
                ),
                GrammarExample(
                    "5. She has been studying since 6 a.m.",
                    "Fixed starting time (6 a.m.) → 'since' + has been + V-ing.",
                    "निश्चित समय (6 a.m.) के लिए 'since' + has been studying।",
                    "Present Perfect Continuous with 'since' for point of time."
                ),
                GrammarExample(
                    "6. We have lived here for ten years.",
                    "Duration (10 years) → 'for' + have lived.",
                    "अवधि (10 वर्ष) के लिए 'for' का प्रयोग।",
                    "Present Perfect using 'for' to express duration."
                ),
                GrammarExample(
                    "7. Rohan bought a new bicycle yesterday.",
                    "'yesterday' dikh raha hai → seedha V2 (bought).",
                    "'yesterday' के कारण भूतकाल का दूसरा रूप (bought)।",
                    "Simple Past with definite past time adverb 'yesterday'."
                ),
                GrammarExample(
                    "8. While I was cooking, the phone rang.",
                    "Lamba chalta kaam = was cooking; beech mein hua chhota = rang (V2).",
                    "चलते हुए कार्य में 'was cooking' और अचानक घटी क्रिया में 'rang'।",
                    "Interrupted past action pairs Past Continuous with Past Simple."
                ),
                GrammarExample(
                    "9. The patient had died before the doctor arrived.",
                    "Pehle patient mara (had died), baad mein doctor aaya (arrived).",
                    "पहले पूरा हुआ कार्य: had died; बाद वाला कार्य: arrived।",
                    "Past Perfect marks the earlier action before Simple Past."
                ),
                GrammarExample(
                    "10. I will visit my grandmother tomorrow.",
                    "'tomorrow' → Simple Future (will + V1 = will visit).",
                    "'tomorrow' के साथ Simple Future: will + V1।",
                    "Simple Future expressing a planned action tomorrow."
                ),
                GrammarExample(
                    "11. At 8 p.m. tonight, we will be watching the match.",
                    "Future ke specific time pe chalta kaam → will be + V-ing.",
                    "भविष्य के निश्चित समय पर चल रही क्रिया → will be watching।",
                    "Future Continuous for an ongoing action at a future point."
                ),
                GrammarExample(
                    "12. By next Monday, she will have submitted the project.",
                    "'By + future time' → Future Perfect (will have + V3).",
                    "'By next Monday' देखकर will have + V3 (submitted) लगाएं।",
                    "Future Perfect denotes completion before a stated future deadline."
                )
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'I am knowing him.' galat hai! Know, love, like, want, believe jaise stative verbs mein '-ing' nahi lagta. Sahi: 'I know him.'",
                hindi = "❌ 'I am knowing him.' गलत है! know, like, want, believe जैसी क्रियाओं में सामान्यतः -ing नहीं लगता। सही: 'I know him.'",
                english = "❌ Avoid '-ing' with stative verbs (know, believe, own, hate). Say 'I know the answer', never 'I am knowing the answer'."
            ),
            memoryHack = MultiLangText(
                hinglish = "Signal Words Pakdo: Yesterday/Ago = V2 | Already/Just/Yet = has/have+V3 | Since = fix point, For = duration | By+time = will have+V3!",
                hindi = "पहचान शब्द याद रखें: Yesterday=V2 | Already/Just=has/have+V3 | Since=निश्चित समय, For=अवधि | Look/Now=is/am/are+V-ing।",
                english = "Anchor tenses to clues: 'ago/yesterday' → V2; 'just/already/ever' → has/have+V3; 'since' → point, 'for' → length."
            ),
            videoSearchQuery = "Class 9 English Grammar Tenses full chapter Dear Sir Magnet Brains"
        ),

        GrammarChapter(
            id = "gr_modals",
            number = 2,
            title = "Modals (Complete Guide)",
            subtitle = "Can, Could, May, Might, Must, Should, Ought To",
            badge = "VVIP ★",
            intro = MultiLangText(
                hinglish = "Modals special helping verbs hain jo mood/bhav dikhate hain — ability (taqat), permission (ijazat), advice (salah), ya obligation (majboori). Golden Rule: Modal ke baad hamesha seedhi V1 aati hai (kabhi 'to' ya 's/es' nahi lagta)!",
                hindi = "Modals वे विशेष सहायक क्रियाएं हैं जो क्षमता, अनुमति, सलाह, संभावना या कर्तव्य दर्शाती हैं। मुख्य नियम: Modal के तुरंत बाद हमेशा क्रिया का पहला रूप (V1) लगता है।",
                english = "Modal auxiliaries express ability, permission, possibility, obligation, advice, or necessity. They never change with subject number and are always followed by the bare infinitive (V1)."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Can vs Could",
                    formula = "Present ability/informal permission → Can | Past/Polite → Could",
                    hinglish = "Can = abhi ki taqat ya doston se permission. Could = pehle ki taqat ya bahut polite request.",
                    hindi = "Can वर्तमान क्षमता के लिए और Could भूतकाल की क्षमता या विनम्र अनुरोध के लिए।",
                    english = "'Can' shows present ability/informal request; 'could' shows past ability or polite request."
                ),
                GrammarRuleBlock(
                    ruleTitle = "May vs Might",
                    formula = "Formal permission/Good chance → May | Weak chance → Might",
                    hinglish = "Teacher se 'May I come in?' bolte hain. Baarish ka 50% chance = may, 20% weak chance = might.",
                    hindi = "औपचारिक अनुमति व अच्छी संभावना के लिए May; कम संभावना के लिए Might।",
                    english = "'May' expresses formal permission, wishes, and moderate possibility; 'might' indicates remote possibility."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Must vs Should vs Ought To",
                    formula = "Rule/Compulsion → Must | Advice → Should | Moral duty → Ought to",
                    hinglish = "Traffic rule/law = MUST. Dost ko normal salah = SHOULD. Elders ki respect (moral duty) = OUGHT TO.",
                    hindi = "अनिवार्य नियम के लिए Must, सलाह के लिए Should और नैतिक कर्तव्य के लिए Ought to।",
                    english = "'Must' denotes strong obligation; 'should' gives advice; 'ought to' highlights moral responsibility."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Would, Need Not & Dare",
                    formula = "Polite offer → Would | No necessity → Needn't | Courage → Dare",
                    hinglish = "Kisi ko chai poochhni ho → 'Would you like tea?' Zaroorat nahi ho → 'You needn't worry.'",
                    hindi = "विनम्र प्रस्ताव के लिए Would और अनावश्यकता दर्शाने के लिए Needn't।",
                    english = "'Would' conveys polite offers/preferences; 'need not' indicates lack of necessity; 'dare' shows courage."
                )
            ),
            examples = listOf(
                GrammarExample("1. I can swim across the river easily.", "Present physical ability → can.", "वर्तमान शारीरिक क्षमता → can।", "Present ability."),
                GrammarExample("2. When I was five, I could run very fast.", "Bachpan (past) ki ability → could.", "बचपन की क्षमता (भूतकाल) → could।", "Past ability."),
                GrammarExample("3. Could you please lend me your pen?", "Bahut polite request → could.", "अत्यधिक विनम्र अनुरोध → could।", "Polite request."),
                GrammarExample("4. May I come in, Sir?", "Teacher se formal permission → May.", "शिक्षक से औपचारिक अनुमति → May।", "Formal permission."),
                GrammarExample("5. May God bless you with success!", "Dua / wish ke liye hamesha May.", "आशीर्वाद व शुभकामना के लिए May।", "Expressing a wish."),
                GrammarExample("6. Look at those dark clouds; it may rain.", "Strong visual clue (kaale baadal) → may.", "काले बादल (अच्छी संभावना) → may।", "Strong present possibility."),
                GrammarExample("7. She might join us later, though she is busy.", "Kam chance (busy hai) → might.", "कम संभावना → might।", "Weak/remote possibility."),
                GrammarExample("8. You must wear a helmet while riding.", "Kanoon / compulsory safety rule → must.", "कानून और अनिवार्य सुरक्षा → must।", "Strong legal obligation."),
                GrammarExample("9. You must not touch live electric wires.", "Sakht manaahi (prohibition) → must not.", "कड़ा निषेध → must not।", "Strict prohibition."),
                GrammarExample("10. You should drink plenty of water daily.", "Acchi health advice → should.", "स्वास्थ्य सलाह → should।", "Friendly recommendation."),
                GrammarExample("11. We ought to respect our parents and teachers.", "Naitik kartavya (moral duty) → ought to.", "नैतिक कर्तव्य → ought to।", "Moral obligation."),
                GrammarExample("12. Would you like a cup of hot tea?", "Polite offer → Would.", "विनम्र प्रस्ताव → Would।", "Polite invitation/offer.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'He musts go' ya 'She can to sing' BILKUL GALAT! Modal ke saath 's' aur 'to' (sirf ought/used ko chhodkar) kabhi nahi lagta.",
                hindi = "❌ 'She can to sing' या 'He musts go' गलत है। Modal के बाद सीधे V1 आता है।",
                english = "❌ Never add '-s' or 'to' after standard modals (write 'She can sing', not 'She can to sing')."
            ),
            memoryHack = MultiLangText(
                hinglish = "Rule = MUST | Salah = SHOULD | Moral = OUGHT TO | Polite = COULD/WOULD | Formal = MAY!",
                hindi = "नियम=Must | सलाह=Should | नैतिक=Ought to | विनम्र=Could/Would | आज्ञा=May।",
                english = "Think strength scale: MUST (100% duty) > OUGHT TO (moral) > SHOULD (advice) > MAY (50%) > MIGHT (20%)."
            ),
            videoSearchQuery = "Class 9 English Grammar Modals full explanation Hindi Dear Sir"
        ),

        GrammarChapter(
            id = "gr_voice",
            number = 3,
            title = "Active & Passive Voice",
            subtitle = "Subject-Object Swap + Be + V3 Rule (12 Examples)",
            badge = "HIGH",
            intro = MultiLangText(
                hinglish = "Active mein DOER (kaam karne wala) hero hota hai: 'Ram eats mango.' Passive mein RECEIVER (jispe kaam hua) hero ban jata hai: 'Mango is eaten by Ram.' Ek hi golden formula hai: Object + helping verb (be) + V3 + by + Subject!",
                hindi = "Active Voice में कर्ता (doer) प्रमुख होता है और Passive Voice में कर्म (object) प्रमुख बन जाता है। मुख्य सूत्र: Object + be का सही रूप + V3 + by + Subject।",
                english = "Active voice emphasizes the doer of the action; Passive voice emphasizes the receiver. Golden pattern: Object + appropriate 'be' form + Past Participle (V3) + by + Agent."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Universal Verb Conversion Chart",
                    formula = "V1 → is/am/are + V3 | V2 → was/were + V3 | V-ing → being + V3",
                    hinglish = "Perfect (has/have/had + V3) → been + V3. Modals (can/will/must) → modal + be + V3.",
                    hindi = "has/have/had के साथ been + V3 और Modals (will/can/must) के साथ be + V3 लगता है।",
                    english = "Continuous adds 'being + V3'; Perfect adds 'been + V3'; Modals take 'modal + be + V3'."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Pronoun Swap Rule",
                    formula = "I→me | We→us | He→him | She→her | They→them | Who→By whom",
                    hinglish = "Subject se object banate waqt pronoun zaroor badalna! (e.g. 'She' → 'by her').",
                    hindi = "कर्ता को कर्म स्थान पर ले जाते समय सर्वनाम अवश्य बदलें (I→me, He→him)।",
                    english = "Always convert subject pronouns to object pronouns after 'by'."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Imperative Orders (Let Rule)",
                    formula = "Open the door → Let the door be opened.",
                    hinglish = "Order wale sentence mein 'Let + Object + be + V3' lagao; 'Please' ho toh 'You are requested to...'.",
                    hindi = "आदेशात्मक वाक्यों में 'Let + Object + be + V3' और 'Please' वाले वाक्यों में 'You are requested to...' लगाएं।",
                    english = "Commands become 'Let + object + be + V3'; polite requests become 'You are requested to + V1'."
                )
            ),
            examples = listOf(
                GrammarExample("1. Active: He writes a letter. → Passive: A letter is written by him.", "Present Simple (writes) → is + V3 (written).", "writes → is written by him।", "Simple Present passive uses is/am/are + V3."),
                GrammarExample("2. Active: She plays hockey. → Passive: Hockey is played by her.", "She → her, singular Hockey → is played.", "plays → is played।", "Pronoun 'she' becomes 'her'."),
                GrammarExample("3. Active: They are painting the wall. → Passive: The wall is being painted by them.", "Continuous mein 'being' add hota hai!", "are painting → is being painted।", "Present Continuous passive adds 'being'."),
                GrammarExample("4. Active: I have finished the work. → Passive: The work has been finished by me.", "Perfect mein 'been' add hota hai!", "have finished → has been finished।", "Present Perfect passive adds 'been'."),
                GrammarExample("5. Active: Ravi broke the glass. → Passive: The glass was broken by Ravi.", "Past Simple (broke) → was + V3 (broken).", "broke (V2) → was broken।", "Simple Past passive uses was/were + V3."),
                GrammarExample("6. Active: The chef was cooking rice. → Passive: Rice was being cooked by the chef.", "Past Cont → was being + V3.", "was cooking → was being cooked।", "Past Continuous passive keeps 'being'."),
                GrammarExample("7. Active: She had solved the sum. → Passive: The sum had been solved by her.", "Past Perfect → had been + V3.", "had solved → had been solved।", "Past Perfect passive inserts 'been'."),
                GrammarExample("8. Active: We will win the match. → Passive: The match will be won by us.", "will → will be + V3 (won).", "will win → will be won।", "Future Simple passive uses will be + V3."),
                GrammarExample("9. Active: You must obey the rules. → Passive: The rules must be obeyed by you.", "Modal + be + V3.", "must obey → must be obeyed।", "Modal passive uses modal + be + V3."),
                GrammarExample("10. Active: Close the window. → Passive: Let the window be closed.", "Order → Let + object + be + V3.", "आदेश → Let the window be closed।", "Imperative command using Let-structure."),
                GrammarExample("11. Active: Please help the poor. → Passive: You are requested to help the poor.", "'Please' hata ke 'You are requested to'.", "'Please' की जगह You are requested to।", "Polite request transformation."),
                GrammarExample("12. Active: Who wrote this poem? → Passive: By whom was this poem written?", "'Who' hamesha 'By whom' banta hai!", "Who → By whom + helping verb + object + V3।", "Interrogative 'Who' shifts to 'By whom'.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ Tense kabhi mat badlo! Voice change mein tense SAME rehta hai — sirf 'be/being/been + V3' judta hai. (V3 lagana kabhi mat bhoolna!)",
                hindi = "❌ Voice बदलते समय काल (Tense) कभी न बदलें! हमेशा क्रिया का तीसरा रूप (V3) ही प्रयोग करें।",
                english = "❌ Never change tense in voice conversion—only insert the matching 'be/being/been' form and keep V3."
            ),
            memoryHack = MultiLangText(
                hinglish = "Passive = 'V3 Pakka!' Continuous dikhe = BEING, Perfect dikhe = BEEN, Modal dikhe = BE!",
                hindi = "Continuous में BEING, Perfect में BEEN, Modal में BE और हमेशा V3!",
                english = "3B Trick: Continuous → BEING, Perfect → BEEN, Modal/Future → BE (+ V3 always)."
            ),
            videoSearchQuery = "Active and Passive Voice full rules Class 9 Hindi Dear Sir"
        ),

        GrammarChapter(
            id = "gr_speech",
            number = 4,
            title = "Direct & Indirect Speech",
            subtitle = "Reported Speech — Backshift, Questions & Commands",
            badge = "VVIP ★",
            intro = MultiLangText(
                hinglish = "Direct speech mein kisi ke exact words quotes (\"...\") ke andar hote hain. Indirect (Reported) speech mein quotes hata kar apni bhasha mein teesre bande ko batate hain — aur agar bahar 'said' (past) ho toh andar sab kuch ek kadam PAST mein chala jata hai!",
                hindi = "Direct Speech में वक्ता के शब्द हूबहू उद्धरण चिह्न (\"...\") में होते हैं। Indirect Speech में उन्हें अपने शब्दों में बदलकर कहा जाता है और मुख्य क्रिया past ('said') होने पर अंदर का tense एक कदम भूतकाल में जाता है।",
                english = "Direct speech quotes the exact words spoken; Indirect speech reports the message without quotation marks, typically backshifting tense and adjusting pronouns and time words when the reporting verb is past."
            ),
            rules = listOf(
                GrammarRuleBlock(
                    ruleTitle = "Tense Backshift Chart (Jab 'said' ho)",
                    formula = "is/am/are → was/were | V1 → V2 | V2 → had+V3 | will → would | can → could",
                    hinglish = "has/have → had | may → might. Note: Universal truth (Earth moves round the sun) kabhi CHANGE nahi hota!",
                    hindi = "has/have → had और may → might। सार्वभौमिक सत्य का काल नहीं बदलता।",
                    english = "Backshift one step into the past; exception: universal truths and habitual facts remain in Simple Present."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Time & Place Word Changes",
                    formula = "today→that day | tomorrow→the next day | yesterday→the previous day",
                    hinglish = "now→then | here→there | this→that | these→those | ago→before | tonight→that night.",
                    hindi = "now→then, here→there, this→that, tonight→that night हो जाते हैं।",
                    english = "Adjust nearness words to distance words when reporting from a later time/place."
                ),
                GrammarRuleBlock(
                    ruleTitle = "Questions & Commands",
                    formula = "Yes/No Q → asked + if/whether | Wh-Q → asked + Wh-word | Order → ordered to",
                    hinglish = "Question mark (?) hatakar simple statement order (S + V) likho! 'said to' → 'told' (statements) ya 'asked' (questions).",
                    hindi = "प्रश्नवाचक वाक्य में 'asked' और यदि/क्या प्रश्न हो तो 'if/whether' लगाकर साधारण वाक्य बनाएं।",
                    english = "Convert questions to statement word order (subject before verb) and remove the question mark."
                )
            ),
            examples = listOf(
                GrammarExample("1. He said, \"I am busy now.\" → He said that he was busy then.", "I→he, am→was, now→then.", "am→was और now→then।", "Basic statement backshift."),
                GrammarExample("2. Riya said to me, \"You look happy.\" → Riya told me that I looked happy.", "'said to' → 'told', look→looked.", "'said to' को 'told' में बदला।", "Reporting verb with object changes to 'told'."),
                GrammarExample("3. They said, \"We have won the game.\" → They said that they had won the game.", "have won → had won.", "have won → had won।", "Present Perfect shifts to Past Perfect."),
                GrammarExample("4. Rohan said, \"I bought a car yesterday.\" → Rohan said that he had bought a car the previous day.", "V2 (bought) → had bought; yesterday → the previous day.", "V2 → had + V3 और yesterday → the previous day।", "Past Simple shifts to Past Perfect."),
                GrammarExample("5. She said, \"I will call you tomorrow.\" → She said that she would call me the next day.", "will→would, tomorrow→the next day.", "will→would, tomorrow→the next day।", "Future modal backshifts to 'would'."),
                GrammarExample("6. Teacher said, \"The Earth revolves around the Sun.\"", "→ Teacher said that the Earth revolves around the Sun. (No change!)", "सार्वभौमिक सत्य — कोई बदलाव नहीं!", "Universal truth stays in Simple Present."),
                GrammarExample("7. He says, \"I am fine.\" → He says that he is fine.", "Bahar 'says' (Present) hai → tense change NAHI hoga!", "बाहर 'says' है, इसलिए अंदर का tense नहीं बदलेगा।", "Present reporting verb requires no tense backshift."),
                GrammarExample("8. She asked me, \"Do you like coffee?\" → She asked me if I liked coffee.", "Yes/No question → 'if' + statement order!", "हाँ/ना प्रश्न में 'if' लगाकर सीधा वाक्य।", "Yes/No question uses 'if' or 'whether'."),
                GrammarExample("9. He asked her, \"Where do you live?\" → He asked her where she lived.", "Wh-word 'where' same rehta hai, 'do' hat jata hai.", "Wh-शब्द वही रहता है और प्रश्न चिह्न हटता है।", "Wh-question retains the Wh-word in statement order."),
                GrammarExample("10. Father said to me, \"Open the gate.\" → Father ordered me to open the gate.", "Order → ordered + to + V1.", "आदेश → ordered me to open।", "Imperative command uses 'to + V1'."),
                GrammarExample("11. She said to him, \"Please wait here.\" → She requested him to wait there.", "Please → requested, here → there.", "Please → requested, here → there।", "Polite request removes 'please'."),
                GrammarExample("12. Mother said, \"Don't waste time.\" → Mother advised me not to waste time.", "Negative command → NOT TO + V1!", "मना करने पर 'not to + V1' लगाएं।", "Negative imperative uses 'not to + V1'.")
            ),
            commonMistake = MultiLangText(
                hinglish = "❌ 'He told that...' galat hai! 'told' ke baad hamesha object (me/him/her) chahiye: 'He told ME that...' ya 'He said that...'.",
                hindi = "❌ 'He told that...' गलत है। 'told' के साथ व्यक्ति (me/him) ज़रूर लगाएं, वरना 'said' लिखें।",
                english = "❌ Never use 'told' without an indirect object ('He told me that...', NOT 'He told that...')."
            ),
            memoryHack = MultiLangText(
                hinglish = "SON Formula (Pronoun badalne ke liye): 1st person (I/We) → Subject, 2nd person (You) → Object, 3rd person (He/She/They) → No change!",
                hindi = "SON सूत्र: 1st→Subject, 2nd→Object, 3rd→No change!",
                english = "S-O-N rule: 1st person matches Subject, 2nd matches Object, 3rd stays unchanged."
            ),
            videoSearchQuery = "Reported Speech Direct Indirect Class 9 full explanation Dear Sir"
        )
    )
}
