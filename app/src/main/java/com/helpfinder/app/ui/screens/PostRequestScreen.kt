package com.helpfinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.helpfinder.app.domain.HelpCategory

@Composable
fun PostRequestScreen(
    onBack: () -> Unit,
    onSubmit: (HelpCategory, String, String?) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(HelpCategory.General) }
    var description by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var menuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text(text = "Back") }
        Text(text = "Post a Request", style = MaterialTheme.typography.titleLarge)

        Column {
            Text(text = "Category", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(6.dp))
            Row {
                OutlinedButton(onClick = { menuExpanded = true }) {
                    Text(text = selectedCategory.label)
                }
                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    HelpCategory.entries.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.label) },
                            onClick = {
                                selectedCategory = category
                                menuExpanded = false
                            }
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = description,
            onValueChange = { description = it },
            label = { Text("Describe what you need") },
            minLines = 3
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone (optional)") }
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = description.isNotBlank(),
            onClick = { onSubmit(selectedCategory, description, phone) }
        ) {
            Text(text = "Submit Request")
        }
    }
}
