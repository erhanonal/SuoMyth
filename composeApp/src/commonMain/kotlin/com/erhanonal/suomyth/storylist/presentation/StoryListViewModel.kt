package com.erhanonal.suomyth.storylist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel
import com.erhanonal.suomyth.common.ui.listscreen.ListUiState
import com.erhanonal.suomyth.storylist.domain.GetStoryListUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StoryListViewModel(
    private val getStoriesUseCase: GetStoryListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)
    val uiState: StateFlow<ListUiState> = _uiState

    fun loadStories() {
        viewModelScope.launch {
            getStoriesUseCase.invoke().collect { result ->
                _uiState.update {
                    when (result) {
                        is ResultState.Success -> {
                            ListUiState.Success(
                                result.data.map {
                                    ItemModel(
                                        id = it.id,
                                        title = it.title,
                                        imageUri = it.imageUri
                                    )
                                }
                            )
                        }

                        is ResultState.Error -> ListUiState.Error
                        is ResultState.Loading -> ListUiState.Loading
                    }

                }
            }
        }
    }
}
