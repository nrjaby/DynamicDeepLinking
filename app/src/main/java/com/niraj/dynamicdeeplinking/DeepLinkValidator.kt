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
        val pathSegments = parsedUri.path
            ?.split("/")
            ?.filter(String::isNotEmpty)
            .orEmpty()

        parsedUri.scheme.equals("https", ignoreCase = true) &&
            parsedUri.host?.lowercase()?.let(allowedHosts::contains) == true &&
            pathSegments.size == 2 &&
            pathSegments[0] in allowedLocales &&
            pathSegments[1] == "home"
    } catch (_: IllegalArgumentException) {
        false
    } catch (_: java.net.URISyntaxException) {
        false
    }
}
