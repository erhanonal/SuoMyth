package com.erhanonal.suomyth.poemlist.presentation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.erhanonal.suomyth.common.ui.listscreen.ItemModel

const val POEM_LIST_ROUTE = "poem_list_route"

fun NavController.navigateToPoemList(navOptions: NavOptionsBuilder.() -> Unit = {}) {
    navigate(POEM_LIST_ROUTE, navOptions)
}

fun NavGraphBuilder.poemListScreen(
    onItemClick: (ItemModel) -> Unit
) {
    composable(
        route = POEM_LIST_ROUTE
    ) {
        PoemListScreen(onItemClick = onItemClick)
    }
}
