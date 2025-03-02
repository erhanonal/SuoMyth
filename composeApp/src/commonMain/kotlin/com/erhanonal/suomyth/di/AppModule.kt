package com.erhanonal.suomyth.di

import com.erhanonal.suomyth.common.network.NetworkClient
import org.koin.dsl.module

val appModule = module {
    single<NetworkClient> { NetworkClient(BASE_URL) }
}

private const val BASE_URL = "baseUrl.com/"
