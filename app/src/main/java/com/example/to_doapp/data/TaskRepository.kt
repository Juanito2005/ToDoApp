package com.example.to_doapp.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    fun getAllTasks(): Flow<List<TaskEntity>> {
        return taskDao.obtenerListaTareas()
    }

    // "Suspend" es la palabra usada para ejecutar en segundo plano y asi evitar
    // congelar la pantalla
    suspend fun insertTask(task: TaskEntity) {
        taskDao.insertarTarea(task)
    }

    suspend fun updateTask(task: TaskEntity) {
        taskDao.actualizarTarea(task)
    }

    suspend fun deleteTask(task: TaskEntity) {
        taskDao.borrarTarea(task)
    }
}