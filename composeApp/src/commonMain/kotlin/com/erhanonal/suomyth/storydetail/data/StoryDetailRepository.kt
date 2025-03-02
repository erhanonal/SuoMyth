package com.erhanonal.suomyth.storydetail.data


import com.erhanonal.suomyth.common.network.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi
import suomyth.composeapp.generated.resources.Res

class StoryDetailRepository {

    @OptIn(ExperimentalResourceApi::class)
    suspend fun getStoryDetail(storyId: String): NetworkResult<StoryDetailResponse> {
        return withContext(Dispatchers.IO) {
            val filePath = "files/responses/storydetail/story_$storyId.json"
            NetworkResult.Success(
                Json.decodeFromString<StoryDetailResponse>(
                    Res.readBytes(
                        filePath
                    ).decodeToString()
                )
            )
        }
    }
}
