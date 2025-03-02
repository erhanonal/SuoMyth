package com.erhanonal.suomyth.poemlist.domain

import org.jetbrains.compose.resources.DrawableResource

data class PoemModel(
    val id: String,
    val name: String,
    val image: DrawableResource
)
