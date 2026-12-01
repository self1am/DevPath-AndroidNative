package com.example.devpath.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.devpath.ui.theme.DevPathTheme

/** Screen 1: the first thing students see. */
@Composable
fun WelcomeScreen(onGetStarted: () -> Unit) {
    // `remember` keeps a value across recompositions.
    // `mutableStateOf` makes it observable: changing it redraws the UI that reads it.
    // In @Preview (inspection mode) we start visible so the preview isn't empty.
    val inPreview = LocalInspectionMode.current
    var visible by remember { mutableStateOf(inPreview) }
    LaunchedEffect(Unit) { visible = true } // runs once when the screen appears

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .safeDrawingPadding() // keep content clear of the status and navigation bars
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(Modifier.height(24.dp))
        WelcomeIllustration()
        Spacer(Modifier.height(40.dp))

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 },
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "DevPath",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Your path into mobile dev",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Explore careers, follow a learning roadmap, find the best free resources and test yourself with a quick quiz.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(36.dp))
                Button(
                    onClick = onGetStarted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
                ) {
                    Text("Get started", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** A phone surrounded by little "skill" badges, built only from icons and shapes. */
@Composable
private fun WelcomeIllustration() {
    // A gentle, endless up-and-down float for the phone.
    val transition = rememberInfiniteTransition(label = "float")
    val floatOffset by transition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(tween(2200), RepeatMode.Reverse),
        label = "floatOffset",
    )
    val colors = MaterialTheme.colorScheme

    Box(modifier = Modifier.size(260.dp), contentAlignment = Alignment.Center) {
        // Soft background circles
        Box(
            Modifier
                .size(240.dp)
                .background(colors.primaryContainer.copy(alpha = 0.45f), CircleShape),
        )
        Box(
            Modifier
                .size(170.dp)
                .background(
                    Brush.linearGradient(listOf(colors.primaryContainer, colors.tertiaryContainer)),
                    CircleShape,
                ),
        )

        // The phone
        Surface(
            modifier = Modifier
                .offset(y = floatOffset.dp)
                .size(width = 92.dp, height = 156.dp),
            shape = RoundedCornerShape(20.dp),
            color = colors.primary,
            shadowElevation = 8.dp,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Smartphone,
                    contentDescription = null,
                    tint = colors.onPrimary,
                    modifier = Modifier.size(56.dp),
                )
            }
        }

        // Orbiting skill badges
        OrbitBadge(Icons.Rounded.Code, x = (-96).dp, y = (-64).dp)
        OrbitBadge(Icons.Rounded.Palette, x = 96.dp, y = (-80).dp)
        OrbitBadge(Icons.Rounded.BugReport, x = (-100).dp, y = 70.dp)
        OrbitBadge(Icons.Rounded.RocketLaunch, x = 94.dp, y = 62.dp)
    }
}

@Composable
private fun OrbitBadge(icon: ImageVector, x: Dp, y: Dp) {
    Surface(
        modifier = Modifier
            .offset(x = x, y = y)
            .size(48.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shadowElevation = 4.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

// @Preview lets Android Studio draw this composable in the Design pane, no emulator needed.
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun WelcomeScreenPreview() {
    DevPathTheme { WelcomeScreen(onGetStarted = {}) }
}
