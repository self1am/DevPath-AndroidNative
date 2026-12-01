package com.example.devpath.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devpath.ui.theme.DevPathTheme

/** Screen 7: the quiz result with an animated score ring. */
@Composable
fun QuizResultScreen(
    score: Int,
    total: Int,
    isNewBest: Boolean,
    onRetry: () -> Unit,
    onBackToHome: () -> Unit,
) {
    val fraction = if (total == 0) 0f else score.toFloat() / total

    // Animatable: we start at 0 and animate up to the score when the screen appears.
    // (In @Preview we jump straight to the final value so the ring is visible.)
    val inPreview = LocalInspectionMode.current
    val ringProgress = remember { Animatable(if (inPreview) fraction else 0f) }
    LaunchedEffect(fraction) {
        ringProgress.animateTo(fraction, tween(durationMillis = 1200, easing = FastOutSlowInEasing))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Quiz complete!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        ScoreRing(progress = ringProgress.value, score = score, total = total)

        Spacer(Modifier.height(16.dp))
        AnimatedVisibility(visible = isNewBest, enter = fadeIn() + scaleIn()) {
            AssistChip(
                onClick = {},
                label = { Text("New best score!") },
                leadingIcon = {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, modifier = Modifier.size(AssistChipDefaults.IconSize))
                },
            )
        }
        Spacer(Modifier.height(16.dp))

        Text(
            text = resultMessage(score, total),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(36.dp))

        Button(
            onClick = onRetry,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
        ) { Text("Retry") }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = onBackToHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
        ) { Text("Back to home") }
    }
}

@Composable
private fun ScoreRing(progress: Float, score: Int, total: Int) {
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val ringColor = MaterialTheme.colorScheme.primary
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(200.dp)) {
        // Canvas lets us draw shapes directly: here a grey track and a coloured arc on top.
        Canvas(Modifier.fillMaxSize()) {
            val stroke = Stroke(width = 18.dp.toPx(), cap = StrokeCap.Round)
            drawArc(color = trackColor, startAngle = 0f, sweepAngle = 360f, useCenter = false, style = stroke)
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = stroke,
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$score / $total", style = MaterialTheme.typography.displaySmall)
            Text(
                "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun resultMessage(score: Int, total: Int): String = when {
    score == total -> "Perfect score! You're ready to start building. 🚀"
    score >= total * 0.7 -> "Great job! You know your mobile basics."
    score >= total * 0.4 -> "Good start! Check the Resources tab to fill the gaps."
    else -> "Everyone starts somewhere. Explore the roadmaps and try again!"
}

@Preview(showBackground = true)
@Composable
private fun QuizResultScreenPreview() {
    DevPathTheme {
        Surface {
            QuizResultScreen(score = 8, total = 10, isNewBest = true, onRetry = {}, onBackToHome = {})
        }
    }
}
