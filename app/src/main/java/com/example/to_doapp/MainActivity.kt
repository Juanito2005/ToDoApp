package com.example.to_doapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.to_doapp.data.TaskDatabase
import com.example.to_doapp.data.TaskRepository
import com.example.to_doapp.ui.AppNavigation
import com.example.to_doapp.viewModel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            TaskDatabase::class.java, "todo-database"
        ).build()

        val repository = TaskRepository(db.taskDao())

        // 1. Creamos el Factory
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST") // Esto elimina el mensajito de advertencia que veías
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return TaskViewModel(repository) as T
            }
        }

        // 2. FORMA CORRECTA: Le pedimos a Android que nos dé el ViewModel conectado a esta Activity ('this')
        val viewModel = ViewModelProvider(this, factory).get(TaskViewModel::class.java)

        setContent {
            AppNavigation(viewModel = viewModel)
        }
    }
}