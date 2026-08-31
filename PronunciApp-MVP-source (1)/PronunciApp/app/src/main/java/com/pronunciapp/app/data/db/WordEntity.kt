package com.pronunciapp.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Una palabra del diccionario local (offline).
 * Se carga una sola vez desde assets/words.json en el primer arranque.
 */
@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey(autoGenerate = false)
    val word: String,
    val meaningEs: String,
    val ipa: String,
    val approx: String,
    val exampleEn: String,
    val exampleEs: String
)
