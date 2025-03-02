package com.erhanonal.suomyth.common.ui.listscreen

sealed interface ListUiState {
    data object Loading : ListUiState
    data object Error : ListUiState
    data class Success(val items: List<ItemModel>) : ListUiState
}