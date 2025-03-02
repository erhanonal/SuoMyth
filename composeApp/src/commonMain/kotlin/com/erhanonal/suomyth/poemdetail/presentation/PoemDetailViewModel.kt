package com.erhanonal.suomyth.poemdetail.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailModel
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailUiState
import com.erhanonal.suomyth.poemdetail.domain.GetPoemDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PoemDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val getPoemDetailUseCase: GetPoemDetailUseCase
) : ViewModel() {

    private val itemId: StateFlow<String?> =
        savedStateHandle.getStateFlow(
            POEM_DETAIL_ID_ARG,
            savedStateHandle[POEM_DETAIL_ID_ARG]
        )
    private val _uiState = MutableStateFlow<ItemDetailUiState>(ItemDetailUiState.Loading)
    val uiState: StateFlow<ItemDetailUiState> = _uiState

    fun loadPoemDetail() {
        viewModelScope.launch {
            itemId.value?.let {
                getPoemDetailUseCase.invoke(it).collect { poemDetail ->
                    _uiState.update {
                        ItemDetailUiState.Success(
                            ItemDetailModel(
                                title = poemDetail.name,
                                content = poemDetail.content,
                                imageUri = ""
                            )
                        )
                    }
                }
            }
        }
    }
}
