package com.erhanonal.suomyth.storylist.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel
import com.erhanonal.suomyth.common.ui.listscreen.ListScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StoryListScreen(
    onItemClick: (ItemModel) -> Unit
) {
    val viewModel = koinViewModel<StoryListViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.loadStories()
    }

    ListScreen(state, onItemClick)
}
