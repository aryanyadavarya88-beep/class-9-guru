package com.example.data.content

import com.example.data.ChapterNote
import com.example.data.FlashcardItem
import com.example.data.HalwaLesson
import com.example.data.MatchPair
import com.example.data.MemoryTrick
import com.example.data.QuizQuestion
import com.example.data.SubjectId
import com.example.data.TrueFalseItem

object StudyContentCatalog {

    val allChapters: List<ChapterNote> =
        MathScienceNotesData.mathChapters +
            MathScienceNotesData.scienceChapters +
            SstEngHindiNotesData.sstChapters +
            SstEngHindiNotesData.englishChapters +
            SstEngHindiNotesData.hindiChapters

    val allHalwaLessons: List<HalwaLesson> = MathHalwaData.halwaLessons

    val allQuizzes: List<QuizQuestion> = QuizAndFunData.quizQuestions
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

    fun quizzesFor(subject: SubjectId?): List<QuizQuestion> =
        if (subject == null) allQuizzes.shuffled().take(12)
        else allQuizzes.filter { it.subjectId == subject }

    fun flashcardsFor(subject: SubjectId?): List<FlashcardItem> =
        if (subject == null) allFlashcards
        else allFlashcards.filter { it.subjectId == subject }
}
