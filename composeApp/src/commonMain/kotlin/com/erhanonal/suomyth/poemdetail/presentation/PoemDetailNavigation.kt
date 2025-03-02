package com.erhanonal.suomyth.poemdetail.presentation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument


const val POEM_DETAIL_ID_ARG = "itemId"
const val POEM_DETAIL_ROUTE_BASE = "poem_detail_route"
const val POEM_DETAIL_ROUTE =
    "$POEM_DETAIL_ROUTE_BASE?$POEM_DETAIL_ID_ARG={$POEM_DETAIL_ID_ARG}"

fun NavController.navigateToPoemDetail(
    itemId: String,
    navOptions: NavOptionsBuilder.() -> Unit = {}
) {
    val route = "${POEM_DETAIL_ROUTE_BASE}?${POEM_DETAIL_ID_ARG}=$itemId"

    navigate(route, navOptions)
}

fun NavGraphBuilder.poemDetailScreen(
    onBackClick: () -> Unit,
) {
    composable(
        route = POEM_DETAIL_ROUTE,
        arguments = listOf(navArgument(POEM_DETAIL_ID_ARG) { type = NavType.StringType }),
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
        PoemDetailScreen(
            onBackClick = onBackClick
        )
    }
}
