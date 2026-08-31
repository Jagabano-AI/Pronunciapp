package com.pronunciapp.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pronunciapp.app.data.AppRepository
import com.pronunciapp.app.data.db.ProgressEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ProgressViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(application)

    val progress: StateFlow<ProgressEntity?> = repository.observeProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val favoritesCount: StateFlow<Int> = repository.observeFavoritesCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}
