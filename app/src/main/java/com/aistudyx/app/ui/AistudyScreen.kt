package com.aistudyx.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aistudyx.app.R
import com.aistudyx.app.model.QuizDifficulty
import com.aistudyx.app.model.QuizGenerationState
import com.aistudyx.app.model.QuizQuestion
import com.aistudyx.app.model.QuizScreenState
import com.aistudyx.app.ui.theme.AistudyColors

@Composable
fun AistudyScreen(
    viewModel: QuizViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AistudyContent(
        uiState = uiState,
        onSourceChange = viewModel::updateSourceMaterial,
        onCountChange = viewModel::updateQuestionCount,
        onDifficultySelect = viewModel::updateDifficulty,
        onGenerateClick = viewModel::generateQuiz,
        onSelectOption = viewModel::selectOption,
        onPreviousClick = viewModel::previousQuestion,
        onNextOrFinishClick = viewModel::nextOrFinish,
        onResetQuiz = viewModel::resetQuiz
    )
}

@Composable
fun AistudyContent(
    uiState: QuizScreenState,
    onSourceChange: (String) -> Unit,
    onCountChange: (Float) -> Unit,
    onDifficultySelect: (QuizDifficulty) -> Unit,
    onGenerateClick: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onPreviousClick: () -> Unit,
    onNextOrFinishClick: () -> Unit,
    onResetQuiz: () -> Unit
) {
    val isLoading = uiState.generationState is QuizGenerationState.Loading
    val readyQuestions = (uiState.generationState as? QuizGenerationState.Ready)?.questions.orEmpty()
    val errorMessage = (uiState.generationState as? QuizGenerationState.Error)?.message

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(
                        AistudyColors.GradientTop,
                        AistudyColors.GradientMid,
                        AistudyColors.GradientBottom
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                BrandHeader()

                HeroSection()

                StudyMaterialPanel(
                    sourceMaterial = uiState.sourceMaterial,
                    questionCount = uiState.questionCount,
                    difficulty = uiState.difficulty,
                    isLoading = isLoading,
                    errorMessage = errorMessage,
                    onSourceChange = onSourceChange,
                    onCountChange = onCountChange,
                    onDifficultySelect = onDifficultySelect,
                    onGenerateClick = onGenerateClick
                )

                AnimatedVisibility(visible = readyQuestions.isNotEmpty()) {
                    QuizPanel(
                        questions = readyQuestions,
                        currentIndex = uiState.currentQuestionIndex,
                        selectedAnswers = uiState.selectedAnswers,
                        isSubmitted = uiState.isSubmitted,
                        onSelectOption = onSelectOption,
                        onPreviousClick = onPreviousClick,
                        onNextOrFinishClick = onNextOrFinishClick,
                        onResetQuiz = onResetQuiz
                    )
                }

                FooterSection()
            }
        }
    }
}

@Composable
private fun BrandHeader() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            color = AistudyColors.Violet.copy(alpha = 0.18f),
            shape = RoundedCornerShape(15.dp)
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = stringResource(R.string.brand_icon_cd),
                tint = AistudyColors.Violet,
                modifier = Modifier
                    .padding(12.dp)
                    .size(25.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(
                text = stringResource(R.string.brand_title),
                style = MaterialTheme.typography.headlineSmall,
                color = AistudyColors.Soft
            )
            Text(
                text = stringResource(R.string.brand_subtitle),
                color = AistudyColors.Cyan,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.weight(1f))
        Text(
            text = stringResource(R.string.brand_badge),
            color = AistudyColors.Violet,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun HeroSection() {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(
            text = stringResource(R.string.hero_title_line_1),
            color = AistudyColors.Soft,
            style = MaterialTheme.typography.displaySmall
        )
        Text(
            text = stringResource(R.string.hero_title_line_2),
            color = AistudyColors.Violet,
            style = MaterialTheme.typography.displaySmall
        )
        Text(
            text = stringResource(R.string.hero_subtitle),
            color = AistudyColors.Soft.copy(alpha = 0.72f),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun StudyMaterialPanel(
    sourceMaterial: String,
    questionCount: Int,
    difficulty: QuizDifficulty,
    isLoading: Boolean,
    errorMessage: String?,
    onSourceChange: (String) -> Unit,
    onCountChange: (Float) -> Unit,
    onDifficultySelect: (QuizDifficulty) -> Unit,
    onGenerateClick: () -> Unit
) {
    GlassPanel {
        Text(
            text = stringResource(R.string.study_material_label),
            color = AistudyColors.Cyan,
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = sourceMaterial,
            onValueChange = onSourceChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 150.dp)
                .testTag("study_material_input"),
            placeholder = {
                Text(
                    text = stringResource(R.string.study_material_placeholder),
                    color = AistudyColors.Soft.copy(alpha = 0.4f)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = AistudyColors.Soft,
                unfocusedTextColor = AistudyColors.Soft,
                focusedBorderColor = AistudyColors.Violet,
                unfocusedBorderColor = Color.White.copy(alpha = 0.18f),
                cursorColor = AistudyColors.Cyan
            ),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(14.dp))
        Text(
            text = stringResource(R.string.question_count_label, questionCount),
            color = AistudyColors.Soft,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
        Slider(
            value = questionCount.toFloat(),
            onValueChange = onCountChange,
            valueRange = 5f..20f,
            steps = 14,
            modifier = Modifier.testTag("question_count_slider"),
            colors = SliderDefaults.colors(
                thumbColor = AistudyColors.Violet,
                activeTrackColor = AistudyColors.Violet
            )
        )
        Text(
            text = stringResource(R.string.difficulty_label),
            color = AistudyColors.Soft,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            QuizDifficulty.entries.forEach { item ->
                val label = when (item) {
                    QuizDifficulty.EASY -> stringResource(R.string.difficulty_easy)
                    QuizDifficulty.MIXED -> stringResource(R.string.difficulty_mixed)
                    QuizDifficulty.HARD -> stringResource(R.string.difficulty_hard)
                }
                FilterChip(
                    selected = difficulty == item,
                    onClick = { onDifficultySelect(item) },
                    label = { Text(label) },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("difficulty_chip_${item.name.lowercase()}"),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AistudyColors.Violet.copy(alpha = 0.28f),
                        selectedLabelColor = AistudyColors.Soft,
                        labelColor = AistudyColors.Soft.copy(alpha = 0.8f)
                    )
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Button(
            onClick = onGenerateClick,
            enabled = sourceMaterial.isNotBlank() && !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("generate_quiz_button"),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AistudyColors.Violet,
                contentColor = Color.White,
                disabledContainerColor = AistudyColors.Violet.copy(alpha = 0.35f),
                disabledContentColor = Color.White.copy(alpha = 0.6f)
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.generating_quiz_status),
                    fontWeight = FontWeight.SemiBold
                )
            } else {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.generate_quiz_cta),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
        if (!errorMessage.isNullOrBlank()) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = errorMessage,
                color = AistudyColors.ErrorRose,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.testTag("generation_error_text")
            )
        }
    }
}

@Composable
private fun QuizPanel(
    questions: List<QuizQuestion>,
    currentIndex: Int,
    selectedAnswers: Map<Int, Int>,
    isSubmitted: Boolean,
    onSelectOption: (Int) -> Unit,
    onPreviousClick: () -> Unit,
    onNextOrFinishClick: () -> Unit,
    onResetQuiz: () -> Unit
) {
    val safeIndex = currentIndex.coerceIn(0, questions.lastIndex)

    GlassPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.your_quiz_label),
                color = AistudyColors.Cyan,
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = stringResource(R.string.quiz_progress_format, safeIndex + 1, questions.size),
                color = AistudyColors.Soft.copy(alpha = 0.65f),
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.height(14.dp))

        if (!isSubmitted) {
            val q = questions[safeIndex]
            Text(
                text = q.question,
                color = AistudyColors.Soft,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.testTag("quiz_question_text")
            )
            Spacer(Modifier.height(14.dp))
            q.options.forEachIndexed { index, option ->
                val isSelected = selectedAnswers[safeIndex] == index
                val shape = RoundedCornerShape(13.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(shape)
                        .background(
                            if (isSelected) AistudyColors.Violet.copy(alpha = 0.22f)
                            else AistudyColors.OptionFill,
                            shape
                        )
                        .border(
                            width = 1.dp,
                            color = if (isSelected) AistudyColors.Violet else AistudyColors.OptionBorder,
                            shape = shape
                        )
                        .minimumInteractiveComponentSize()
                        .clickable { onSelectOption(index) }
                        .padding(14.dp)
                        .testTag("quiz_option_$index"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${'A' + index}",
                        color = AistudyColors.Cyan,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = option,
                        color = AistudyColors.Soft,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = onPreviousClick,
                    enabled = safeIndex > 0,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("previous_question_button")
                ) {
                    Text(stringResource(R.string.previous_button))
                }
                Button(
                    onClick = onNextOrFinishClick,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("next_or_finish_button")
                ) {
                    Text(
                        text = if (safeIndex == questions.lastIndex) {
                            stringResource(R.string.finish_button)
                        } else {
                            stringResource(R.string.next_button)
                        }
                    )
                }
            }
        } else {
            val score = questions.indices.count { selectedAnswers[it] == questions[it].answer }
            Text(
                text = stringResource(R.string.score_format, score, questions.size),
                color = AistudyColors.Violet,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.testTag("quiz_score_text")
            )
            Text(
                text = stringResource(R.string.review_subtitle),
                color = AistudyColors.Soft.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(14.dp))
            questions.forEachIndexed { i, q ->
                val correct = selectedAnswers[i] == q.answer
                Text(
                    text = "${i + 1}. ${q.question}",
                    color = AistudyColors.Soft,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stringResource(
                        R.string.correct_answer_format,
                        q.options.getOrNull(q.answer) ?: "—"
                    ),
                    color = AistudyColors.Cyan,
                    style = MaterialTheme.typography.bodySmall
                )
                if (q.explanation.isNotBlank()) {
                    Text(
                        text = q.explanation,
                        color = AistudyColors.Soft.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Text(
                    text = if (correct) {
                        stringResource(R.string.your_answer_correct)
                    } else {
                        stringResource(R.string.your_answer_incorrect)
                    },
                    color = if (correct) AistudyColors.SuccessGreen else AistudyColors.IncorrectCoral,
                    fontSize = 11.sp
                )
                Spacer(Modifier.height(12.dp))
            }
            OutlinedButton(
                onClick = onResetQuiz,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("create_another_quiz_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = stringResource(R.string.refresh_icon_cd)
                )
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.create_another_quiz))
            }
        }
    }
}

@Composable
private fun FooterSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = stringResource(R.string.footer_icon_cd),
            tint = AistudyColors.Cyan,
            modifier = Modifier.size(14.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = stringResource(R.string.footer_tagline),
            color = AistudyColors.Soft.copy(alpha = 0.45f),
            fontSize = 10.sp
        )
    }
}

@Composable
fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AistudyColors.GlassFill, shape)
            .border(1.dp, AistudyColors.GlassBorder, shape)
            .padding(17.dp),
        content = content
    )
}
