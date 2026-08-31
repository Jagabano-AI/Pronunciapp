package com.pronunciapp.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Estadísticas de progreso del usuario. Es una tabla de una sola fila (id = 1)
 * que se actualiza cada vez que el usuario busca/escucha una palabra.
 */
@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey
    val id: Int = 1,
    val wordsPracticed: Int = 0,
    val totalSearches: Int = 0,
    val streakDays: Int = 0,
    val lastStudyDateEpochDay: Long = 0L
)
