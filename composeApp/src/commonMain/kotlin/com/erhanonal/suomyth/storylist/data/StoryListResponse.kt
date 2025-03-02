package com.erhanonal.suomyth.storylist.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class StoryListResponse(
    @SerialName("stories")
    val stories: List<StoryListItem>? = null,
)

@Serializable
data class StoryListItem(
    @SerialName("id")
    val id: String,
    @SerialName("title")
    val title: String,
    @SerialName("image")
    val imageUri: String
)
