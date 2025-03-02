package com.erhanonal.suomyth.poemdetail.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailScreen
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun PoemDetailScreen(onBackClick: () -> Unit) {
    val viewModel = koinViewModel<PoemDetailViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.loadPoemDetail()
    }
    ItemDetailScreen(state = state, onBackClick = onBackClick)
}
