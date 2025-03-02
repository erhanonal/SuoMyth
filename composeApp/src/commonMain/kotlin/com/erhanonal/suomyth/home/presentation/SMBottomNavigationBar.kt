package com.erhanonal.suomyth.home.presentation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.erhanonal.suomyth.poemlist.presentation.POEM_LIST_ROUTE
import com.erhanonal.suomyth.poemlist.presentation.navigateToPoemList
import com.erhanonal.suomyth.storylist.presentation.STORY_LIST_ROUTE
import com.erhanonal.suomyth.storylist.presentation.navigateToStoryList
import org.jetbrains.compose.resources.painterResource
import suomyth.composeapp.generated.resources.Res
import suomyth.composeapp.generated.resources.ic_book
import suomyth.composeapp.generated.resources.ic_stories

@Composable
fun BottomNavigationBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    painter = painterResource(Res.drawable.ic_stories),
                    contentDescription = "Stories",
                    modifier = Modifier.size(20.dp)
                )
            },
            label = {
                Text(
                    text = "Stories",
                    fontSize = 11.sp,
                    fontWeight = if (currentRoute == STORY_LIST_ROUTE) FontWeight.SemiBold else FontWeight.Normal
                )
            },
            selected = currentRoute == STORY_LIST_ROUTE,
            onClick = {
                navController.navigateToStoryList {
                    popUpTo(STORY_LIST_ROUTE) { inclusive = true }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
                indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
        NavigationBarItem(
            icon = {
                Icon(
                    painter = painterResource(Res.drawable.ic_book),
                    contentDescription = "Poems",
                    modifier = Modifier.size(20.dp)
                )
            },
            label = {
                Text(
                    text = "Poems",
                    fontSize = 11.sp,
                    fontWeight = if (currentRoute == POEM_LIST_ROUTE) FontWeight.SemiBold else FontWeight.Normal
                )
            },
            selected = currentRoute == POEM_LIST_ROUTE,
            onClick = {
                navController.navigateToPoemList {
                    popUpTo(POEM_LIST_ROUTE) { inclusive = true }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
                indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}
