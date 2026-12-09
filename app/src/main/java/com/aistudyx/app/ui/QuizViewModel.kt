package com.aistudyx.app.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aistudyx.app.ai.GeminiQuizRepository
import com.aistudyx.app.model.QuizDifficulty
import com.aistudyx.app.model.QuizGenerationState
import com.aistudyx.app.model.QuizScreenState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private const val TAG = "QuizViewModel"

class QuizViewModel(
    private val repository: GeminiQuizRepository = GeminiQuizRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizScreenState())
    val uiState: StateFlow<QuizScreenState> = _uiState.asStateFlow()

    fun updateSourceMaterial(value: String) {
        _uiState.update { it.copy(sourceMaterial = value) }
    }

    fun updateQuestionCount(value: Float) {
        _uiState.update { it.copy(questionCount = value.roundToInt().coerceIn(5, 20)) }
    }

    fun updateDifficulty(difficulty: QuizDifficulty) {
        _uiState.update { it.copy(difficulty = difficulty) }
    }

    fun generateQuiz() {
        val currentState = _uiState.value
        if (currentState.sourceMaterial.isBlank() ||
            currentState.generationState is QuizGenerationState.Loading
        ) {
            return
        }

        _uiState.update {
            it.copy(
                generationState = QuizGenerationState.Loading,
                selectedAnswers = emptyMap(),
                currentQuestionIndex = 0,
                isSubmitted = false
            )
        }

        viewModelScope.launch {
            try {
                val questions = repository.generateQuiz(
                    material = currentState.sourceMaterial,
                    amount = currentState.questionCount,
                    difficulty = currentState.difficulty
                )
                _uiState.update {
                    it.copy(
                        generationState = QuizGenerationState.Ready(questions),
                        currentQuestionIndex = 0,
                        selectedAnswers = emptyMap(),
                        isSubmitted = false
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Quiz generation timed out after fallback attempt", e)
                _uiState.update {
                    it.copy(
                        generationState = QuizGenerationState.Error(
                            "Generation timed out. Please try again with a shorter passage or fewer questions."
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Quiz generation failed", e)
                _uiState.update {
                    it.copy(
                        generationState = QuizGenerationState.Error(
                            e.localizedMessage ?: e.message ?: "Something went wrong."
                        )
                    )
                }
            }
        }
    }

    fun selectOption(optionIndex: Int) {
        _uiState.update { state ->
            state.copy(
                selectedAnswers = state.selectedAnswers + (state.currentQuestionIndex to optionIndex)
            )
        }
    }

    fun previousQuestion() {
        _uiState.update { state ->
            if (state.currentQuestionIndex > 0) {
                state.copy(currentQuestionIndex = state.currentQuestionIndex - 1)
            } else {
                state
            }
        }
    }

    fun nextOrFinish() {
        _uiState.update { state ->
            val ready = state.generationState as? QuizGenerationState.Ready ?: return@update state
            if (state.currentQuestionIndex < ready.questions.lastIndex) {
                state.copy(currentQuestionIndex = state.currentQuestionIndex + 1)
            } else {
                state.copy(isSubmitted = true)
            }
        }
    }

    fun resetQuiz() {
        _uiState.update {
            it.copy(
                sourceMaterial = "",
                generationState = QuizGenerationState.Idle,
                selectedAnswers = emptyMap(),
                currentQuestionIndex = 0,
                isSubmitted = false
            )
        }
    }
}
