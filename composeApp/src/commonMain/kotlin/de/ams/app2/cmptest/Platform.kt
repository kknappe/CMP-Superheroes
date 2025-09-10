package de.ams.app2.cmptest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
