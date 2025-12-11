package com.example.taskmanager_app

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddTaskScreen(viewModel: TaskViewModel, goBack: () -> Unit) {

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        Text("Add Task", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = desc,
            onValueChange = { desc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (title.isNotEmpty()) {
                    viewModel.addTask(title, desc)
                    goBack()
                }
            },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Save")
        }
    }
}
