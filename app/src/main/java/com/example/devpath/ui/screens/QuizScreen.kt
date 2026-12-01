package com.example.devpath.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.devpath.data.QuizData
import com.example.devpath.model.QuizQuestion
import com.example.devpath.ui.theme.DevPathTheme
import com.example.devpath.ui.theme.LocalExtraColors

/**
 * Screen 6 (stateful version): gets its state from the QuizViewModel and passes it
 * down to the stateless QuizContent below.
 */
@Composable
fun QuizScreen(
    onFinished: (score: Int, total: Int) -> Unit,
    viewModel: QuizViewModel = viewModel(),
) {
    QuizContent(
        question = viewModel.currentQuestion,
        questionNumber = viewModel.currentIndex + 1,
        totalQuestions = viewModel.questions.size,
        selectedAnswer = viewModel.selectedAnswer,
        isLastQuestion = viewModel.isLastQuestion,
        onAnswerSelected = viewModel::selectAnswer,
        onNext = {
            if (viewModel.isLastQuestion) {
                onFinished(viewModel.score, viewModel.questions.size)
            } else {
                viewModel.nextQuestion()
            }
        },
    )
}

/** Screen 6 (stateless version): just draws what it is given. Perfect for @Preview. */
@Composable
fun QuizContent(
    question: QuizQuestion,
    questionNumber: Int,
    totalQuestions: Int,
    selectedAnswer: Int?,
    isLastQuestion: Boolean,
    onAnswerSelected: (Int) -> Unit,
    onNext: () -> Unit,
) {
    val progress by animateFloatAsState(
        targetValue = questionNumber.toFloat() / totalQuestions,
        label = "quizProgress",
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
    ) {
        Text(
            text = "Question $questionNumber of $totalQuestions",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
        )
        Spacer(Modifier.height(24.dp))

        // AnimatedContent slides the old question out and the new one in.
        AnimatedContent(
            targetState = question,
            transitionSpec = {
                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                    (slideOutHorizontally { -it / 4 } + fadeOut())
            },
            label = "question",
        ) { currentQuestion ->
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(currentQuestion.question, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(4.dp))
                currentQuestion.options.forEachIndexed { index, option ->
                    AnswerOption(
                        text = option,
                        state = answerState(index, selectedAnswer, currentQuestion.correctIndex),
                        enabled = selectedAnswer == null,
                        onClick = { onAnswerSelected(index) },
                    )
                }
            }
        }

        // Feedback appears only after an answer is chosen.
        AnimatedVisibility(
            visible = selectedAnswer != null,
            enter = fadeIn() + expandVertically(),
            exit = ExitTransition.None, // hide instantly so the old feedback never shows on the next question
        ) {
            FeedbackCard(
                isCorrect = selectedAnswer == question.correctIndex,
                explanation = question.explanation,
                modifier = Modifier.padding(top = 20.dp),
            )
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onNext,
            enabled = selectedAnswer != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
        ) {
            Text(if (isLastQuestion) "See my result" else "Next question")
        }
    }
}

private enum class AnswerState { Neutral, Correct, Wrong, Dimmed }

private fun answerState(index: Int, selected: Int?, correct: Int): AnswerState = when {
    selected == null -> AnswerState.Neutral
    index == correct -> AnswerState.Correct
    index == selected -> AnswerState.Wrong
    else -> AnswerState.Dimmed
}

@Composable
private fun AnswerOption(text: String, state: AnswerState, enabled: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val correct = LocalExtraColors.current.correct
    val targetBorder = when (state) {
        AnswerState.Correct -> correct
        AnswerState.Wrong -> colors.error
        else -> colors.outlineVariant
    }
    // animateColorAsState fades between colours instead of jumping.
    val borderColor by animateColorAsState(targetBorder, label = "border")
    val alpha by animateFloatAsState(if (state == AnswerState.Dimmed) 0.5f else 1f, label = "alpha")

    OutlinedCard(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(if (state == AnswerState.Neutral) 1.dp else 2.dp, borderColor),
        colors = CardDefaults.outlinedCardColors(
            disabledContainerColor = colors.surface,
            disabledContentColor = colors.onSurface.copy(alpha = alpha),
        ),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            when (state) {
                AnswerState.Correct -> Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct answer", tint = correct)
                AnswerState.Wrong -> Icon(Icons.Rounded.Cancel, contentDescription = "Your answer", tint = colors.error)
                else -> Unit
            }
        }
    }
}

@Composable
private fun FeedbackCard(isCorrect: Boolean, explanation: String, modifier: Modifier = Modifier) {
    val accent: Color = if (isCorrect) LocalExtraColors.current.correct else MaterialTheme.colorScheme.error
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.12f)),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(
                if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(24.dp),
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    if (isCorrect) "Correct!" else "Not quite",
                    style = MaterialTheme.typography.titleMedium,
                    color = accent,
                )
                Text(explanation, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(showBackground = true, name = "Answered")
@Composable
private fun QuizScreenPreview() {
    DevPathTheme {
        Surface {
            QuizContent(
                question = QuizData.questions[7],
                questionNumber = 8,
                totalQuestions = QuizData.questions.size,
                selectedAnswer = 1,
                isLastQuestion = false,
                onAnswerSelected = {},
                onNext = {},
            )
        }
    }
}
