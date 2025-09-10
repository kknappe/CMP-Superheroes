package de.ams.app2.cmptest

class Greeting {
    private val platform = getPlatform()

    fun greet() = "Hello, ${platform.name}!"
}
