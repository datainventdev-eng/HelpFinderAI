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
import com.helpfinder.app.ui.components.RowHint

@Composable
fun SignInScreen(
    onSignIn: () -> Unit,
    onSignUp: () -> Unit
) {
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        LogoBadge(title = "HelpFinder", subtitle = "Find the perfect helper for any task")
        Spacer(modifier = Modifier.height(24.dp))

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
                Text(text = "Email", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_in_email"),
                    value = email.value,
                    onValueChange = { email.value = it },
                    label = { Text("your@email.com") }
                )
                Text(text = "Password", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_in_password"),
                    value = password.value,
                    onValueChange = { password.value = it },
                    label = { Text("••••••••") }
                )
                TextButton(onClick = { }) {
                    Text(text = "Forgot password?")
                }
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_in_button"),
                    onClick = onSignIn
                ) {
                    Text(text = "Sign In")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        RowHint(text = "Don't have an account?", action = "Sign up", onClick = onSignUp)
    }
}
