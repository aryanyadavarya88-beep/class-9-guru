package com.example.video

import androidx.compose.ui.graphics.Color
import com.example.data.ChapterNote
import com.example.data.StudyLanguage

enum class SlideKind {
    INTRO,
    SUMMARY,
    SECTION,
    FORMULA,
    EXAMPLE,
    QA,
    TRICK
}

data class WhiteboardSlide(
    val index: Int,
    val totalSlides: Int,
    val kind: SlideKind,
    val badge: String,
    val title: String,
    val bullets: List<String>,
    val accentColor: Color,
    val narrationText: String,
    val durationSec: Int
)

object WhiteboardLessonBuilder {

    fun buildSlides(
        chapter: ChapterNote,
        language: StudyLanguage
    ): List<WhiteboardSlide> {
        val raw = mutableListOf<RawSlide>()

        val summaryTitle = when (language) {
            StudyLanguage.HINGLISH -> "Ek Nazar Mein"
            StudyLanguage.HINDI -> "एक नज़र में (सारांश)"
            StudyLanguage.ENGLISH -> "Quick Overview"
        }
        val summaryText = when (language) {
            StudyLanguage.HINGLISH -> chapter.quickSummary
            StudyLanguage.HINDI -> chapter.hindiSummary.ifBlank { chapter.quickSummary }
            StudyLanguage.ENGLISH -> chapter.englishSummary.ifBlank { chapter.quickSummary }
        }

        val introNarration = when (language) {
            StudyLanguage.HINGLISH -> "Class 9 ${chapter.subjectId.title}, Chapter ${chapter.chapterNumber}: ${chapter.title}. ${chapter.subtitle}."
            StudyLanguage.HINDI -> "कक्षा 9 ${chapter.subjectId.title}, अध्याय ${chapter.chapterNumber}: ${chapter.title}. ${chapter.subtitle}."
            StudyLanguage.ENGLISH -> "Class 9 ${chapter.subjectId.title}, Chapter ${chapter.chapterNumber}: ${chapter.title}. ${chapter.subtitle}."
        }
        raw += RawSlide(
            kind = SlideKind.INTRO,
            badge = "CLASS 9 • ${chapter.subjectId.title.uppercase()} • CH ${chapter.chapterNumber}",
            title = chapter.title,
            bullets = listOf(chapter.subtitle, chapter.importance.label),
            narration = introNarration,
            durationSec = 5
        )

        raw += RawSlide(
            kind = SlideKind.SUMMARY,
            badge = "QUICK SUMMARY",
            title = summaryTitle,
            bullets = splitIntoShortLines(summaryText, maxItems = 4),
            narration = summaryText,
            durationSec = estimateDuration(summaryText, min = 6, max = 10)
        )

        // Core note sections (take concise points for readable video slides)
        chapter.sections.take(6).forEach { sec ->
            val pts = sec.points.take(4)
            val script = "${sec.heading}. " + pts.joinToString(". ")
            raw += RawSlide(
                kind = if (sec.isFormulaBox) SlideKind.FORMULA else SlideKind.SECTION,
                badge = if (sec.isFormulaBox) "FORMULA BOX" else "KEY CONCEPT",
                title = sec.heading,
                bullets = pts,
                narration = script,
                durationSec = estimateDuration(script, min = 6, max = 11)
            )
        }

        // Solved examples
        chapter.extraExamples.take(3).forEachIndexed { idx, ex ->
            val bullets = buildList {
                add(ex.detail)
                if (ex.hindiNote.isNotBlank() && language != StudyLanguage.ENGLISH) {
                    add(ex.hindiNote)
                }
            }
            val script = "Example ${idx + 1}: ${ex.title}. ${bullets.joinToString(". ")}"
            raw += RawSlide(
                kind = SlideKind.EXAMPLE,
                badge = "SOLVED EXAMPLE ${idx + 1}",
                title = ex.title,
                bullets = bullets,
                narration = script,
                durationSec = estimateDuration(script, min = 6, max = 10)
            )
        }

        // Top important exam questions
        chapter.importantQuestions.take(3).forEachIndexed { idx, qa ->
            val script = "Important question ${idx + 1}. ${qa.question}. Answer: ${qa.answer}"
            raw += RawSlide(
                kind = SlideKind.QA,
                badge = "EXAM Q${idx + 1} • ${qa.marksTag}",
                title = qa.question,
                bullets = listOf(qa.answer),
                narration = script,
                durationSec = estimateDuration(script, min = 6, max = 10)
            )
        }

        // Final memory trick slide
        val trickTitle = when (language) {
            StudyLanguage.HINGLISH -> "Yaad Rakhne Ki Trick"
            StudyLanguage.HINDI -> "याद रखने की ट्रिक"
            StudyLanguage.ENGLISH -> "Memory Hack"
        }
        val trickText = when (language) {
            StudyLanguage.HINGLISH -> chapter.memoryTrick
            StudyLanguage.HINDI -> chapter.hindiTrick.ifBlank { chapter.memoryTrick }
            StudyLanguage.ENGLISH -> chapter.englishTrick.ifBlank { chapter.memoryTrick }
        }
        raw += RawSlide(
            kind = SlideKind.TRICK,
            badge = "PRO EXAM HACK",
            title = trickTitle,
            bullets = listOf(trickText),
            narration = "$trickTitle: $trickText",
            durationSec = estimateDuration(trickText, min = 5, max = 9)
        )

        val total = raw.size
        return raw.mapIndexed { idx, item ->
            WhiteboardSlide(
                index = idx,
                totalSlides = total,
                kind = item.kind,
                badge = item.badge,
                title = item.title,
                bullets = item.bullets,
                accentColor = chapter.subjectId.accentColor,
                narrationText = cleanForSpeech(item.narration),
                durationSec = item.durationSec
            )
        }
    }

    fun totalDurationSeconds(slides: List<WhiteboardSlide>): Int =
        slides.sumOf { it.durationSec }.coerceAtLeast(1)

    private fun estimateDuration(text: String, min: Int, max: Int): Int {
        val words = text.split(Regex("\\s+")).count { it.isNotBlank() }
        return (words / 3 + 3).coerceIn(min, max)
    }

    private fun splitIntoShortLines(text: String, maxItems: Int): List<String> {
        val sentences = text
            .split(Regex("(?<=[.।!?])\\s+"))
            .map { it.trim() }
            .filter { it.isNotBlank() }
        return if (sentences.size >= 2) sentences.take(maxItems) else listOf(text)
    }

    private fun cleanForSpeech(raw: String): String = raw
        .replace(Regex("[•★✓✗→←⚡🔥🎉📄💡]"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()

    private data class RawSlide(
        val kind: SlideKind,
        val badge: String,
        val title: String,
        val bullets: List<String>,
        val narration: String,
        val durationSec: Int
    )
}
