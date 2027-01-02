package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {
    @Query("SELECT * FROM chapter_progress")
    fun observeChapterProgress(): Flow<List<ChapterProgressEntity>>

    @Query("SELECT * FROM chapter_progress WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getChapterProgress(chapterId: String): ChapterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChapterProgress(entity: ChapterProgressEntity)

    @Query("SELECT * FROM halwa_progress")
    fun observeHalwaProgress(): Flow<List<HalwaProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertHalwaProgress(entity: HalwaProgressEntity)

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM seen_quiz_questions")
    fun observeSeenQuizQuestions(): Flow<List<SeenQuizQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSeenQuizQuestions(items: List<SeenQuizQuestionEntity>)

    @Query("DELETE FROM seen_quiz_questions WHERE subjectKey = :subjectKey")
    suspend fun clearSeenForSubject(subjectKey: String)

    @Query("DELETE FROM seen_quiz_questions")
    suspend fun clearAllSeenQuestions()

    @Query("SELECT * FROM flashcard_mastery")
    fun observeFlashcardMastery(): Flow<List<FlashcardMasteryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardMastery(entity: FlashcardMasteryEntity)

    @Query("SELECT * FROM offline_videos ORDER BY createdAt DESC")
    fun observeOfflineVideos(): Flow<List<OfflineVideoEntity>>

    @Query("SELECT * FROM offline_videos WHERE id = :id LIMIT 1")
    suspend fun getOfflineVideo(id: String): OfflineVideoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertOfflineVideo(video: OfflineVideoEntity)

    @Query("DELETE FROM offline_videos WHERE id = :id")
    suspend fun deleteOfflineVideo(id: String)

    @Query("SELECT * FROM user_stats WHERE id = 1 LIMIT 1")
    fun observeUserStats(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1 LIMIT 1")
    suspend fun getUserStats(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserStats(stats: UserStatsEntity)
}
