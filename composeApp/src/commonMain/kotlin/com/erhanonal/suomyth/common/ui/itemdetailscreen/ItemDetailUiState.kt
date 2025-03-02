package com.erhanonal.suomyth.common.ui.itemdetailscreen

sealed interface ItemDetailUiState {
    data object Loading : ItemDetailUiState
    data class Success(val itemDetail: ItemDetailModel) : ItemDetailUiState
    data object Error : ItemDetailUiState
}