package com.example.devpath.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PhoneIphone
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.devpath.data.ResourcesData
import com.example.devpath.model.LearningResource
import com.example.devpath.model.ResourceCategory
import com.example.devpath.ui.components.IconBadge
import com.example.devpath.ui.components.SectionHeader
import com.example.devpath.ui.components.TechChip
import com.example.devpath.ui.theme.DevPathTheme

/** Screen 5: learning resources with category filters. */
@Composable
fun ResourcesScreen(resources: List<LearningResource>) {
    val context = LocalContext.current

    // rememberSaveable is like remember, but the value also survives rotation.
    // null means "All".
    var selectedCategory by rememberSaveable { mutableStateOf<ResourceCategory?>(null) }

    // This line re-runs on every recomposition, so the list is always up to date
    // with the selected chip.
    val visibleResources = resources.filter { selectedCategory == null || it.category == selectedCategory }

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        SectionHeader(
            title = "Learning resources",
            subtitle = "Free and low-cost, from the people who make the tools.",
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp),
        )
        Spacer(Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("All") },
                )
            }
            items(ResourceCategory.entries) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category.label) },
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(visibleResources, key = { it.url }) { resource ->
                ResourceCard(
                    resource = resource,
                    // animateItem() fades/slides items in and out when the filter changes.
                    modifier = Modifier.animateItem(),
                    onClick = {
                        // An implicit Intent: "please VIEW this URL" — Android picks the browser.
                        val intent = Intent(Intent.ACTION_VIEW, resource.url.toUri())
                        try {
                            context.startActivity(intent)
                        } catch (e: ActivityNotFoundException) {
                            Toast.makeText(context, "No browser found", Toast.LENGTH_SHORT).show()
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun ResourceCard(resource: LearningResource, onClick: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(onClick = onClick, modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            IconBadge(icon = resource.category.icon(), size = 44.dp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(resource.title, style = MaterialTheme.typography.titleMedium)
                Text(
                    resource.provider,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    resource.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                TechChip(if (resource.isFree) "Free" else "Free plan / low-cost")
            }
            Icon(
                Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = "Open in browser",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

private fun ResourceCategory.icon(): ImageVector = when (this) {
    ResourceCategory.Android -> Icons.Rounded.Android
    ResourceCategory.IOS -> Icons.Rounded.PhoneIphone
    ResourceCategory.Flutter -> Icons.Rounded.Devices
    ResourceCategory.Testing -> Icons.Rounded.BugReport
    ResourceCategory.Design -> Icons.Rounded.Palette
}

@Preview(showBackground = true)
@Composable
private fun ResourcesScreenPreview() {
    DevPathTheme {
        Surface { ResourcesScreen(resources = ResourcesData.resources) }
    }
}
