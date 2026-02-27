package com.example.to_doapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var titulo: String,
    var descripcion: String?,
    var completada: Boolean = false
)