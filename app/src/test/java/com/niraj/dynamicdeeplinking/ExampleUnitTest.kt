package com.niraj.dynamicdeeplinking

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DeepLinkValidatorTest {

    @Test
    fun supportedHttpsLink_isAccepted() {
        assertTrue(DeepLinkValidator.isSupported("https://www.xyz.in/en/home"))
    }

    @Test
    fun supportedLocaleAndHost_areAccepted() {
        assertTrue(DeepLinkValidator.isSupported("https://www.xyz7.in/fr/home"))
    }

    @Test
    fun hostMatching_isCaseInsensitive() {
        assertTrue(DeepLinkValidator.isSupported("https://WWW.XYZ.IN/en/home"))
    }

    @Test
    fun queryParameters_areAccepted() {
        assertTrue(DeepLinkValidator.isSupported("https://www.xyz.in/en/home?source=email"))
    }

    @Test
    fun fragment_isAccepted() {
        assertTrue(DeepLinkValidator.isSupported("https://www.xyz.in/en/home#section"))
    }

    @Test
    fun explicitHttpsPort_isAccepted() {
        assertTrue(DeepLinkValidator.isSupported("https://www.xyz.in:443/en/home"))
    }

    @Test
    fun unsupportedScheme_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("http://www.xyz.in/en/home"))
    }

    @Test
    fun unknownHost_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://example.com/en/home"))
    }

    @Test
    fun unknownRoute_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in/en/profile"))
    }

    @Test
    fun extraPathSegment_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in/en/home/extra"))
    }

    @Test
    fun trailingSlash_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in/en/home/"))
    }

    @Test
    fun repeatedPathSeparator_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in/en//home"))
    }

    @Test
    fun encodedPathSeparator_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in/en%2Fhome"))
    }

    @Test
    fun nonStandardPort_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://www.xyz.in:8443/en/home"))
    }

    @Test
    fun userInfo_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://trusted@www.xyz.in/en/home"))
    }

    @Test
    fun relativeUri_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("/en/home"))
    }

    @Test
    fun blankUri_isRejected() {
        assertFalse(DeepLinkValidator.isSupported(""))
    }

    @Test
    fun malformedUri_isRejected() {
        assertFalse(DeepLinkValidator.isSupported("https://[invalid-host]/en/home"))
    }
}
