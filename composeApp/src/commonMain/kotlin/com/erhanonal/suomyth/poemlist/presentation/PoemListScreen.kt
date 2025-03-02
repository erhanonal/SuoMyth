package com.erhanonal.suomyth.poemlist.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel
import com.erhanonal.suomyth.common.ui.listscreen.ListScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PoemListScreen(
    onItemClick: (ItemModel) -> Unit
) {
    val viewModel = koinViewModel<PoemListViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.loadPoems()
    }

    ListScreen(state, onItemClick)
}
