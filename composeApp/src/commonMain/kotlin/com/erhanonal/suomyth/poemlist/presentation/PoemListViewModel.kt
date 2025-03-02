package com.erhanonal.suomyth.poemlist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel
import com.erhanonal.suomyth.common.ui.listscreen.ListUiState
import com.erhanonal.suomyth.poemlist.domain.GetPoemListUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PoemListViewModel(
    private val getPoemListUseCase: GetPoemListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)
    val uiState: StateFlow<ListUiState> = _uiState

    fun loadPoems() {
        viewModelScope.launch {
            getPoemListUseCase.invoke().collect { storyList ->
                _uiState.update {
                    ListUiState.Success(
                        storyList.map {
                            ItemModel(
                                id = it.id,
                                title = it.name,
                                imageUri = ""
                            )
                        }
                    )
                }
            }
        }
    }
}
