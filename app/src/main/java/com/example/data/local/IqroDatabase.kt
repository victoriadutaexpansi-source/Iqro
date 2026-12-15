package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.LessonProgress
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
  @PrimaryKey val lessonId: String,
  val isCompleted: Boolean = false,
  val starsEarned: Int = 0,
  val updatedAt: Long = System.currentTimeMillis(),
) {
  fun toDomain(): LessonProgress =
    LessonProgress(lessonId = lessonId, isCompleted = isCompleted, starsEarned = starsEarned)
}

@Entity(tableName = "quiz_stats")
data class QuizStatsEntity(
  @PrimaryKey val id: Int = 1,
  val totalStars: Int = 0,
  val quizzesCompleted: Int = 0,
  val bestStreak: Int = 0,
)

@Dao
interface IqroDao {
  @Query("SELECT * FROM lesson_progress")
  fun observeAllProgress(): Flow<List<LessonProgressEntity>>

  @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
  suspend fun getProgress(lessonId: String): LessonProgressEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertProgress(progress: LessonProgressEntity)

  @Query("SELECT * FROM quiz_stats WHERE id = 1")
  fun observeQuizStats(): Flow<QuizStatsEntity?>

  @Query("SELECT * FROM quiz_stats WHERE id = 1")
  suspend fun getQuizStats(): QuizStatsEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertQuizStats(stats: QuizStatsEntity)
}

@Database(
  entities = [LessonProgressEntity::class, QuizStatsEntity::class],
  version = 1,
  exportSchema = false,
)
abstract class IqroDatabase : RoomDatabase() {
  abstract fun iqroDao(): IqroDao

  companion object {
    @Volatile private var INSTANCE: IqroDatabase? = null

    fun getInstance(context: Context): IqroDatabase =
      INSTANCE
        ?: synchronized(this) {
          INSTANCE
            ?: Room.databaseBuilder(
                context.applicationContext,
                IqroDatabase::class.java,
                "belajar_iqro_kids.db",
              )
              .build()
              .also { INSTANCE = it }
        }
  }
}
