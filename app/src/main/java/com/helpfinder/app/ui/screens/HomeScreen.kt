package com.helpfinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import com.helpfinder.app.domain.HelpCategory
import com.helpfinder.app.ui.viewmodel.AppUiState

@Composable
fun HomeScreen(
    state: AppUiState,
    onQueryChange: (String) -> Unit,
    onCategorySelected: (HelpCategory?) -> Unit,
    onFindNearby: () -> Unit,
    onPostRequest: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(0.dp)
    ) {
        // TODO: PR test comment (remove later).
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Find Your Perfect Helper",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    IconButton(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                Text(
                    text = "Connect with skilled professionals in your area",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(MaterialTheme.colorScheme.background)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.query,
                        onValueChange = onQueryChange,
                        label = { Text("What service do you need?") }
                    )
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = "New York, NY",
                        onValueChange = {},
                        enabled = false,
                        label = { Text("Location") }
                    )
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onFindNearby
                    ) {
                        Text(text = "Search Helpers")
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Browse by Category", style = MaterialTheme.typography.titleLarge)
            if (state.selectedCategory != null) {
                OutlinedButton(onClick = { onCategorySelected(null) }) {
                    Text(text = "Clear")
                }
            }
            val gridCategories = listOf(
                HelpCategory.General,
                HelpCategory.Plumber,
                HelpCategory.Electrician,
                HelpCategory.Cleaning,
                HelpCategory.Carpentry,
                HelpCategory.Painting,
                HelpCategory.Moving,
                HelpCategory.Gardening
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(220.dp)
            ) {
                items(gridCategories) { category ->
                    val selected = state.selectedCategory == category
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .border(
                                width = 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .background(if (selected) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.background)
                            .padding(vertical = 14.dp)
                            .fillMaxWidth()
                            .clickable { onCategorySelected(category) },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(text = categoryIcon(category), style = MaterialTheme.typography.titleLarge)
                        Text(text = category.label, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Text(
                text = "Find all helpers",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onFindNearby() },
                textDecoration = TextDecoration.Underline
            )

            if (!state.hasLocationPermission) {
                Text(
                    text = "Location permission is off. Nearby sorting may be limited.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

private fun categoryIcon(category: HelpCategory): String {
    return when (category) {
        HelpCategory.General -> "🔎"
        HelpCategory.Plumber -> "🪠"
        HelpCategory.Electrician -> "⚡"
        HelpCategory.CarHelp -> "🚗"
        HelpCategory.Medical -> "🩺"
        HelpCategory.Delivery -> "📦"
        HelpCategory.Tutoring -> "📚"
        HelpCategory.Emergency -> "🚨"
        HelpCategory.Cleaning -> "🧼"
        HelpCategory.Carpentry -> "🪚"
        HelpCategory.Painting -> "🎨"
        HelpCategory.Moving -> "📦"
        HelpCategory.Gardening -> "🌿"
        HelpCategory.TechSupport -> "🖥️"
    }
}
