package com.example.kasperskytask.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.kasperskytask.presentation.HistoryComponent

@Composable
fun HistoryScreen(component: HistoryComponent) {
    val state by component.state.collectAsState()

    Column {
        OutlinedTextField(
            value = "",
            onValueChange = { query -> component.search(query) },
            label = { Text("Введите слово") }
        )
        LazyColumn {
            items(state.history) { word ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${word.text} - ${word.translation}")
                    IconButton(onClick = { component.toggleFavorite(word) }) {
                        Icon(
                            if (word.isFavorite) Icons.Filled.Star else Icons.Outlined.Star,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}

