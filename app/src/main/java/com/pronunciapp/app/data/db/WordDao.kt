package com.pronunciapp.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface WordDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(words: List<WordEntity>)

    @Query("SELECT COUNT(*) FROM words")
    suspend fun count(): Int

    @Query("SELECT * FROM words WHERE word = :word COLLATE NOCASE LIMIT 1")
    suspend fun findExact(word: String): WordEntity?

    @Query("SELECT * FROM words WHERE word LIKE :prefix || '%' ORDER BY word LIMIT 20")
    suspend fun findByPrefix(prefix: String): List<WordEntity>
}
