package com.example

import com.example.engine.TargetUtils
import com.example.model.OsintToolCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OsintEngineUnitTest {
    @Test
    fun extractHost_stripsSchemeAndPaths() {
        assertEquals("github.com", TargetUtils.extractHost("https://GitHub.com/SA4C2589?tab=repos"))
        assertEquals("1.1.1.1", TargetUtils.extractHost("http://1.1.1.1:8080/status"))
        assertEquals("cloudflare.com", TargetUtils.extractHost("  cloudflare.com  "))
    }

    @Test
    fun normalizeHttpsUrl_addsHttpsWhenMissing() {
        assertEquals("https://example.org", TargetUtils.normalizeHttpsUrl("example.org"))
        assertEquals("http://example.org", TargetUtils.normalizeHttpsUrl("http://example.org"))
    }

    @Test
    fun ipAndEmailValidation_worksAccurately() {
        assertTrue(TargetUtils.isIpv4("8.8.8.8"))
        assertFalse(TargetUtils.isIpv4("999.8.8.8"))
        assertTrue(TargetUtils.isValidEmail("analyst@example.com"))
        assertFalse(TargetUtils.isValidEmail("invalid-email"))
    }

    @Test
    fun md5Hash_matchesGravatarSpec() {
        assertEquals("55502f40dc8b7c769880b10874abc9d0", TargetUtils.md5Hex("test@example.com"))
    }

    @Test
    fun toolCatalog_containsAll19OsintTools() {
        assertEquals(19, OsintToolCatalog.tools.size)
        assertEquals(19, OsintToolCatalog.tools.map { it.cliCommand }.distinct().size)
    }
}
