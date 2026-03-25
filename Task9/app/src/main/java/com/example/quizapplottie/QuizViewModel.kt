package com.example.quizapplottie

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.quizapplottie.db.QuizDbHelper
import com.example.quizapplottie.model.Question

class QuizViewModel(app: Application) : AndroidViewModel(app) {

    var userName: String = Prefs.loadName(app)

    private var questions: List<Question> = emptyList()
    var currentIndex: Int = 0
        private set
    var score: Int = 0
        private set

    val total: Int get() = questions.size
    val currentQuestion: Question? get() = questions.getOrNull(currentIndex)

    fun startNewQuiz(minQuestions: Int = 5) {
        val db = QuizDbHelper(getApplication())
        questions = db.getQuestions(limit = minQuestions)
        currentIndex = 0
        score = 0
    }

    fun answer(selectedIndex: Int): Boolean {
        val q = currentQuestion ?: return false
        if (selectedIndex == q.correctIndex) score++
        currentIndex++
        return currentIndex < questions.size
    }
}
