package org.example.guidedclimbs.ae2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform