package com.pronunciapp.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pronunciapp.app.data.AppRepository
import com.pronunciapp.app.data.db.FavoriteEntity
import com.pronunciapp.app.tts.TtsManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(application)
    private val tts = TtsManager(application)

    val favorites: StateFlow<List<FavoriteEntity>> = repository.observeFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun play(word: String) = tts.speak(word)

    fun remove(word: String) {
        viewModelScope.launch {
            repository.toggleFavorite(word, currentlyFavorite = true)
        }
    }

    override fun onCleared() {
        tts.shutdown()
        super.onCleared()
    }
}
