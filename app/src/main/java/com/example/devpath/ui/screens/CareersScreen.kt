package com.example.devpath.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devpath.data.RolesData
import com.example.devpath.model.Role
import com.example.devpath.ui.components.RoleCard
import com.example.devpath.ui.components.SectionHeader
import com.example.devpath.ui.theme.DevPathTheme

/** Screen 3: the list of mobile career roles. */
@Composable
fun CareersScreen(roles: List<Role>, onRoleClick: (Role) -> Unit) {
    // LazyColumn only creates the items that are visible on screen, like RecyclerView.
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            SectionHeader(
                title = "Mobile careers",
                subtitle = "Tap a role to see its skills and a step-by-step roadmap.",
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }
        items(roles, key = { it.id }) { role ->
            RoleCard(role = role, onClick = { onRoleClick(role) })
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CareersScreenPreview() {
    DevPathTheme {
        Surface { CareersScreen(roles = RolesData.roles, onRoleClick = {}) }
    }
}
