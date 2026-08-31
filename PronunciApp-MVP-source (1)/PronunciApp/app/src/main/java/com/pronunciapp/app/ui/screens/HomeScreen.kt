package com.pronunciapp.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pronunciapp.app.R

@Composable
fun HomeScreen(
    onNavigateSearch: () -> Unit,
    onNavigateFavorites: () -> Unit,
    onNavigateProgress: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))
        Text(
            text = stringRes(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringRes(R.string.home_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(32.dp))

        HomeActionCard(
            icon = Icons.Filled.Search,
            title = stringRes(R.string.btn_search_word),
            onClick = onNavigateSearch
        )
        HomeActionCard(
            icon = Icons.Filled.Favorite,
            title = stringRes(R.string.btn_favorites),
            onClick = onNavigateFavorites
        )
        HomeActionCard(
            icon = Icons.Filled.BarChart,
            title = stringRes(R.string.btn_progress),
            onClick = onNavigateProgress
        )

        Spacer(Modifier.height(16.dp))
        Divider()
        Spacer(Modifier.height(8.dp))
        Text(
            "Próximamente",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        HomeActionCard(icon = Icons.Filled.RecordVoiceOver, title = stringRes(R.string.btn_practice_soon), onClick = {}, enabled = false)
        HomeActionCard(icon = Icons.Filled.GraphicEq, title = stringRes(R.string.btn_sounds_soon), onClick = {}, enabled = false)
        HomeActionCard(icon = Icons.Filled.ChatBubble, title = stringRes(R.string.btn_phrases_soon), onClick = {}, enabled = false)
        HomeActionCard(icon = Icons.Filled.Style, title = stringRes(R.string.btn_flashcards_soon), onClick = {}, enabled = false)
    }
}

@Composable
private fun HomeActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    ElevatedCard(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(16.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun stringRes(id: Int): String = androidx.compose.ui.res.stringResource(id)
