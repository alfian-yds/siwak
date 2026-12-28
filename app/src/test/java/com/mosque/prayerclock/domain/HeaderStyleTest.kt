package com.mosque.prayerclock.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HeaderStyleTest {
    @Test fun ukuranDibatasi() {
        assertEquals(60, HeaderStyle.percent(10))
        assertEquals(200, HeaderStyle.percent(500))
        assertEquals(100, HeaderStyle.percent(null))
        assertEquals(130, HeaderStyle.percent(130))
    }

    @Test fun warna() {
        assertEquals("#FFD54F", HeaderStyle.normalizeColor(" #ffd54f "))
        assertEquals("", HeaderStyle.normalizeColor("merah"))
        assertEquals("", HeaderStyle.normalizeColor("#FFF"))
        assertEquals("", HeaderStyle.normalizeColor(null))
        assertEquals(0xFFFFD54FL, HeaderStyle.argb("#FFD54F"))
        assertNull(HeaderStyle.argb(""))
    }

    @Test fun pilihanWarnaSah() {
        HeaderStyle.PRESETS.forEach { assertEquals(it, HeaderStyle.normalizeColor(it)) }
    }
}
