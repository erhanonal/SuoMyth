package com.erhanonal.suomyth.storylist.domain

import com.erhanonal.suomyth.common.network.NetworkResult
import com.erhanonal.suomyth.common.network.ResultState
import com.erhanonal.suomyth.storylist.data.StoryListResponse
import org.jetbrains.compose.resources.ExperimentalResourceApi
import suomyth.composeapp.generated.resources.Res

class StoryListMapper {

    @OptIn(ExperimentalResourceApi::class)
    internal fun mapAsResultState(
        response: NetworkResult<StoryListResponse>
    ): ResultState<List<StoryModel>> {
        when (response) {
            is NetworkResult.Success -> runCatching {

                return ResultState.Success(
                    response.data.stories?.map {
                        StoryModel(
                            id = it.id, title = it.title, imageUri = Res.getUri(it.imageUri)
                        )
                    }.orEmpty()
                )
            }.onFailure {
                return ResultState.Error(it)
            }

            is NetworkResult.Error -> ResultState.Error(response.error)
        }
        return ResultState.Error(exception = Exception("Unknown Error"))
    }
}
