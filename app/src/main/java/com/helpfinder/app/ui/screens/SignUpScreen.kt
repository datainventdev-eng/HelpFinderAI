package com.helpfinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.helpfinder.app.ui.components.LogoBadge

@Composable
fun SignUpScreen(
    onBack: () -> Unit,
    onCreateAccount: () -> Unit
) {
    val fullName = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }
    val phone = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val confirmPassword = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextButton(
            modifier = Modifier.testTag("sign_up_back"),
            onClick = onBack
        ) { Text(text = "Back") }
        LogoBadge(title = "Create Account", subtitle = "Join HelpFinder today")
        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "Full Name", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_full_name"),
                    value = fullName.value,
                    onValueChange = { fullName.value = it },
                    label = { Text("John Doe") }
                )
                Text(text = "Email", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_email"),
                    value = email.value,
                    onValueChange = { email.value = it },
                    label = { Text("your@email.com") }
                )
                Text(text = "Phone Number", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_phone"),
                    value = phone.value,
                    onValueChange = { phone.value = it },
                    label = { Text("+1 (555) 123-4567") }
                )
                Text(text = "Password", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_password"),
                    value = password.value,
                    onValueChange = { password.value = it },
                    label = { Text("••••••••") }
                )
                Text(text = "Confirm Password", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_confirm_password"),
                    value = confirmPassword.value,
                    onValueChange = { confirmPassword.value = it },
                    label = { Text("••••••••") }
                )
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_up_create_account"),
                    onClick = onCreateAccount
                ) {
                    Text(text = "Create Account")
                }
            }
        }
    }
}
