package com.example.devpath.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devpath.data.RolesData
import com.example.devpath.model.RoadmapStep
import com.example.devpath.model.Role
import com.example.devpath.ui.components.IconBadge
import com.example.devpath.ui.components.SectionHeader
import com.example.devpath.ui.components.TechChip
import com.example.devpath.ui.components.sharedElementModifier
import com.example.devpath.ui.theme.DevPathTheme

/** Screen 4: everything about one role. */
@Composable
fun RoleDetailScreen(role: Role, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            // Header: the icon and title share keys with the card on the Careers list.
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                IconBadge(
                    icon = role.icon,
                    size = 88.dp,
                    modifier = sharedElementModifier("role-icon-${role.id}"),
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = role.title,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    modifier = sharedElementModifier("role-title-${role.id}"),
                )
                Spacer(Modifier.height(12.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    role.keyTech.forEach { TechChip(it) }
                }
            }

            Column {
                SectionHeader("What they do")
                Spacer(Modifier.height(8.dp))
                Text(role.whatTheyDo, style = MaterialTheme.typography.bodyLarge)
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader("Core skills")
                role.coreSkills.forEach { skill ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(skill, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }

            Column {
                SectionHeader("Learning roadmap", subtitle = "From beginner to job-ready")
                Spacer(Modifier.height(16.dp))
                role.roadmap.forEachIndexed { index, step ->
                    TimelineStep(
                        number = index + 1,
                        step = step,
                        isLast = index == role.roadmap.lastIndex,
                        label = when (index) {
                            0 -> "Beginner"
                            role.roadmap.lastIndex -> "Job-ready"
                            else -> null
                        },
                    )
                }
            }

            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Portfolio project ideas", style = MaterialTheme.typography.titleMedium)
                    }
                    role.projectIdeas.forEach { idea ->
                        Text("•  $idea", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

/** One step of the vertical timeline: a numbered dot, a connecting line, and the text. */
@Composable
private fun TimelineStep(number: Int, step: RoadmapStep, isLast: Boolean, label: String?) {
    val colors = MaterialTheme.colorScheme
    // IntrinsicSize.Min makes the row as tall as its text, so the line can fill that height.
    Row(Modifier.height(IntrinsicSize.Min)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(colors.primary, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text("$number", color = colors.onPrimary, style = MaterialTheme.typography.labelLarge)
            }
            if (!isLast) {
                Box(
                    Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(colors.primary.copy(alpha = 0.3f)),
                )
            }
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.padding(bottom = if (isLast) 0.dp else 20.dp)) {
            if (label != null) {
                Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = colors.primary)
            }
            Text(step.title, style = MaterialTheme.typography.titleMedium)
            Text(step.detail, style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true, heightDp = 1400)
@Composable
private fun RoleDetailScreenPreview() {
    DevPathTheme { RoleDetailScreen(role = RolesData.roles.first(), onBack = {}) }
}
