package com.example.devpath.ui.screens

import android.content.res.Configuration
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devpath.ui.components.IconBadge
import com.example.devpath.ui.theme.DevPathTheme

/**
 * Screen 2: the dashboard.
 *
 * This composable is "stateless": it receives everything it shows as parameters
 * and reports clicks through lambdas. That makes it easy to preview and test.
 */
@Composable
fun HomeScreen(
    bestScore: Int,
    totalQuestions: Int,
    rolesExplored: Int,
    totalRoles: Int,
    onOpenCareers: () -> Unit,
    onOpenResources: () -> Unit,
    onOpenQuiz: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        // ✏️ LIVE DEMO: change this greeting and watch the app update.
        Column {
            Text(
                text = "Hi, future developer 👋",
                style = MaterialTheme.typography.headlineMedium,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "What would you like to explore today?",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        ProgressCard(bestScore, totalQuestions, rolesExplored, totalRoles)

        Text("Jump in", style = MaterialTheme.typography.titleLarge)
        DashboardTile(
            icon = Icons.Rounded.Work,
            title = "Careers",
            subtitle = "$totalRoles mobile roles and how to get there",
            onClick = onOpenCareers,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            DashboardTile(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                title = "Resources",
                subtitle = "Free courses & docs",
                onClick = onOpenResources,
                modifier = Modifier.weight(1f),
            )
            DashboardTile(
                icon = Icons.Rounded.Quiz,
                title = "Quiz",
                subtitle = "10 quick questions",
                onClick = onOpenQuiz,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ProgressCard(bestScore: Int, totalQuestions: Int, rolesExplored: Int, totalRoles: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Your progress", style = MaterialTheme.typography.titleMedium)
            ProgressRow(
                icon = Icons.Rounded.EmojiEvents,
                label = "Quiz best score",
                value = "$bestScore / $totalQuestions",
                fraction = bestScore.toFloat() / totalQuestions,
            )
            ProgressRow(
                icon = Icons.Rounded.Explore,
                label = "Roles explored",
                value = "$rolesExplored / $totalRoles",
                fraction = rolesExplored.toFloat() / totalRoles,
            )
        }
    }
}

@Composable
private fun ProgressRow(icon: ImageVector, label: String, value: String, fraction: Float) {
    // animate*AsState smoothly animates from the old value to the new one.
    val animatedFraction by animateFloatAsState(
        targetValue = fraction.coerceIn(0f, 1f),
        animationSpec = tween(800),
        label = "progress",
    )
    val onPrimary = MaterialTheme.colorScheme.onPrimary
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { animatedFraction },
            modifier = Modifier.fillMaxWidth(),
            color = onPrimary,
            trackColor = onPrimary.copy(alpha = 0.25f),
            drawStopIndicator = {},
        )
    }
}

@Composable
private fun DashboardTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(onClick = onClick, modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large) {
        Column(Modifier.padding(20.dp)) {
            IconBadge(icon = icon)
            Spacer(Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun HomeScreenPreview() {
    DevPathTheme {
        Surface {
            HomeScreen(
                bestScore = 7,
                totalQuestions = 10,
                rolesExplored = 2,
                totalRoles = 5,
                onOpenCareers = {},
                onOpenResources = {},
                onOpenQuiz = {},
            )
        }
    }
}
