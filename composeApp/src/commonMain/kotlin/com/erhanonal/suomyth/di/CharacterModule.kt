package com.erhanonal.suomyth.di


import com.erhanonal.suomyth.poemdetail.data.PoemDetailRepository
import com.erhanonal.suomyth.poemdetail.domain.GetPoemDetailUseCase
import com.erhanonal.suomyth.poemdetail.presentation.PoemDetailViewModel
import com.erhanonal.suomyth.poemlist.data.PoemListRepository
import com.erhanonal.suomyth.poemlist.domain.GetPoemListUseCase
import com.erhanonal.suomyth.poemlist.presentation.PoemListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val poemModule = module {
    // Provide Repository
    single<PoemDetailRepository> { PoemDetailRepository() }
    single<PoemListRepository> { PoemListRepository() }

    // Provide UseCase
    factory { GetPoemDetailUseCase(get()) }
    factory { GetPoemListUseCase(get()) }

    // Provide ViewModel
    viewModel { PoemDetailViewModel(get(), get()) }
    viewModel { PoemListViewModel(get()) }
}
