package com.pronunciapp.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Palabra marcada por el usuario en "Mis palabras". */
@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey(autoGenerate = false)
    val word: String,
    val addedAtEpochMillis: Long
)
