package com.example.dz_2910

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import kotlinx.coroutines.launch

class SecondFragment : Fragment(R.layout.fragment_second) {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val database = QuizDatabase.getInstance(context)
    }


    companion object {
        @JvmStatic
        fun newInstance() =
            SecondFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }
}

@Entity(tableName = "quiz_questions")
data class QuizQuestion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val question: String,

    val answer1: String,
    val answer2: String,
    val answer3: String,
    val answer4: String,

    val rightAnswer: Int // 1, 2, 3 или 4
)

@Dao
interface QuizDao {

    // CREATE операции
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestion(question: QuizQuestion): Long

    @Insert
    suspend fun insertAllQuestions(questions: List<QuizQuestion>)

    // READ операции
    @Query("SELECT * FROM quiz_questions")
    fun getAllQuestions(): Flow<List<QuizQuestion>>

    @Query("SELECT * FROM quiz_questions WHERE id = :questionId")
    suspend fun getQuestionById(questionId: Int): QuizQuestion?

    @Query("SELECT * FROM quiz_questions ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomQuestions(limit: Int): List<QuizQuestion>

    @Query("SELECT COUNT(*) FROM quiz_questions")
    suspend fun getQuestionsCount(): Int

    // UPDATE операции
    @Update
    suspend fun updateQuestion(question: QuizQuestion)

    // DELETE операции
    @Delete
    suspend fun deleteQuestion(question: QuizQuestion)

    @Query("DELETE FROM quiz_questions")
    suspend fun deleteAllQuestions()

    // Проверка правильного ответа
    @Query("SELECT * FROM quiz_questions WHERE id = :questionId AND rightAnswer = :selectedAnswer")
    suspend fun checkAnswer(questionId: Int, selectedAnswer: Int): QuizQuestion?
}

@Database(
    entities = [QuizQuestion::class],
    version = 1,
    exportSchema = false
)
abstract class QuizDatabase : RoomDatabase() {

    abstract fun quizDao(): QuizDao

    companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun getInstance(context: Context): QuizDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    QuizDatabase::class.java,
                    "quiz_database.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
class DatabaseInitializer(private val quizDao: QuizDao) {

    suspend fun initializeDatabase() {
        // Проверяем, есть ли уже вопросы в базе
        if (quizDao.getQuestionsCount() == 0) {
            val initialQuestions = listOf(
                QuizQuestion(
                    question = "Какая столица Франции?",
                    answer1 = "Лондон",
                    answer2 = "Берлин",
                    answer3 = "Париж",
                    answer4 = "Мадрид",
                    rightAnswer = 3
                ),
                QuizQuestion(
                    question = "Сколько планет в Солнечной системе?",
                    answer1 = "7",
                    answer2 = "8",
                    answer3 = "9",
                    answer4 = "10",
                    rightAnswer = 2
                ),
                QuizQuestion(
                    question = "Какой язык программирования используется для разработки Android?",
                    answer1 = "Java",
                    answer2 = "Python",
                    answer3 = "Kotlin",
                    answer4 = "C++",
                    rightAnswer = 3
                ),
                QuizQuestion(
                    question = "Какое животное является символом России?",
                    answer1 = "Медведь",
                    answer2 = "Орел",
                    answer3 = "Тигр",
                    answer4 = "Волк",
                    rightAnswer = 1
                )
            )
            quizDao.insertAllQuestions(initialQuestions)
        }
    }
}