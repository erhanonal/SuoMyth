package com.erhanonal.suomyth.storylist.domain

import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.storylist.data.StoryListRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class GetStoryListUseCase(
    private val storyRepository: StoryListRepository,
    private val storyListMapper: StoryListMapper
) {
    operator fun invoke(): Flow<ResultState<List<StoryModel>>> = flow {
        emit(ResultState.Loading)
        val response = storyRepository.getStories()
        emit(storyListMapper.mapAsResultState(response))
    }
}
