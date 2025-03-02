package com.erhanonal.suomyth.storydetail.domain

import com.erhanonal.suomyth.common.network.NetworkResult
import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.storydetail.data.StoryDetailResponse
import org.jetbrains.compose.resources.ExperimentalResourceApi
import suomyth.composeapp.generated.resources.Res

class StoryDetailMapper {

    @OptIn(ExperimentalResourceApi::class)
    internal fun mapAsResultState(
        response: NetworkResult<StoryDetailResponse>
    ): ResultState<StoryDetailModel> {
        when (response) {
            is NetworkResult.Success -> runCatching {

                return ResultState.Success(
                    response.data.let {
                        StoryDetailModel(
                            id = it.id,
                            title = it.title,
                            content = it.content,
                            imageUri = Res.getUri(it.imageUri)
                        )
                    }
                )
            }.onFailure {
                return ResultState.Error(it)
            }

            is NetworkResult.Error -> ResultState.Error(response.error)
        }
        return ResultState.Error(exception = Exception("Unknown Error"))
    }
}
