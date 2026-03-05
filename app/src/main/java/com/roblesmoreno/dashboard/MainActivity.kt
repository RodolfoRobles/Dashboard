package com.roblesmoreno.dashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.roblesmoreno.dashboard.feature_circle.CircleScreen
import com.roblesmoreno.dashboard.feature_cross.CrossScreen
import com.roblesmoreno.dashboard.feature_square.SquareScreen
import com.roblesmoreno.dashboard.feature_triangle.TriangleScreen
import com.roblesmoreno.dashboard.ui.theme.DashboardTheme
import kotlin.system.exitProcess

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardTheme {
                val navController = rememberNavController()
                val onHomeClick = { navController.navigate("main") {
                    popUpTo("main") { inclusive = true }
                } }
                val onExitClick = { 
                    finish()
                    exitProcess(0)
                }

                NavHost(navController = navController, startDestination = "main") {
                    composable("main") {
                        MainScreen(
                            onIconClick = { route -> navController.navigate(route) },
                            onExitClick = onExitClick
                        )
                    }
                    composable("circle") { CircleScreen(onHomeClick, onExitClick) }
                    composable("square") { SquareScreen(onHomeClick, onExitClick) }
                    composable("triangle") { TriangleScreen(onHomeClick, onExitClick) }
                    composable("cross") { CrossScreen(onHomeClick, onExitClick) }
                }
            }
        }
    }
}

data class DashboardIcon(val route: String, val icon: ImageVector, val label: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onIconClick: (String) -> Unit, onExitClick: () -> Unit) {
    val icons = listOf(
        DashboardIcon("circle", Icons.Default.AccountCircle, "Circle"),
        DashboardIcon("square", Icons.Default.Square, "Square"),
        DashboardIcon("triangle", Icons.Default.ChangeHistory, "Triangle"),
        DashboardIcon("cross", Icons.Default.Close, "Cross")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                actions = {
                    IconButton(onClick = onExitClick) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Exit")
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(icons) { item ->
                Card(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clickable { onIconClick(item.route) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            modifier = Modifier.size(64.dp)
                        )
                        Text(text = item.label, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}
