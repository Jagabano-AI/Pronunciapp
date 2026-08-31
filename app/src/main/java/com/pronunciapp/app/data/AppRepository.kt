package com.pronunciapp.app.data

import android.content.Context
import com.pronunciapp.app.data.db.AppDatabase
import com.pronunciapp.app.data.db.FavoriteEntity
import com.pronunciapp.app.data.db.ProgressEntity
import com.pronunciapp.app.data.db.WordEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.time.LocalDate
import java.time.ZoneOffset

class AppRepository(private val context: Context) {

    private val db = AppDatabase.getInstance(context)
    private val wordDao = db.wordDao()
    private val favoriteDao = db.favoriteDao()
    private val progressDao = db.progressDao()

    /** Carga el diccionario desde assets/words.json solo la primera vez que se abre la app. */
    suspend fun seedDictionaryIfNeeded() = withContext(Dispatchers.IO) {
        if (wordDao.count() > 0) return@withContext

        val json = context.assets.open("words.json").bufferedReader().use { it.readText() }
        val array = JSONArray(json)
        val words = ArrayList<WordEntity>(array.length())
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            words.add(
                WordEntity(
                    word = obj.getString("word"),
                    meaningEs = obj.getString("meaningEs"),
                    ipa = obj.getString("ipa"),
                    approx = obj.getString("approx"),
                    exampleEn = obj.getString("exampleEn"),
                    exampleEs = obj.getString("exampleEs")
                )
            )
        }
        wordDao.insertAll(words)
        progressDao.insertIfAbsent(ProgressEntity())
    }

    suspend fun findWord(query: String): WordEntity? = withContext(Dispatchers.IO) {
        wordDao.findExact(query.trim())
    }

    suspend fun suggestions(prefix: String): List<WordEntity> = withContext(Dispatchers.IO) {
        if (prefix.isBlank()) emptyList() else wordDao.findByPrefix(prefix.trim())
    }

    // ---------------- Favoritos ----------------

    fun observeFavorites(): Flow<List<FavoriteEntity>> = favoriteDao.observeAll()

    fun isFavorite(word: String): Flow<Boolean> = favoriteDao.isFavorite(word)

    suspend fun toggleFavorite(word: String, currentlyFavorite: Boolean) = withContext(Dispatchers.IO) {
        if (currentlyFavorite) {
            favoriteDao.deleteByWord(word)
        } else {
            favoriteDao.insert(FavoriteEntity(word = word, addedAtEpochMillis = System.currentTimeMillis()))
        }
    }

    // ---------------- Progreso ----------------

    fun observeProgress(): Flow<ProgressEntity?> = progressDao.observe()

    fun observeFavoritesCount(): Flow<Int> = favoriteDao.countFlow()

    /** Se llama cada vez que el usuario busca/escucha una palabra. Actualiza racha y contadores. */
    suspend fun registerWordPracticed() = withContext(Dispatchers.IO) {
        val today = LocalDate.now(ZoneOffset.UTC).toEpochDay()
        val current = progressDao.get() ?: ProgressEntity().also { progressDao.insertIfAbsent(it) }

        val newStreak = when {
            current.lastStudyDateEpochDay == today -> current.streakDays
            current.lastStudyDateEpochDay == today - 1 -> current.streakDays + 1
            else -> 1
        }

        progressDao.update(
            current.copy(
                wordsPracticed = current.wordsPracticed + 1,
                totalSearches = current.totalSearches + 1,
                streakDays = newStreak,
                lastStudyDateEpochDay = today
            )
        )
    }
}
