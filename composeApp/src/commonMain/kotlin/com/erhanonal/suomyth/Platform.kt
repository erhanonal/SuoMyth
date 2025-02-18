package com.erhanonal.suomyth

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform