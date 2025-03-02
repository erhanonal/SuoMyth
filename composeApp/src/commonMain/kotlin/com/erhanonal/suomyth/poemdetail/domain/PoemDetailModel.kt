package com.erhanonal.suomyth.poemdetail.domain

import org.jetbrains.compose.resources.DrawableResource

data class PoemDetailModel(
    val name: String,
    val content: String,
    val image: DrawableResource
)
