package com.roblesmoreno.dashboard.feature_cross

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.roblesmoreno.dashboard.core_ui.components.DashboardHeader

@Composable
fun CrossScreen(
    onHomeClick: () -> Unit,
    onExitClick: () -> Unit
) {
    Scaffold(
        topBar = {
            DashboardHeader(
                title = "Cross Feature",
                onHomeClick = onHomeClick,
                onExitClick = onExitClick
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Hello World")
        }
    }
}
