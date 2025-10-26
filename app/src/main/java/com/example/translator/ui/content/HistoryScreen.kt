package com.example.translator.ui.content

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.translator.R
import com.example.translator.collectAsState
import com.example.translator.presentation.HistoryComponent
import com.example.translator.presentation.states.HistoryState
import com.example.translator.presentation.states.SideEffectEvent
import kotlinx.coroutines.launch

@Composable
fun HistoryScreen(
    component: HistoryComponent,
    modifier: Modifier = Modifier,
    snackBarHostState: SnackbarHostState
) {
    val state by component.state.collectAsState(HistoryState())
    var text by rememberSaveable { mutableStateOf("") }

    ErrorMessage(component, snackBarHostState)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp)
    ) {
        SearchBar(
            text = text,
            onTextChange = {
                text = it
                component.onQueryChange(it)
            },
            isLoading = state.isLoading,
            modifier = Modifier
        )

        Spacer(modifier = Modifier.height(8.dp))

        ClearHistory(
            component = component,
            modifier = Modifier
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (state.history.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.empty_history),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        } else {
            WordList(
                component = component,
                state = state,
                modifier = Modifier
            )
        }
    }
}

@Composable
private fun WordList(
    component: HistoryComponent,
    state: HistoryState,
    modifier: Modifier
) {
    val listState = rememberLazyListState()
    LaunchedEffect(state.history.firstOrNull()?.id) {
        if (state.history.isNotEmpty()) {
            listState.animateScrollToItem(0)
        }
    }
    LazyColumn(
        state =  listState,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            top = 8.dp,
            bottom = 8.dp
        ),
    ) {
        items(
            items = state.history,
            key = { it.id }
        ) { word ->
            val density = LocalDensity.current
            val dismissBoxState = remember(word.id, word.isFavorite) {
                SwipeToDismissBoxState(
                    initialValue = SwipeToDismissBoxValue.Settled,
                    density = density,
                    positionalThreshold = { it * 0.5f },
                    confirmValueChange = { value ->
                        if (value == SwipeToDismissBoxValue.StartToEnd && !word.isFavorite) {
                            component.removeWordFromHistory(word)
                            true
                        } else false
                    }
                )
            }
            SwipeToDismissBox(
                state = dismissBoxState,
                backgroundContent = {
                    Box(
                        modifier = modifier
                            .fillMaxSize()
                            .alpha(0.4f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Gray)
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (!word.isFavorite) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = null,
                                tint = Color.Red
                            )
                        }
                    }
                },
                modifier = modifier.animateItem()
            ) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = word.text,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = modifier.height(4.dp))
                            Text(
                                text = word.translation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray
                            )
                        }
                        IconButton(onClick = { component.toggleFavorite(word) }) {
                            Icon(
                                imageVector = if (word.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = stringResource(R.string.toggle_favorite),
                                tint = if (word.isFavorite) Color.Red else Color.Gray
                            )
                        }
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
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            modifier = modifier.weight(animatedWeight),
            label = { Text(stringResource(R.string.query_word)) })

        Spacer(modifier = modifier.width(8.dp))

        AnimatedVisibility(visible = isLoading) {
            CircularProgressIndicator(
                modifier = modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        }
    }
}

@Composable
private fun ClearHistory(component: HistoryComponent, modifier: Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = { component.clearHistory() }) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = stringResource(R.string.clean_history),
                tint = Color.Gray
            )
            Spacer(modifier = modifier.width(4.dp))
            Text(
                text = stringResource(R.string.clean_history),
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun ErrorMessage(component: HistoryComponent, snackBarHostState: SnackbarHostState) {
    val errorNetwork = stringResource(R.string.error_network)
    val errorServer = stringResource(R.string.error_server)
    val errorUnknown = stringResource(R.string.error_unknown)
    val errorMissing = stringResource(R.string.error_missing)
    val scope = rememberCoroutineScope()
    DisposableEffect(component) {
        val disposable = component.event.subscribe { event ->
            val message = when (event) {
                is SideEffectEvent.NetworkError -> errorNetwork
                is SideEffectEvent.ServerError -> errorServer.replace("%1\$d", event.code.toString())
                is SideEffectEvent.UnknownError -> errorUnknown
                SideEffectEvent.WordNotFound -> errorMissing
            }

            scope.launch {
                snackBarHostState.showSnackbar(message)
            }
        }
        onDispose { disposable.dispose() }
    }
}

