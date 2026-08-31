package com.pronunciapp.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pronunciapp.app.data.AppRepository
import com.pronunciapp.app.data.db.WordEntity
import com.pronunciapp.app.tts.TtsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object NotFound : SearchUiState
    data class Found(val word: WordEntity) : SearchUiState
}

class WordViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(application)
    private val tts = TtsManager(application)

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState

    private val _suggestions = MutableStateFlow<List<WordEntity>>(emptyList())
    val suggestions: StateFlow<List<WordEntity>> = _suggestions

    init {
        viewModelScope.launch {
            repository.seedDictionaryIfNeeded()
        }
    }

    fun onQueryChanged(query: String) {
        viewModelScope.launch {
            _suggestions.value = repository.suggestions(query)
        }
    }

    fun search(query: String) {
        viewModelScope.launch {
            val result = repository.findWord(query)
            if (result != null) {
                _uiState.value = SearchUiState.Found(result)
                repository.registerWordPracticed()
            } else {
                _uiState.value = SearchUiState.NotFound
            }
        }
    }

    fun playNormal(text: String) = tts.speak(text, rate = 1.0f)

    fun playSlow(text: String) = tts.speak(text, rate = 0.5f)

    fun isFavorite(word: String) = repository.isFavorite(word)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun toggleFavorite(word: String, currentlyFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(word, currentlyFavorite)
        }
    }

    override fun onCleared() {
        tts.shutdown()
        super.onCleared()
    }
}
