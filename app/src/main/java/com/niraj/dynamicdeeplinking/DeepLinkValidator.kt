package com.niraj.dynamicdeeplinking

import android.net.Uri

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

    fun isSupported(uri: Uri): Boolean {
        val pathSegments = uri.pathSegments
        return uri.scheme.equals("https", ignoreCase = true) &&
            uri.host?.lowercase() in allowedHosts &&
            pathSegments.size == 2 &&
            pathSegments[0] in allowedLocales &&
            pathSegments[1] == "home"
    }
}
