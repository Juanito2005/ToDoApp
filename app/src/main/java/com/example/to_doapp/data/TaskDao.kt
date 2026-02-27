package com.example.to_doapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Insert
    suspend fun insertarTarea(tarea: TaskEntity)

    @Query("SELECT * FROM tareas ORDER BY completada ASC")
    fun obtenerListaTareas(): Flow<List<TaskEntity>>

    @Update
    suspend fun actualizarTarea(tarea: TaskEntity)

    @Delete
    suspend fun borrarTarea(tarea: TaskEntity)
}