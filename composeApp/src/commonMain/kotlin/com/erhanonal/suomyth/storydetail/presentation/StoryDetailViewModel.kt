package com.erhanonal.suomyth.storydetail.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailModel
import com.erhanonal.suomyth.common.ui.itemdetailscreen.ItemDetailUiState
import com.erhanonal.suomyth.storydetail.domain.GetStoryDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StoryDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val getStoryDetailUseCase: GetStoryDetailUseCase
) : ViewModel() {

    private val itemId: StateFlow<String?> =
        savedStateHandle.getStateFlow(STORY_DETAIL_ID_ARG, savedStateHandle[STORY_DETAIL_ID_ARG])

    private val _uiState = MutableStateFlow<ItemDetailUiState>(ItemDetailUiState.Loading)
    val uiState: StateFlow<ItemDetailUiState> = _uiState

    fun loadStoryDetail() {
        viewModelScope.launch {
            itemId.value?.let {
                getStoryDetailUseCase.invoke(it).collect { result ->
                    _uiState.update {
                        when (result) {
                            is ResultState.Success -> {
                                ItemDetailUiState.Success(
                                    ItemDetailModel(
                                        title = result.data.title,
                                        content = result.data.content,
                                        imageUri = result.data.imageUri
                                    )
                                )
                            }

                            is ResultState.Error -> ItemDetailUiState.Error
                            is ResultState.Loading -> ItemDetailUiState.Loading
                        }

                    }
                }
            }
        }
    }
}
