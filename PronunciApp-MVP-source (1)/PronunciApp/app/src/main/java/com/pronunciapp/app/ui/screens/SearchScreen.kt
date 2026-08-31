package com.pronunciapp.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pronunciapp.app.R
import com.pronunciapp.app.viewmodel.WordViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onBack: () -> Unit,
    onWordFound: (String) -> Unit,
    viewModel: WordViewModel = viewModel()
) {
    var query by remember { mutableStateOf("") }
    val suggestions by viewModel.suggestions.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    // Cuando se encuentra la palabra, navegamos al detalle.
    LaunchedEffect(uiState) {
        val state = uiState
        if (state is com.pronunciapp.app.viewmodel.SearchUiState.Found) {
            onWordFound(state.word.word)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_search_word)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    viewModel.onQueryChanged(it)
                },
                label = { Text(stringResource(R.string.search_hint)) },
                trailingIcon = {
                    IconButton(onClick = { viewModel.search(query) }) {
                        Icon(Icons.Filled.Search, contentDescription = null)
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (uiState is com.pronunciapp.app.viewmodel.SearchUiState.NotFound) {
                Spacer(Modifier.height(8.dp))
                Text(
                    stringResource(R.string.search_not_found),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(suggestions) { suggestion ->
                    ListItem(
                        headlineContent = { Text(suggestion.word) },
                        supportingContent = { Text(suggestion.meaningEs) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                query = suggestion.word
                                viewModel.search(suggestion.word)
                            }
                    )
                    Divider()
                }
            }
        }
    }
}
