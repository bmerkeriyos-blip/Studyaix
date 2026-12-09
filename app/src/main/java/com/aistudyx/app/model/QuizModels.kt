package com.aistudyx.app.model

enum class QuizDifficulty(val label: String) {
    EASY("Easy"),
    MIXED("Mixed"),
    HARD("Hard")
}

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

sealed interface QuizGenerationState {
    data object Idle : QuizGenerationState
    data object Loading : QuizGenerationState
    data class Ready(val questions: List<QuizQuestion>) : QuizGenerationState
    data class Error(val message: String) : QuizGenerationState
}

data class QuizScreenState(
    val sourceMaterial: String = "",
    val questionCount: Int = 8,
    val difficulty: QuizDifficulty = QuizDifficulty.MIXED,
    val generationState: QuizGenerationState = QuizGenerationState.Idle,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val currentQuestionIndex: Int = 0,
    val isSubmitted: Boolean = false
)
