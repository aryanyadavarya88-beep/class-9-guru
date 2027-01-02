package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        ChapterProgressEntity::class,
        HalwaProgressEntity::class,
        QuizAttemptEntity::class,
        FlashcardMasteryEntity::class,
        SeenQuizQuestionEntity::class,
        OfflineVideoEntity::class,
        UserStatsEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studyDao(): StudyDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS seen_quiz_questions (
                        questionId TEXT NOT NULL PRIMARY KEY,
                        subjectKey TEXT NOT NULL,
                        seenAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS offline_videos (
                        id TEXT NOT NULL PRIMARY KEY,
                        title TEXT NOT NULL,
                        subjectKey TEXT NOT NULL,
                        sourceType TEXT NOT NULL,
                        chapterId TEXT,
                        localFilePath TEXT NOT NULL,
                        sourceUrl TEXT NOT NULL,
                        fileSizeBytes INTEGER NOT NULL,
                        durationMs INTEGER NOT NULL,
                        languageTag TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "class9_guru.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
