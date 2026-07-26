package com.example.myapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SettingsScreen(navController: NavController) {
    var darkModeEnabled by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var soundEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = { Text("Settings") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Display Settings
            Text(
                text = "Display",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            SettingItem(
                icon = Icons.Default.DarkMode,
                title = "Dark Mode",
                description = "Enable dark theme",
                isToggle = true,
                value = darkModeEnabled,
                onToggle = { darkModeEnabled = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Notification Settings
            Text(
                text = "Notifications",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp, top = 16.dp)
            )

            SettingItem(
                icon = Icons.Default.Notifications,
                title = "Push Notifications",
                description = "Receive app notifications",
                isToggle = true,
                value = notificationsEnabled,
                onToggle = { notificationsEnabled = it }
            )

            SettingItem(
                icon = Icons.Default.VolumeUp,
                title = "Sound",
                description = "Play notification sounds",
                isToggle = true,
                value = soundEnabled,
                onToggle = { soundEnabled = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Privacy Settings
            Text(
                text = "Privacy & Security",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp, top = 16.dp)
            )

            SettingItem(
                icon = Icons.Default.Lock,
                title = "Privacy Policy",
                description = "Read our privacy policy",
                isToggle = false,
                onClick = { }
            )

            SettingItem(
                icon = Icons.Default.Security,
                title = "Two-Factor Authentication",
                description = "Enable additional security",
                isToggle = false,
                onClick = { }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // About Settings
            Text(
                text = "About",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp, top = 16.dp)
            )

            SettingItem(
                icon = Icons.Default.Info,
                title = "App Version",
                description = "v1.0.0",
                isToggle = false,
                onClick = { }
            )

            SettingItem(
                icon = Icons.Default.HelpOutline,
                title = "Help & Support",
                description = "Get help and support",
                isToggle = false,
                onClick = { }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Logout Button
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Logout", color = MaterialTheme.colorScheme.onError)
            }
        }
    }
}

@Composable
fun SettingItem(
    icon: androidx.compose.material.icons.Types.VectorAsset,
    title: String,
    description: String,
    isToggle: Boolean = false,
    value: Boolean = false,
    onToggle: (Boolean) -> Unit = { },
    onClick: () -> Unit = { }
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (isToggle) {
                Switch(
                    checked = value,
                    onCheckedChange = onToggle
                )
            } else {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
