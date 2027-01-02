package com.example.data.content

import com.example.data.ChapterNote
import com.example.data.FlashcardItem
import com.example.data.GrammarChapter
import com.example.data.HalwaLesson
import com.example.data.MatchPair
import com.example.data.MemoryTrick
import com.example.data.QuizQuestion
import com.example.data.SubjectId
import com.example.data.TrueFalseItem
import com.example.data.VideoTopicItem

object StudyContentCatalog {

    val allChapters: List<ChapterNote> = (
        MathScienceNotesData.mathChapters +
            MathScienceNotesData.scienceChapters +
            SstEngHindiNotesData.sstChapters +
            SstEngHindiNotesData.englishChapters +
            SstEngHindiNotesData.hindiChapters
        ).map { ChapterEnrichmentData.enrich(it) }

    val allHalwaLessons: List<HalwaLesson> =
        MathHalwaData.halwaLessons.map { lesson ->
            val e = MathHalwaExtraData.enrichments[lesson.id]
            if (e == null) lesson else lesson.copy(
                hindiAnalogy = e.hindiAnalogy,
                englishAnalogy = e.englishAnalogy,
                hindiMistake = e.hindiMistake,
                englishMistake = e.englishMistake,
                hindiShortcut = e.hindiShortcut,
                englishShortcut = e.englishShortcut,
                workedExamples = e.examples,
                videoSearchQuery = e.videoQuery
            )
        } + MathHalwaExtraData.extraLessons

    val allGrammarChapters: List<GrammarChapter> = EnglishGrammarPart2Data.allChapters
    val allVideos: List<VideoTopicItem> = VideoLibraryData.allVideos

    val allQuizzes: List<QuizQuestion> = QuizAndFunData.quizQuestions + ExtraQuizBankData.extraQuestions
    val allFlashcards: List<FlashcardItem> = QuizAndFunData.flashcards
    val allMatchPairs: List<MatchPair> = QuizAndFunData.matchPairs
    val allTrueFalse: List<TrueFalseItem> = QuizAndFunData.trueFalseItems
    val allMemoryTricks: List<MemoryTrick> = QuizAndFunData.memoryTricks

    fun chaptersFor(subject: SubjectId): List<ChapterNote> =
        allChapters.filter { it.subjectId == subject }.sortedBy { it.chapterNumber }

    fun chapterById(id: String): ChapterNote? =
        allChapters.find { it.id == id }

    fun halwaLessonById(id: String): HalwaLesson? =
        allHalwaLessons.find { it.id == id }

    fun grammarChapterById(id: String): GrammarChapter? =
        allGrammarChapters.find { it.id == id }

    fun poolFor(subject: SubjectId?): List<QuizQuestion> =
        if (subject == null) allQuizzes else allQuizzes.filter { it.subjectId == subject }

    /**
     * Picks fresh UNSEEN questions first (never repeating what the student already solved),
     * shuffling both question order and option order for true variety every session!
     */
    fun nextFreshQuizBatch(
        subject: SubjectId?,
        seenIds: Set<String>,
        batchSize: Int = 10
    ): Pair<List<QuizQuestion>, Boolean> {
        val pool = poolFor(subject)
        val unseen = pool.filter { !seenIds.contains(it.id) }.shuffled()
        val cycledBack = unseen.isEmpty()
        val chosen = if (unseen.size >= batchSize) {
            unseen.take(batchSize)
        } else if (unseen.isNotEmpty()) {
            unseen + pool.filter { seenIds.contains(it.id) }.shuffled().take(batchSize - unseen.size)
        } else {
            pool.shuffled().take(batchSize)
        }
        val optionShuffled = chosen.map { q ->
            val indexed = q.options.mapIndexed { i, opt -> i to opt }.shuffled()
            val newCorrect = indexed.indexOfFirst { it.first == q.correctIndex }
            q.copy(options = indexed.map { it.second }, correctIndex = newCorrect)
        }
        return optionShuffled to cycledBack
    }

    fun quizzesFor(subject: SubjectId?): List<QuizQuestion> = poolFor(subject)

    fun flashcardsFor(subject: SubjectId?): List<FlashcardItem> =
        if (subject == null) allFlashcards
        else allFlashcards.filter { it.subjectId == subject }
}
