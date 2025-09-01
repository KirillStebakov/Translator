package com.example.kasperskytask.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.kasperskytask.presentation.FavoritesComponent

@Composable
fun FavoritesScreen(component: FavoritesComponent, modifier: Modifier) {
    val state by component.state.collectAsState()

    LazyColumn {
        items(state.favorites) { word ->
            Row(
                modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${word.text} - ${word.translation}")
                IconButton(onClick = { component.removeFavorite(word) }) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                }
            }
        }
    }
}