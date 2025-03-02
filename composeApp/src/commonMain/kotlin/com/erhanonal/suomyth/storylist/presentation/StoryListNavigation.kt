package com.erhanonal.suomyth.storylist.presentation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel

const val STORY_LIST_ROUTE = "story_list_route"

fun NavController.navigateToStoryList(navOptions: NavOptionsBuilder.() -> Unit = {}) {
    navigate(STORY_LIST_ROUTE, navOptions)
}

fun NavGraphBuilder.storyListScreen(onItemClick: (ItemModel) -> Unit) {
    composable(
        route = STORY_LIST_ROUTE
    ) {
        StoryListScreen(onItemClick = onItemClick)
    }
}
