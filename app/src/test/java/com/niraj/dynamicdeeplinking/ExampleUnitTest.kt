package com.niraj.dynamicdeeplinking

import android.net.Uri
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DeepLinkValidatorTest {

    @Test
    fun supportedHttpsLink_isAccepted() {
        val uri = Uri.parse("https://www.xyz.in/en/home")

        assertTrue(DeepLinkValidator.isSupported(uri))
    }

    @Test
    fun supportedLocaleAndHost_areAccepted() {
        val uri = Uri.parse("https://www.xyz7.in/fr/home")

        assertTrue(DeepLinkValidator.isSupported(uri))
    }

    @Test
    fun unsupportedScheme_isRejected() {
        val uri = Uri.parse("http://www.xyz.in/en/home")

        assertFalse(DeepLinkValidator.isSupported(uri))
    }

    @Test
    fun unknownHost_isRejected() {
        val uri = Uri.parse("https://example.com/en/home")

        assertFalse(DeepLinkValidator.isSupported(uri))
    }

    @Test
    fun unknownRoute_isRejected() {
        val uri = Uri.parse("https://www.xyz.in/en/profile")

        assertFalse(DeepLinkValidator.isSupported(uri))
    }

    @Test
    fun extraPathSegment_isRejected() {
        val uri = Uri.parse("https://www.xyz.in/en/home/extra")

        assertFalse(DeepLinkValidator.isSupported(uri))
    }
}
