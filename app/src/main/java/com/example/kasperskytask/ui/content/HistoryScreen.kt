package com.example.kasperskytask.ui.content

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kasperskytask.presentation.HistoryComponent

@Composable
fun HistoryScreen(component: HistoryComponent, modifier: Modifier) {
    val state by component.state.collectAsState()
    var text by rememberSaveable { mutableStateOf("") }

    Column(modifier.padding(16.dp)) {
        SearchBar(
            text = text,
            onTextChange = {
                text = it
                component.onQueryChange(it)
            },
            isLoading = state.isLoading,
            modifier = modifier
        )

        Spacer(modifier = modifier.height(16.dp))

        LazyColumn {
            items(state.history) { word ->
                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${word.text} - ${word.translation}")
                    IconButton(onClick = { component.toggleFavorite(word) }) {
                        Icon(
                            if (word.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchBar(
    text: String,
    onTextChange: (String) -> Unit,
    isLoading: Boolean,
    modifier: Modifier
) {
    val targetWeight = if (isLoading) 0.85f else 1f
    val animatedWeight by animateFloatAsState(
        targetValue = targetWeight,
        animationSpec = tween(durationMillis = 500),
        label = "WeightAnimation"
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            modifier = modifier.weight(animatedWeight),
            label = { Text("Введите слово") }
        )
        Spacer(modifier = modifier.width(8.dp))
        AnimatedVisibility(visible = isLoading) {
            CircularProgressIndicator(
                modifier = modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        }
    }
}

