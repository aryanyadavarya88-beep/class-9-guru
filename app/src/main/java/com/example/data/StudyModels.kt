package com.example.data

import androidx.compose.ui.graphics.Color

enum class StudyLanguage(val label: String, val badge: String) {
    HINGLISH("Hinglish", "HI-EN"),
    HINDI("हिंदी", "HI"),
    ENGLISH("English", "EN")
}

data class MultiLangText(
    val hinglish: String,
    val hindi: String,
    val english: String
) {
    fun get(lang: StudyLanguage): String = when (lang) {
        StudyLanguage.HINGLISH -> hinglish
        StudyLanguage.HINDI -> hindi
        StudyLanguage.ENGLISH -> english
    }
}

enum class SubjectId(
    val title: String,
    val hinglishTag: String,
    val shortCode: String,
    val accentColor: Color,
    val tintColor: Color,
    val darkTintColor: Color
) {
    MATH(
        title = "Mathematics",
        hinglishTag = "Ganit • Halwa Zone",
        shortCode = "MTH",
        accentColor = Color(0xFF3B49DF),
        tintColor = Color(0xFFEEF0FF),
        darkTintColor = Color(0xFF1E224A)
    ),
    SCIENCE(
        title = "Science",
        hinglishTag = "Vigyan • Concept + Lab",
        shortCode = "SCI",
        accentColor = Color(0xFF0D9488),
        tintColor = Color(0xFFE6FAF7),
        darkTintColor = Color(0xFF123330)
    ),
    SST(
        title = "Social Science",
        hinglishTag = "History • Geo • Civics",
        shortCode = "SST",
        accentColor = Color(0xFFC2410C),
        tintColor = Color(0xFFFFF0E8),
        darkTintColor = Color(0xFF3A1E14)
    ),
    ENGLISH(
        title = "English",
        hinglishTag = "Beehive • Poems • Grammar Lab",
        shortCode = "ENG",
        accentColor = Color(0xFF7C3AED),
        tintColor = Color(0xFFF3EEFF),
        darkTintColor = Color(0xFF281945)
    ),
    HINDI(
        title = "Hindi",
        hinglishTag = "Kshitij • Kavita • Vyakaran",
        shortCode = "HIN",
        accentColor = Color(0xFFB45309),
        tintColor = Color(0xFFFEF4E2),
        darkTintColor = Color(0xFF3B2810)
    )
}

enum class ImportanceLevel(val label: String) {
    VVIP("VVIP ★"),
    HIGH("HIGH"),
    EASY("SCORING")
}

data class NoteSection(
    val heading: String,
    val points: List<String>,
    val isFormulaBox: Boolean = false
)

data class ImportantQA(
    val question: String,
    val answer: String,
    val marksTag: String = "3 Marks"
)

data class SolvedExample(
    val title: String,
    val detail: String,
    val hindiNote: String = ""
)

data class ChapterNote(
    val id: String,
    val subjectId: SubjectId,
    val chapterNumber: Int,
    val title: String,
    val subtitle: String,
    val readMinutes: Int,
    val importance: ImportanceLevel,
    val quickSummary: String,
    val sections: List<NoteSection>,
    val keyFormulasOrTerms: List<String>,
    val importantQuestions: List<ImportantQA>,
    val memoryTrick: String,
    val videoSearchQuery: String = "",
    val hindiSummary: String = "",
    val englishSummary: String = "",
    val hindiTrick: String = "",
    val englishTrick: String = "",
    val extraExamples: List<SolvedExample> = emptyList()
)

enum class HalwaCategory(val label: String) {
    ALL("Sab Kuch"),
    BASICS("Basics"),
    ALGEBRA("Algebra"),
    GEOMETRY("Geometry"),
    MENSURATION("Mensuration"),
    STATS("Stats & Graph")
}

data class HalwaStep(
    val stepNumber: Int,
    val title: String,
    val explanation: String,
    val mathLine: String,
    val hindiExplanation: String = "",
    val englishExplanation: String = ""
)

data class HalwaLesson(
    val id: String,
    val chapterRef: String,
    val title: String,
    val tagline: String,
    val category: HalwaCategory,
    val difficultyEasyLabel: String,
    val desiAnalogy: String,
    val solvedProblemTitle: String,
    val steps: List<HalwaStep>,
    val commonMistake: String,
    val shortcutTrick: String,
    val miniQuiz: List<QuizQuestion>,
    val hindiAnalogy: String = "",
    val englishAnalogy: String = "",
    val hindiMistake: String = "",
    val englishMistake: String = "",
    val hindiShortcut: String = "",
    val englishShortcut: String = "",
    val workedExamples: List<SolvedExample> = emptyList(),
    val videoSearchQuery: String = ""
)

data class GrammarExample(
    val sentence: String,
    val explanationHinglish: String,
    val explanationHindi: String,
    val explanationEnglish: String
)

data class GrammarRuleBlock(
    val ruleTitle: String,
    val formula: String,
    val hinglish: String,
    val hindi: String,
    val english: String
)

data class GrammarChapter(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val badge: String,
    val intro: MultiLangText,
    val rules: List<GrammarRuleBlock>,
    val examples: List<GrammarExample>,
    val commonMistake: MultiLangText,
    val memoryHack: MultiLangText,
    val videoSearchQuery: String
)

data class VideoTopicItem(
    val id: String,
    val subjectId: SubjectId,
    val title: String,
    val channelHint: String,
    val languageTag: String,
    val durationHint: String,
    val searchQuery: String
)

data class QuizQuestion(
    val id: String,
    val subjectId: SubjectId,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val hint: String
)

data class FlashcardItem(
    val id: String,
    val subjectId: SubjectId,
    val front: String,
    val back: String,
    val tag: String
)

data class MatchPair(
    val id: String,
    val subjectId: SubjectId,
    val left: String,
    val right: String
)

data class TrueFalseItem(
    val id: String,
    val subjectId: SubjectId,
    val statement: String,
    val isTrue: Boolean,
    val funNote: String
)

data class MemoryTrick(
    val id: String,
    val subjectId: SubjectId,
    val title: String,
    val trickText: String,
    val whatItHelps: String
)
