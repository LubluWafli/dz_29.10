package com.example.dz_2910

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import com.example.dz_2910.data.AppDatabase
import com.example.dz_2910.data.dao.QuestionDao
import com.example.dz_2910.data.entity.Question
import com.example.dz_2910.databinding.FragmentSecondBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private lateinit var database: AppDatabase
private lateinit var questionDao: QuestionDao
private lateinit var questionField: TextView
private lateinit var buttons: List<Button>



class SecondFragment : Fragment(R.layout.fragment_second) {
    private var _binding: FragmentSecondBinding? = null // nullable ссылка
    // Эта property валидна только между onCreateView и onDestroyView
    private val binding get() = _binding!! // безопасный геттер
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }
    var currentQuestion : Int = 0
    var rightAnswers : Int = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val noncontext: Context = context!!

        database = AppDatabase.getDatabase(noncontext)
        questionDao = database.questionDao()
        questionField = binding.quetionField
        buttons = listOf(
            binding.button1,
            binding.button2,
            binding.button3,
            binding.button4,
        )
        initializeDatabase()
        lifecycleScope.launch {
            delay(200L) // Без этого вопросы не успевают прогрузится при создании БД
            loadQuestionById(1)
        }
    }


    companion object {
        @JvmStatic
        fun newInstance() =
            SecondFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }
    private fun initializeDatabase() {
        CoroutineScope(Dispatchers.IO).launch {
            // Проверяем, есть ли уже вопросы
            if (questionDao.getQuestionCount() == 0) {
                val sampleQuestions = listOf(
                    Question(
                        question = "Какая столица Франции?",
                        answer1 = "Лондон",
                        answer2 = "Берлин",
                        answer3 = "Париж",
                        answer4 = "Мадрид",
                        rightAnswer = 3
                    ),
                    Question(
                        question = "Сколько планет в Солнечной системе?",
                        answer1 = "7",
                        answer2 = "8",
                        answer3 = "9",
                        answer4 = "10",
                        rightAnswer = 2
                    ),
                    Question(
                        question = "Какой язык программирования используется для разработки Android?",
                        answer1 = "Swift",
                        answer2 = "Java/Kotlin",
                        answer3 = "C#",
                        answer4 = "Python",
                        rightAnswer = 2
                    ),
                    Question(
                        question = "Какой калибр у автомата АК-74?",
                        answer1 = "5.56мм",
                        answer2 = "5.45мм",
                        answer3 = "9.6мм",
                        answer4 = "7.62мм",
                        rightAnswer = 2
                    ),
                    Question(
                        question = "Сколько колес у БТР-82А?",
                        answer1 = "4",
                        answer2 = "5",
                        answer3 = "8",
                        answer4 = "10",
                        rightAnswer = 3
                    )
                )

                questionDao.insertAllQuestions(sampleQuestions)

                withContext(Dispatchers.Main) {
                     Toast.makeText(requireContext(), "База заполнена", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    private fun setClicks() {
        buttons.forEach {
            it.setOnClickListener {
                //Toast.makeText(requireContext(), "Неправильно :С!", Toast.LENGTH_SHORT).show()
                loadQuestionById(currentQuestion + 1)
                if (currentQuestion == 5)
                {
                    saveStringToPrefs(context, "points", rightAnswers.toString())
                    val navController = findNavController()
                    navController.navigate(R.id.action_secondFragment_to_congratsFragment)
                }
            }
        }
    }

    private fun loadQuestionById(questionId: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            setClicks()
            currentQuestion++
            val question = questionDao.getQuestionById(questionId)
            withContext(Dispatchers.Main) {
                question?.let {
                    questionField.text = it.question
                    buttons[0].text = it.answer1
                    buttons[1].text = it.answer2
                    buttons[2].text = it.answer3
                    buttons[3].text = it.answer4
                    buttons[it.rightAnswer - 1].setOnClickListener {
                        rightAnswers++
                        //Toast.makeText(requireContext(), "Правильно! ${rightAnswers} баллов", Toast.LENGTH_SHORT).show()
                        loadQuestionById(currentQuestion + 1)
                        saveStringToPrefs(context, "points", rightAnswers.toString())
                        if (currentQuestion == 5)
                        {
                            val navController = findNavController()
                            navController.navigate(R.id.action_secondFragment_to_congratsFragment)
                        }
                    }
                } ?: run {
                    //Toast.makeText(requireContext(), "Вопросов нет", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
