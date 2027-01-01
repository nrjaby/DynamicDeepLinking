package com.niraj.dynamicdeeplinking

import java.net.URI

internal object DeepLinkValidator {
    private val allowedHosts = setOf(
        "www.xyz.in",
        "www.xyz1.in",
        "www.xyz2.in",
        "www.xyz3.in",
        "www.xyz4.in",
        "www.xyz5.in",
        "www.xyz6.in",
        "www.xyz7.in"
    )

    private val allowedLocales = setOf("en", "fr")

    fun isSupported(uri: String): Boolean = try {
        val parsedUri = URI(uri)
        val host = parsedUri.host?.lowercase()

        parsedUri.scheme.equals("https", ignoreCase = true) &&
            host != null &&
            host in allowedHosts &&
            parsedUri.userInfo == null &&
            parsedUri.port in setOf(-1, 443) &&
            parsedUri.rawPath?.let { path ->
                allowedLocales.any { locale -> path == "/$locale/home" }
            } == true
    } catch (_: IllegalArgumentException) {
        false
    } catch (_: java.net.URISyntaxException) {
        false
    }
}
