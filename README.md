# AISTUDY X

A native Android study companion built with Kotlin, Jetpack Compose, Material 3, and Firebase AI Logic.

## Features
- Paste study notes, lessons, or textbook extracts
- Configure question count (5–20) and difficulty (`Easy`, `Mixed`, `Hard`)
- Generate structured 4-option multiple-choice quizzes powered by Gemini via Firebase AI Logic (no client API key required)
- Interactive quiz navigation (`Previous`, `Next`, `Finish`) with selection highlighting
- Score summary with full answer review and explanations

## Architecture
- `com.aistudyx.app.MainActivity`: Edge-to-edge entry point configuring Firebase App Check before rendering Compose UI
- `com.aistudyx.app.ai.GeminiQuizRepository`: Streaming structured JSON quiz generation using `gemini-4-hydrogen` with automatic failover to `gemini-3.5-flash-lite`
- `com.aistudyx.app.ui.QuizViewModel`: Coroutine-safe `StateFlow` state management
- `com.aistudyx.app.ui.AistudyScreen`: Dark glass-inspired Jetpack Compose UI
