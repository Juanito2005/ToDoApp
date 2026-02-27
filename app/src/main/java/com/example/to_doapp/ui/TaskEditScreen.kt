package com.example.to_doapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.to_doapp.viewModel.TaskViewModel

@Composable
fun TaskEditScreen(viewModel: TaskViewModel, navController: NavController, taskId: Int) {
    val tasks by viewModel.tasks.collectAsState()

    val taskToEdit = tasks.find { it.id == taskId }

    if (taskToEdit == null) {
        Text("Cargando o tarea no encontrada...")
        return
    }

    var titulo by remember { mutableStateOf(taskToEdit.titulo) }
    var descripcion by remember { mutableStateOf(taskToEdit.descripcion ?: "") }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Editar Tarea", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                enabled = titulo.isNotBlank(),
                onClick = {
                    val desc = descripcion.takeIf { it.isNotBlank() }
                    val updatedTask = taskToEdit.copy(titulo = titulo, descripcion = desc)
                    viewModel.updateTaskDetailed(updatedTask)
                    navController.popBackStack()
                }
            ) {
                Text("Actualizar")
            }

            Button(
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                onClick = {
                    viewModel.deleteTask(taskToEdit)
                    navController.popBackStack()
                }
            ) {
                Text("Eliminar")
            }
        }
    }
}