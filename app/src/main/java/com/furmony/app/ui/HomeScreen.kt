package com.furmony.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseUser

private data class Tab(val title: String, val icon: ImageVector)
private val tabs = listOf(
    Tab("Home", Icons.Default.Home), Tab("Updates", Icons.Default.NotificationsNone),
    Tab("Chat", Icons.Default.ChatBubbleOutline), Tab("Communities", Icons.Default.Groups),
    Tab("Settings", Icons.Default.Settings)
)

@Composable
fun FurmonyApp(user: FirebaseUser, onSignOut: () -> Unit) {
    var selected by remember { mutableStateOf("Home") }
    Scaffold(bottomBar = {
        NavigationBar {
            tabs.forEach { tab ->
                NavigationBarItem(selected == tab.title, onClick = { selected = tab.title }, icon = { Icon(tab.icon, tab.title) }, label = { Text(tab.title) })
            }
        }
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            AppHeader(selected)
            when (selected) {
                "Home" -> HomeScreen(user.displayName ?: user.email ?: "Furmony member")
                "Updates" -> UpdatesScreen()
                "Chat" -> FeatureScreen("Chat", "Your conversations will appear here when messaging is configured.")
                "Communities" -> FeatureScreen("Communities", "Discover and join communities when community services are configured.")
                else -> FeatureScreen("Application settings", "Account security and preferences", action = onSignOut)
            }
        }
    }
}

@Composable
fun AppHeader(title: String) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Text("FURMONY", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun HomeScreen(displayName: String) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        item {
            Text("Hello, $displayName", style = MaterialTheme.typography.headlineMedium)
            Text("A welcoming space to connect, create, and share.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(20.dp))
            CommunityCard("Your community starts here", "Community content will appear after backend setup.")
            Spacer(Modifier.height(12.dp))
            CharacterGallery()
        }
    }
}

@Composable
fun UpdatesScreen() {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        UpdateCard("FURMONY is getting ready", "Updates and announcements will be shown here.")
    }
}

@Composable
fun FeatureScreen(title: String, description: String, action: (() -> Unit)? = null) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        if (action != null) Button(onClick = action) { Text("Sign out") }
        Text("This is a UI scaffold; live service functionality requires Firebase project configuration.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun CharacterGallery() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Character gallery", style = MaterialTheme.typography.titleLarge)
        Text("No character assets have been provided yet. Add owner-approved artwork to populate this gallery.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        listOf("Kemono", "Toony", "Mix", "Saurus").forEach { category ->
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Text(category, Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun LoadingScreen() {
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background), verticalArrangement = Arrangement.Center) {
        androidx.compose.material3.CircularProgressIndicator(Modifier.padding(24.dp))
        Text("Preparing FURMONY…", Modifier.padding(horizontal = 24.dp))
    }
}

@Composable
fun CommunityCard(title: String, subtitle: String) = InfoCard(title, subtitle)

@Composable
fun UpdateCard(title: String, subtitle: String) = InfoCard(title, subtitle)

@Composable
fun ProfileCard(name: String, detail: String) = InfoCard(name, detail)

@Composable
fun ChatBubble(message: String, isMine: Boolean) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (isMine) Arrangement.End else Arrangement.Start) {
        Text(message, Modifier.background(if (isMine) MaterialTheme.colorScheme.primary.copy(alpha = .22f) else MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(18.dp)).padding(horizontal = 14.dp, vertical = 10.dp))
    }
}

@Composable
private fun InfoCard(title: String, subtitle: String) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
