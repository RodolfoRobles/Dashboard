package com.roblesmoreno.dashboard.core_ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardHeader(
    title: String,
    onHomeClick: () -> Unit,
    onExitClick: () -> Unit
) {
    TopAppBar(
        title = { Text(text = title) },
        navigationIcon = {
            IconButton(onClick = onHomeClick) {
                Icon(imageVector = Icons.Default.Home, contentDescription = "Home")
            }
        },
        actions = {
            IconButton(onClick = onExitClick) {
                Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "Exit")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    )
}
