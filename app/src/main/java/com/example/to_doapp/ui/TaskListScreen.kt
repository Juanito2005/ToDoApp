package com.example.to_doapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.to_doapp.viewModel.TaskViewModel

@Composable
fun TaskListScreen(viewModel: TaskViewModel, navController: NavController) {
    val tasks by viewModel.tasks.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("task_add") }) {
                Text("+")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues).fillMaxSize()
        ) {
            items(tasks) { task ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Checkbox(
                        checked = task.completada,
                        onCheckedChange = { viewModel.toggleTaskCompletion(task) }
                    )

                    Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                        Text(text = task.titulo, style = MaterialTheme.typography.titleLarge)
                        if (!task.descripcion.isNullOrEmpty()) {
                            Text(text = task.descripcion!!)
                        }
                    }

                    Button(onClick = { navController.navigate("task_edit/${task.id}") }) {
                        Text("Editar")
                    }
                }
            }
        }
    }
}