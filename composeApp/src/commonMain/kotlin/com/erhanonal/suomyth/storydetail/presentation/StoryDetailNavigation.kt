package com.erhanonal.suomyth.storydetail.presentation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument


const val STORY_DETAIL_ID_ARG = "itemId"
const val STORY_DETAIL_ROUTE_BASE = "story_detail_route"
const val STORY_DETAIL_ROUTE =
    "$STORY_DETAIL_ROUTE_BASE?$STORY_DETAIL_ID_ARG={$STORY_DETAIL_ID_ARG}"

fun NavController.navigateToStoryDetail(
    itemId: String,
    navOptions: NavOptionsBuilder.() -> Unit = {}
) {
    val route = "${STORY_DETAIL_ROUTE_BASE}?${STORY_DETAIL_ID_ARG}=$itemId"

    navigate(route, navOptions)
}

fun NavGraphBuilder.storyDetailScreen(onBackClick: () -> Unit) {
    composable(
        route = STORY_DETAIL_ROUTE,
        arguments = listOf(navArgument(STORY_DETAIL_ID_ARG) { type = NavType.StringType }),
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Start, tween(400)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.End, tween(400)
            )
        }
    ) {
        StoryDetailScreen(onBackClick)
    }
}
