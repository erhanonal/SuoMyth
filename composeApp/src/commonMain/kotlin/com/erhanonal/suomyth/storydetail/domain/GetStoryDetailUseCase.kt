package com.erhanonal.suomyth.storydetail.domain

import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.storydetail.data.StoryDetailRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetStoryDetailUseCase(
    private val repository: StoryDetailRepository,
    private val mapper: StoryDetailMapper
) {
    operator fun invoke(storyId: String): Flow<ResultState<StoryDetailModel>> = flow {
        emit(ResultState.Loading)
        val response = repository.getStoryDetail(storyId)
        emit(mapper.mapAsResultState(response))
    }
}
