package com.erhanonal.suomyth.storydetail.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailScreen
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun StoryDetailScreen(onBackClick: () -> Unit) {
    val viewModel = koinViewModel<StoryDetailViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.loadStoryDetail()
    }
    ItemDetailScreen(state = state, onBackClick = onBackClick)
}
