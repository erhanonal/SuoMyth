package com.erhanonal.suomyth.home.presentation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.setSingletonImageLoaderFactory
import coil3.request.crossfade
import coil3.util.DebugLogger
import com.erhanonal.suomyth.di.appModule
import com.erhanonal.suomyth.di.poemModule
import com.erhanonal.suomyth.di.storyModule
import com.erhanonal.suomyth.poemdetail.presentation.navigateToPoemDetail
import com.erhanonal.suomyth.poemdetail.presentation.poemDetailScreen
import com.erhanonal.suomyth.poemlist.presentation.poemListScreen
import com.erhanonal.suomyth.storydetail.presentation.navigateToStoryDetail
import com.erhanonal.suomyth.storydetail.presentation.storyDetailScreen
import com.erhanonal.suomyth.storylist.presentation.STORY_LIST_ROUTE
import com.erhanonal.suomyth.storylist.presentation.storyListScreen
import com.erhanonal.suomyth.ui.SuoMythTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@OptIn(ExperimentalCoilApi::class)
@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(storyModule, poemModule, appModule)
    }) {

        setSingletonImageLoaderFactory { context ->
            ImageLoader.Builder(context).crossfade(true).logger(DebugLogger()).build()
        }
        val navController = rememberNavController()
        val onBackClick: () -> Unit = { navController.navigateUp() }

        SuoMythTheme {
            Surface(
                modifier = Modifier
                    .fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Scaffold(
                    bottomBar = {
                        Box {
                            BottomNavigationBar(navController)
                        }
                    },
                ) { paddingValues ->
                    NavHost(
                        navController = navController,
                        startDestination = STORY_LIST_ROUTE,
                        modifier = Modifier.padding(bottom = paddingValues.calculateBottomPadding()),
                        enterTransition = {
                            EnterTransition.None
                        },
                        exitTransition = {
                            ExitTransition.None
                        },
                        popEnterTransition = {
                            EnterTransition.None
                        },
                        popExitTransition = {
                            ExitTransition.None
                        }
                    ) {
                        storyListScreen(
                            onItemClick = { navController.navigateToStoryDetail(it.id) })
                        storyDetailScreen(
                            onBackClick = onBackClick,
                        )
                        poemListScreen(
                            onItemClick = { navController.navigateToPoemDetail(it.id) })
                        poemDetailScreen(
                            onBackClick = onBackClick,
                        )
                    }
                }
            }
        }
    }
}