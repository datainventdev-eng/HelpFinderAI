package com.helpfinder.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.Image
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.helpfinder.app.domain.Helper
import com.helpfinder.app.domain.Review

@Composable
fun DetailScreen(
    helper: Helper?,
    reviews: List<Review>,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        TextButton(onClick = onBack) { Text(text = "Back") }
        if (helper == null) {
            Text(text = "Helper not found", style = MaterialTheme.typography.titleLarge)
            return
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = helper.photoResId),
                            contentDescription = "Profile photo"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = helper.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = helper.category.label, style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(text = String.format("%.1f★", helper.rating), style = MaterialTheme.typography.bodyLarge)
                }
                Text(text = "Availability: ${helper.availability}", style = MaterialTheme.typography.bodyMedium)
                Text(text = helper.description, style = MaterialTheme.typography.bodyLarge)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${helper.phone}")
                }
                context.startActivity(intent)
            }) {
                Text(text = "Call")
            }
            OutlinedButton(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/${helper.phone.replace("+", "").replace("-", "")}"))
                context.startActivity(intent)
            }) {
                Text(text = "WhatsApp")
            }
            OutlinedButton(onClick = {
                val uri = Uri.parse("geo:${helper.latitude},${helper.longitude}?q=${helper.latitude},${helper.longitude}(${helper.name})")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                context.startActivity(intent)
            }) {
                Text(text = "Directions")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Customer Reviews", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        if (reviews.isEmpty()) {
            Text(text = "No reviews yet.", style = MaterialTheme.typography.bodyMedium)
        } else {
            reviews.forEach { review ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = review.name, style = MaterialTheme.typography.bodyLarge)
                            Text(text = String.format("%.1f★", review.rating), style = MaterialTheme.typography.bodyMedium)
                        }
                        Text(text = review.comment, style = MaterialTheme.typography.bodyMedium)
                        Text(text = review.date, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
