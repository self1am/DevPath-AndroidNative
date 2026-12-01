package com.example.devpath.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.devpath.data.QuizData
import com.example.devpath.model.QuizQuestion

/**
 * Holds the quiz state.
 *
 * Why a ViewModel? When you rotate the phone, Android destroys and re-creates the
 * Activity, and any state kept with plain `remember` is lost. A ViewModel lives
 * outside that cycle, so the current question and score survive the rotation.
 */
class QuizViewModel : ViewModel() {

    val questions: List<QuizQuestion> = QuizData.questions

    // `private set` means screens can read these values but only the ViewModel can change them.
    var currentIndex by mutableIntStateOf(0)
        private set
    var selectedAnswer by mutableStateOf<Int?>(null)
        private set
    var score by mutableIntStateOf(0)
        private set

    val currentQuestion: QuizQuestion get() = questions[currentIndex]
    val isLastQuestion: Boolean get() = currentIndex == questions.lastIndex

    fun selectAnswer(optionIndex: Int) {
        if (selectedAnswer != null) return // only the first answer counts
        selectedAnswer = optionIndex
        if (optionIndex == currentQuestion.correctIndex) score++
    }

    fun nextQuestion() {
        if (!isLastQuestion) {
            currentIndex++
            selectedAnswer = null
        }
    }
}
