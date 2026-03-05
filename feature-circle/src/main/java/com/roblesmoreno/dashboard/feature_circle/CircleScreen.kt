package com.roblesmoreno.dashboard.feature_circle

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
fun CircleScreen(
    onHomeClick: () -> Unit,
    onExitClick: () -> Unit,
    viewModel: ContactViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    val contacts by viewModel.contacts.collectAsState()

    Scaffold(
        topBar = {
            DashboardHeader(
                title = "Circle Feature (Contacts)",
                onHomeClick = onHomeClick,
                onExitClick = onExitClick
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            TextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            TextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            TextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    if (name.isNotBlank() && email.isNotBlank() && phone.isNotBlank()) {
                        viewModel.addContact(name, email, phone)
                        name = ""; email = ""; phone = ""
                    }
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Save Contact")
            }

            Divider(modifier = Modifier.padding(vertical = 16.dp))

            LazyColumn {
                items(contacts) { contact ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(text = "Name: ${contact.name}", style = MaterialTheme.typography.bodyLarge)
                            Text(text = "Email: ${contact.email}")
                            Text(text = "Phone: ${contact.phone}")
                        }
                    }
                }
            }
        }
    }
}
