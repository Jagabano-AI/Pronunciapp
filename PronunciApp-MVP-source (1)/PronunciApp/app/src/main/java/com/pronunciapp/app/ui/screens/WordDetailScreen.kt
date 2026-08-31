package com.pronunciapp.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pronunciapp.app.R
import com.pronunciapp.app.data.db.WordEntity
import com.pronunciapp.app.viewmodel.SearchUiState
import com.pronunciapp.app.viewmodel.WordViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordDetailScreen(
    word: String,
    onBack: () -> Unit,
    viewModel: WordViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isFavorite by viewModel.isFavorite(word).collectAsState()

    LaunchedEffect(word) {
        viewModel.search(word)
    }

    val entity = (uiState as? SearchUiState.Found)?.word

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(word) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleFavorite(word, isFavorite) }) {
                        Icon(
                            if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (entity == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            WordDetailContent(
                entity = entity,
                modifier = Modifier.padding(padding),
                onPlayNormal = { viewModel.playNormal(entity.word) },
                onPlaySlow = { viewModel.playSlow(entity.word) }
            )
        }
    }
}

@Composable
private fun WordDetailContent(
    entity: WordEntity,
    modifier: Modifier = Modifier,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(entity.word, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(entity.ipa, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)

        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = onPlayNormal) {
                Icon(Icons.Filled.VolumeUp, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.btn_play_normal))
            }
            OutlinedButton(onClick = onPlaySlow) {
                Icon(Icons.Filled.SlowMotionVideo, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.btn_play_slow))
            }
        }

        Spacer(Modifier.height(24.dp))
        InfoRow(stringResource(R.string.label_meaning), entity.meaningEs)
        InfoRow(stringResource(R.string.label_approx), entity.approx)
        InfoRow(stringResource(R.string.label_ipa), entity.ipa)

        Spacer(Modifier.height(16.dp))
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text(stringResource(R.string.label_example), style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(6.dp))
                Text(entity.exampleEn, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(4.dp))
                Text(
                    entity.exampleEs,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(160.dp))
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
