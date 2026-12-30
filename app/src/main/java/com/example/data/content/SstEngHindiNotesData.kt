package com.example.data.content

import com.example.data.ChapterNote
import com.example.data.ImportanceLevel
import com.example.data.ImportantQA
import com.example.data.NoteSection
import com.example.data.SubjectId

object SstEngHindiNotesData {

    val sstChapters: List<ChapterNote> = listOf(
        ChapterNote(
            id = "sst_1",
            subjectId = SubjectId.SST,
            chapterNumber = 1,
            title = "The French Revolution",
            subtitle = "1789, 3 Estates, Guillotine & Napoleon",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "History ka sabse dramatic chapter! 14 July 1789 ko Bastille qila toota, aam logon (3rd Estate) ne bhed-bhav aur heavy tax ke khilaaf azaadi ki ladai jeeti.",
            sections = listOf(
                NoteSection(
                    heading = "1. French Society (3 Estates)",
                    points = listOf(
                        "1st Estate: Clergy (Church) — NO tax, special privileges.",
                        "2nd Estate: Nobility (Raja ke khaas log) — NO tax.",
                        "3rd Estate: 90% aam janta (kisans, workers, lawyers) — saara TAX yahi bharte the!"
                    )
                ),
                NoteSection(
                    heading = "2. Must-Remember Timeline & Taxes",
                    points = listOf(
                        "Tithe: Church ko diya jane wala tax (1/10th produce).",
                        "Taille: Direct tax jo state (Raja) ko diya jata tha.",
                        "14 July 1789: Storming of the Bastille.",
                        "1793–94: Reign of Terror (Maximilien Robespierre + Guillotine).",
                        "1804: Napoleon Bonaparte Emperor bana."
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Motto: Liberty, Equality, Fraternity",
                "Rousseau wrote 'The Social Contract'"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "What were the main causes of the French Revolution?",
                    answer = "Unfair 3-Estate system (only 3rd Estate paid tax), empty treasury after wars, severe food/bread crisis (subsistence crisis), and new ideas of philosophers like Rousseau & Locke.",
                    marksTag = "5 Marks"
                )
            ),
            memoryTrick = "1789 = Bastille gaya, 1793 = Terror aaya, 1804 = Napoleon chhaya!"
        ),
        ChapterNote(
            id = "sst_2",
            subjectId = SubjectId.SST,
            chapterNumber = 2,
            title = "India: Size and Location",
            subtitle = "Latitudes, Tropic of Cancer & IST 82°30'E",
            readMinutes = 4,
            importance = ImportanceLevel.EASY,
            quickSummary = "Geography ka sabse scoring 100% map-based chapter! India ke latitudes, longitudes, 7th largest rank aur Standard Meridian har paper mein pakka aata hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Exact Numbers (Exam Gold)",
                    points = listOf(
                        "Latitudes: 8°4'N to 37°6'N | Longitudes: 68°7'E to 97°25'E",
                        "Area: 3.28 million sq km (world ka 2.4%, 7th largest country)",
                        "Standard Meridian (IST): 82°30'E (Mirzapur, UP se guzarti hai)",
                        "Gujarat aur Arunachal ke time mein 2 ghante ka gap hai!"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Tropic of Cancer (23°30'N) States",
                    points = listOf(
                        "8 Indian states: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Palk Strait separates India & Sri Lanka",
                "Suez Canal (1869) reduced India-Europe distance by 7000 km"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why is 82°30'E chosen as the Standard Meridian of India?",
                    answer = "Because there is a 2-hour time lag between Gujarat and Arunachal Pradesh; 82°30'E passes right near the center (Mirzapur) to give one uniform time across India.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Tropic of Cancer Trick: 'Garam Chai PiKar Jhansi Wapas Tum Milo' (GJ, RJ, MP, CG, JH, WB, TR, MZ)!"
        ),
        ChapterNote(
            id = "sst_3",
            subjectId = SubjectId.SST,
            chapterNumber = 3,
            title = "Physical Features of India",
            subtitle = "Himalayas, Northern Plains, Plateau & Islands",
            readMinutes = 6,
            importance = ImportanceLevel.HIGH,
            quickSummary = "India mein sab kuch hai — barf wale Himalayas, upjau plains, garam desert, purana Deccan plateau, aur Sundar islands!",
            sections = listOf(
                NoteSection(
                    heading = "1. Himalayas Ke 3 Parallel Ranges",
                    points = listOf(
                        "Himadri (Inner/Greater): Sabse unchi peaks (Mt. Everest, Kanchenjunga).",
                        "Himachal (Middle/Lesser): Famous hill stations (Shimla, Mussoorie, Nainital).",
                        "Shiwalik (Outer): Sabse nayi aur kam unchi range, Duns valleys (Dehradun)."
                    )
                ),
                NoteSection(
                    heading = "2. Northern Plains (Bhangar vs Khadar)",
                    points = listOf(
                        "Bhangar: Purani alluvial mitti (thodi kankar wali).",
                        "Khadar: Nayi, har saal baadh se banne wali super-fertile mitti!"
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Western Ghats are higher than Eastern Ghats",
                "Lakshadweep = Coral islands | Andaman = Volcanic/submerged peaks"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Distinguish between Bhangar and Khadar.",
                    answer = "Bhangar is old alluvium with kankar nodules and less fertile. Khadar is new alluvium renewed every year by floods and very fertile for farming.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Khadar = 'Khad' (fertilizer) se yaad rakho → Nayi & zyada fertile mitti!"
        ),
        ChapterNote(
            id = "sst_4",
            subjectId = SubjectId.SST,
            chapterNumber = 4,
            title = "What is Democracy? Why Democracy?",
            subtitle = "Features, Pros, Cons & Free-Fair Elections",
            readMinutes = 5,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Democracy matlab woh sarkar jisme rulers ko log (people) choose karte hain. Sirf vote daalna kaafi nahi — election free & fair hona chahiye aur rule of law sabse upar hona chahiye!",
            sections = listOf(
                NoteSection(
                    heading = "1. 4 Pillars of Real Democracy",
                    points = listOf(
                        "Final decision power elected leaders ke paas ho.",
                        "Elections free & fair hon (jeetne-harne ka barabar chance).",
                        "One Person, One Vote, One Value.",
                        "Sarkar Constitution aur Rights ki limit mein kaam kare."
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Merits: Accountable govt, dignity of citizens, solves conflicts",
                "Demerits: Slow decisions, frequent leader changes, corruption risk"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why is democracy better than other forms of government?",
                    answer = "It is more accountable to people, improves decision quality through discussion, handles diversity peacefully, respects citizen dignity, and allows correcting mistakes.",
                    marksTag = "5 Marks"
                )
            ),
            memoryTrick = "Real Democracy = E-F-O-R: Elected power, Free elections, One vote-one value, Rule of law!"
        ),
        ChapterNote(
            id = "sst_5",
            subjectId = SubjectId.SST,
            chapterNumber = 5,
            title = "The Story of Village Palampur",
            subtitle = "4 Factors of Production & Farming Ideas",
            readMinutes = 5,
            importance = ImportanceLevel.EASY,
            quickSummary = "Economics ka super aasan chapter! Koi bhi cheez (crop ya factory item) banane ke liye 4 cheezein lagti hain: Land, Labour, Capital aur Human Capital.",
            sections = listOf(
                NoteSection(
                    heading = "1. 4 Factors of Production",
                    points = listOf(
                        "Land (zameen aur natural resources — fixed hoti hai!).",
                        "Labour (mehnat karne wale log).",
                        "Physical Capital: Fixed (machines, buildings) & Working (paisa, beej, raw material).",
                        "Human Capital (dimag aur skill jo sabko jodta hai)."
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Green Revolution Impact",
                    points = listOf(
                        "HYV seeds + chemical fertilizers + irrigation se wheat/rice production double hua.",
                        "Nuksan: Ground water kam hua aur mitti ki natural fertility ghati."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Multiple cropping = 1 saal mein ek hi khet pe 1 se zyada fasal",
                "Non-farm activities: Dairy, shopkeeping, transport, small manufacturing"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "What is the difference between Fixed and Working Capital?",
                    answer = "Fixed capital (tractors, tools, buildings) is used for many years. Working capital (seeds, raw materials, cash) gets used up during production.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "4 Production Gems = L-L-C-H (Land, Labour, Capital, Human brain)!"
        )
    )

    val englishChapters: List<ChapterNote> = listOf(
        ChapterNote(
            id = "eng_1",
            subjectId = SubjectId.ENGLISH,
            chapterNumber = 1,
            title = "The Fun They Had",
            subtitle = "Isaac Asimov • Future Robo-School vs Real School",
            readMinutes = 4,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Year 2157 ki kahani! Margie aur Tommy ko ek asli purani paper book milti hai aur woh soch ke hairaan hote hain ki pehle bachche ek saath school mein kitna maze (fun) karte honge!",
            sections = listOf(
                NoteSection(
                    heading = "1. Key Plot & Moral",
                    points = listOf(
                        "Margie (11 yrs) & Tommy (13 yrs) ko ek printed paper book milti hai attic se.",
                        "Unka teacher koi insaan nahi, ek Mechanical Robot TV screen tha.",
                        "Message: Asli school mein sirf padhai nahi — dosti, milkar hasna aur ek saath seekhna asli fun hai."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Author: Isaac Asimov",
                "Setting: Year 2157 (Margie's diary entry: 17 May 2157)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Why did Margie hate her mechanical school?",
                    answer = "It had no human warmth or classmates. Her Geography sector was geared too fast, making her score worse repeatedly, and she had to sit alone in a room next to her bedroom.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Exam line: 'Shared laughter & human teachers cannot be replaced by screens!'"
        ),
        ChapterNote(
            id = "eng_2",
            subjectId = SubjectId.ENGLISH,
            chapterNumber = 2,
            title = "The Sound of Music",
            subtitle = "Evelyn Glennie & Bismillah Khan (Shehnai)",
            readMinutes = 5,
            importance = ImportanceLevel.HIGH,
            quickSummary = "Do real legends ki inspiring story: Evelyn Glennie (deaf hone ke bawajood vibration se world-class musician) aur Ustad Bismillah Khan (jinhone Shehnai ko global pehchan di).",
            sections = listOf(
                NoteSection(
                    heading = "1. Part I — Evelyn Glennie",
                    points = listOf(
                        "8 saal mein sunna kam hua, 11 tak completely deaf ho gayi.",
                        "Ron Forbes ne sikhaya: kaanon se nahi, pure body se music FEEL karo!",
                        "1000+ instruments play kar sakti hain — percussionist star."
                    )
                ),
                NoteSection(
                    heading = "2. Part II — Ustad Bismillah Khan",
                    points = listOf(
                        "Pungi ko improve karke Shehnai banayi (7 holes).",
                        "15 August 1947 ko Red Fort pe Shehnai bajane wale pehle Indian!",
                        "2001 mein Bharat Ratna award mila."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Ron Forbes = Evelyn's mentor",
                "Bharat Ratna (2001) = Bismillah Khan"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "How does Evelyn hear music despite being deaf?",
                    answer = "She feels vibrations through different parts of her body—skin, cheekbones, hair, and barefoot on wooden floors.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Evelyn = Feel vibrations; Bismillah Khan = Shehnai + 1947 Red Fort + Bharat Ratna 2001!"
        ),
        ChapterNote(
            id = "eng_3",
            subjectId = SubjectId.ENGLISH,
            chapterNumber = 3,
            title = "The Road Not Taken (Poem)",
            subtitle = "Robert Frost • Life Choices & Courage",
            readMinutes = 4,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Ek jungle mein 2 raaste batte hain. Poet kam logon wala (less travelled) raasta chunta hai. Moral: hamare aaj ke choices hi hamara kal (future) banate hain!",
            sections = listOf(
                NoteSection(
                    heading = "1. Poetic Devices (Exam Must)",
                    points = listOf(
                        "Rhyme Scheme: a b a a b (har stanza mein!)",
                        "Metaphor: Two roads = life ke choices.",
                        "Alliteration: 'wanted wear' ('w' sound repeat).",
                        "Repetition: 'Ages and ages hence'."
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Poet: Robert Frost",
                "Tone: Reflective & thoughtful"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "What do the 'two roads' symbolize in the poem?",
                    answer = "They symbolize the difficult choices we face in life. The less-travelled road represents taking a unique, bold path.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Rhyme scheme yaad rakhna: A-B-A-A-B (5 lines per stanza)!"
        ),
        ChapterNote(
            id = "eng_4",
            subjectId = SubjectId.ENGLISH,
            chapterNumber = 4,
            title = "Wind (Poem)",
            subtitle = "Subramania Bharati • Stay Strong in Hard Times",
            readMinutes = 3,
            importance = ImportanceLevel.EASY,
            quickSummary = "Tez hawa kamzor cheezon ko tod deti hai, par mazboot aag ko aur tez bhadka deti hai! Isliye khud ko mentally & physically strong banao.",
            sections = listOf(
                NoteSection(
                    heading = "1. Core Message & Devices",
                    points = listOf(
                        "Wind symbol hai life ki mushkilon (challenges) ka.",
                        "Anaphora: 'Don't break...', 'Don't scatter...', 'Don't throw...' (same start).",
                        "Personification: Wind ko insaan ki tarah 'you' kehkar baat ki hai."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Poet: Subramania Bharati (translated by A.K. Ramanujan)",
                "Message: Weak things break, strong things roar!"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "How does the poet advise us to make friends with the wind?",
                    answer = "By building strong homes, joining doors firmly, and making our body and heart steadfast.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Wind kamzor ko daraati hai, strong logon ke liye rocket fuel ban jaati hai!"
        ),
        ChapterNote(
            id = "eng_5",
            subjectId = SubjectId.ENGLISH,
            chapterNumber = 5,
            title = "Grammar Essentials",
            subtitle = "Tenses, Modals & Reported Speech Rules",
            readMinutes = 6,
            importance = ImportanceLevel.VVIP,
            quickSummary = "English paper ke 10 full marks sirf 3 rules se pakke: Tenses ka V1/V2/V3 chart, Modals ka sahi use, aur Direct-Indirect speech ke backshift rules.",
            sections = listOf(
                NoteSection(
                    heading = "1. Quick Tense Cheat-Sheet",
                    points = listOf(
                        "Present Simple: S + V1(s/es) (daily habits)",
                        "Present Continuous: is/am/are + V-ing",
                        "Present Perfect: has/have + V3",
                        "Past Simple: S + V2 (kal ki khatam baat)",
                        "Future Simple: will/shall + V1"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Direct → Indirect Backshift",
                    points = listOf(
                        "is/am/are → was/were  |  has/have → had",
                        "can → could  |  will → would  |  may → might",
                        "today → that day  |  tomorrow → the next day  |  yesterday → the previous day"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Modals: must (strong duty), should (advice), can (ability)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Change into Indirect: He said, \"I am reading a book today.\"",
                    answer = "He said that he was reading a book that day.",
                    marksTag = "1 Mark"
                )
            ),
            memoryTrick = "Reported speech mein sabko ek kadam PEECCHE (Past mein) le jao!"
        )
    )

    val hindiChapters: List<ChapterNote> = listOf(
        ChapterNote(
            id = "hin_1",
            subjectId = SubjectId.HINDI,
            chapterNumber = 1,
            title = "Do Bailon Ki Katha",
            subtitle = "Munshi Premchand • Heera aur Moti ki Dosti",
            readMinutes = 5,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Premchand ki super famous kahani! Do bail — Heera (shaant) aur Moti (gusse wala) — ki atoot dosti aur azaadi ke liye sangharsh batata hai ki azaadi sabse anmol hai!",
            sections = listOf(
                NoteSection(
                    heading = "1. Mukhya Paatra & Sandesh",
                    points = listOf(
                        "Jhuri: Dayalu maalik jo dono bailon se pyaar karta tha.",
                        "Heera: Samajhdar aur shaant swabhav ka bail.",
                        "Moti: Tez, himmati aur turant react karne wala bail.",
                        "Gaya: Jhuri ka sala, jo unke saath kator vyavhar karta tha.",
                        "Sandesh: Azaadi bina mehnat ke nahi milti; unity (ekta) mein badi taqat hai."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Lekhak: Munshi Premchand",
                "Muhavara: 'Nau do gyarah hona' (bhag jana)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Chhoti bachchi ko bailon ke prati prem kyun umad aaya?",
                    answer = "Uski apni maa mar chuki thi aur sauteli maa usse marti thi. Bailon ka dukh dekhkar usse unme apna jaisa dard (aatmiyata) dikha.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Heera = Cool Brain, Moti = Brave Heart — dono milkar azaadi jeet gaye!"
        ),
        ChapterNote(
            id = "hin_2",
            subjectId = SubjectId.HINDI,
            chapterNumber = 2,
            title = "Lhasa Ki Aur",
            subtitle = "Rahul Sankrityayan • Tibet Yatra Vrittant",
            readMinutes = 4,
            importance = ImportanceLevel.HIGH,
            quickSummary = "Lekhak ne 1929-30 mein bhikhmange ke bhesh mein Tibet ki kathin yatra ki. Wahan ke samaaj (jaati-paati/parda pratha nahi), dacoits ke khatre aur unche pahadon ka mast varnan hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Tibet Ki Khaas Baatein",
                    points = listOf(
                        "Tibet ke samaj mein jaati-paati aur parda pratha nahi thi.",
                        "Anjaan log bhi ghar mein bula kar chai bana ke pilate the!",
                        "Daande (unche pahad) par daakuon ka khatra rehta tha.",
                        "Shekar Vihar mein lekhak ko 103 bhari pothiyan (Buddha Vachan) padhne ko mili."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Lekhak: Rahul Sankrityayan",
                "Dost ka naam: Sumati (Mangol bhikshu)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Lekhak Tibet mein bhikhmange ke bhesh mein kyun gaye?",
                    answer = "Us samay Bharatiyon ko Tibet yatra ki anumati (permission) nahi thi aur daakuon se bachne ke liye bhi yeh bhesh surakshit tha.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Lhasa = Tibet yatra + Sumati dost + 103 Kanjur pothiyan!"
        ),
        ChapterNote(
            id = "hin_3",
            subjectId = SubjectId.HINDI,
            chapterNumber = 3,
            title = "Sakhiyan evam Sabad (Kabir)",
            subtitle = "Kabir Das • Sacchi Bhakti aur Ekta",
            readMinutes = 5,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Kabir ne dikhawe (mandir-masjid jhagda, oonch-neech) ko chhodkar dil ke andar sacche Ishwar ko dhoondhne ka sandesh diya hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Mukhya Sakhiyon Ka Saar",
                    points = listOf(
                        "'Mansarovar subhar jal' → Sacche bhakt ka mann shaant aur pavitra hota hai.",
                        "'Unche kul ka janmiya' → Sirf bade ghar mein paida hone se koi bada nahi hota, karam acche chahiye!",
                        "'Moko kahan dhoondhe bande' → Bhagwan bahar nahi, har insaan ki saans (dil) mein hai!"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "Kavi: Kabir Das (Nirgun Bhakti)",
                "Bhasha: Sadhukkadi"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "Kabir ne sacche sant ki kya pehchan batayi hai?",
                    answer = "Jo bina paksh-vipaksh (bhed-bhav) ke sabhi dharmon aur logon ko saman dekhe aur sachchi bhakti kare, wahi saccha sant hai.",
                    marksTag = "3 Marks"
                )
            ),
            memoryTrick = "Kabir ka golden rule: 'Dikhawe se door, Karm aur Dil shuddh rakho!'"
        ),
        ChapterNote(
            id = "hin_4",
            subjectId = SubjectId.HINDI,
            chapterNumber = 4,
            title = "Vyakaran: Upsarg, Pratyay & Samas",
            subtitle = "Scoring Grammar Rules — Full Marks Pakke!",
            readMinutes = 5,
            importance = ImportanceLevel.VVIP,
            quickSummary = "Hindi grammar mein sabse aasan number yahi se milte hain! Upsarg = aage lagne wala, Pratyay = peeche lagne wala, aur 6 Samas ke seedhe shabd pehchan!",
            sections = listOf(
                NoteSection(
                    heading = "1. Upsarg vs Pratyay",
                    points = listOf(
                        "Upsarg (Prefix — Aage): 'प्र' + 'हार' = प्रहार | 'अ' + 'सत्य' = असत्य",
                        "Pratyay (Suffix — Peeche): 'पढ़' + 'आई' = पढ़ाई | 'दया' + 'लु' = दयालु"
                    ),
                    isFormulaBox = true
                ),
                NoteSection(
                    heading = "2. Samas Ke 6 Bhed (1-Line Pehchan)",
                    points = listOf(
                        "Avyayibhav: pehla pad avyay (yathashakti, pratidin)",
                        "Tatpurush: karak chinh lupt (raja ka putra = rajputra)",
                        "Dvigu: pehla shabd NUMBER (chauraha = 4 raaste, triveni)",
                        "Dvandva: 'aur' chhupa ho (mata-pita, din-raat)",
                        "Karmadharaya: visheshan + visheshya (neelkamal = neela kamal)",
                        "Bahuvrihi: teesra special arth (dashanan = Ravan, lambodar = Ganesh)"
                    ),
                    isFormulaBox = true
                )
            ),
            keyFormulasOrTerms = listOf(
                "U = Upar/Aage (Upsarg)",
                "P = Peeche (Pratyay)"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "'Chauraha' aur 'Neelkamal' mein kaun sa samas hai?",
                    answer = "Chauraha → Dvigu Samas (4 number aaya). Neelkamal → Karmadharaya Samas (visheshan-visheshya).",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Dvigu = Digit (Number)! Dvandva = Do barabar (dash — wale)! Bahuvrihi = VIP teesra naam!"
        ),
        ChapterNote(
            id = "hin_5",
            subjectId = SubjectId.HINDI,
            chapterNumber = 5,
            title = "Vaakh (Lallded)",
            subtitle = "Kashmiri Sant Kavayitri • Aatma-Gyan",
            readMinutes = 3,
            importance = ImportanceLevel.EASY,
            quickSummary = "Sant Lallded ne bataya ki zindagi ek kacchi mitti ke bartan jaisi naav hai; ahankar (ego) chhodkar samabhaav (balance) rakhne se hi moksh milta hai.",
            sections = listOf(
                NoteSection(
                    heading = "1. Vaakh Ke Mukhya Bhav",
                    points = listOf(
                        "Kacche dhaage ki rassi = kamzor insaani saansein.",
                        "Aham (ego) tyag kar sabko barabar dekhna zaroori hai.",
                        "Dharam-karm ke jhagde se door rehkar apne andar ke Shiv (gyan) ko pehchano."
                    )
                )
            ),
            keyFormulasOrTerms = listOf(
                "Kavayitri: Lallded (Kashmir)",
                "Vaakh = 4 line ki geetmay kavita"
            ),
            importantQuestions = listOf(
                ImportantQA(
                    question = "'Rassi' yahan kiske liye prayukt hua hai aur kaisi hai?",
                    answer = "Rassi manushya ki saanson/jeevan ke liye prayukt hua hai, jo kacchi aur naashwan hai.",
                    marksTag = "2 Marks"
                )
            ),
            memoryTrick = "Lallded ka secret: 'Na zyada bhog, na zyada tyag — beech ka balance hi asli sukh hai!'"
        )
    )
}
