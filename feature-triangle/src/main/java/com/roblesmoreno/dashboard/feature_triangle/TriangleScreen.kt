package com.roblesmoreno.dashboard.feature_triangle

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roblesmoreno.dashboard.core_ui.components.DashboardHeader

@Composable
fun TriangleScreen(
    onHomeClick: () -> Unit,
    onExitClick: () -> Unit,
    viewModel: TriangleViewModel = viewModel()
) {
    val flights by viewModel.flights.collectAsState()

    Scaffold(
        topBar = {
            DashboardHeader(
                title = "Triangle Feature (Flights)",
                onHomeClick = onHomeClick,
                onExitClick = onExitClick
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(flights) { flight ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Airline: ${flight.airline}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "Flight Number: ${flight.flightNumber}")
                        Text(text = "Route: ${flight.departure.airport} (${flight.departure.city}) -> ${flight.arrival.airport} (${flight.arrival.city})")
                        Text(text = "Duration: ${flight.duration}")
                        Text(text = "Fare Basis Code: ${flight.fareBasisCode}")
                    }
                }
            }
        }
    }
}
