package com.erhanonal.suomyth.di

import com.erhanonal.suomyth.storydetail.data.StoryDetailRepository
import com.erhanonal.suomyth.storydetail.domain.GetStoryDetailUseCase
import com.erhanonal.suomyth.storydetail.domain.StoryDetailMapper
import com.erhanonal.suomyth.storydetail.presentation.StoryDetailViewModel
import com.erhanonal.suomyth.storylist.data.StoryListRepository
import com.erhanonal.suomyth.storylist.domain.GetStoryListUseCase
import com.erhanonal.suomyth.storylist.domain.StoryListMapper
import com.erhanonal.suomyth.storylist.presentation.StoryListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val storyModule = module {
    // Provide Repository
    single<StoryListRepository> { StoryListRepository(get()) }
    single<StoryDetailRepository> { StoryDetailRepository() }

    factory { StoryListMapper() }
    factory { StoryDetailMapper() }

    // Provide UseCase
    factory { GetStoryListUseCase(get(), get()) }
    factory { GetStoryDetailUseCase(get(), get()) }

    // Provide ViewModel
    viewModel { StoryDetailViewModel(get(), get()) }
    viewModel { StoryListViewModel(get()) }
}
