package com.erhanonal.suomyth.storylist.data


import com.erhanonal.suomyth.common.network.NetworkClient
import com.erhanonal.suomyth.common.network.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi
import suomyth.composeapp.generated.resources.Res

class StoryListRepository(networkClient: NetworkClient) {

    @OptIn(ExperimentalResourceApi::class)
    suspend fun getStories(): NetworkResult<StoryListResponse> {
        return withContext(Dispatchers.IO) {
            NetworkResult.Success(
                Json.decodeFromString<StoryListResponse>(
                    Res.readBytes(
                        "files/responses/stories.json"
                    ).decodeToString()
                )
            )
        }
    }
}
