package com.mosque.prayerclock.domain

/**
 * Nama & alamat masjid di kepala layar (2.2). Ukuran dalam persen dari ukuran bawaan, warna "#RRGGBB"
 * atau "" (mengikuti tema). Sama dengan `display.header` di server.
 */
object HeaderStyle {
    const val NAME_BASE_SP = 22f
    const val ADDRESS_BASE_SP = 14f
    const val MIN_PERCENT = 60
    const val MAX_PERCENT = 200
    const val MAX_ADDRESS = 120

    /** Nama terlalu panjang dikecilkan otomatis paling kecil sampai bagian ini dari ukuran pilihan. */
    const val MIN_FIT = 0.6f

    private val HEX = Regex("^#[0-9A-Fa-f]{6}$")

    /** Pilihan warna siap pakai (sama dengan admin web). "" = ikut tema. */
    val PRESETS = listOf("", "#FFFFFF", "#FFD54F", "#FFF59D", "#A5D6A7", "#80DEEA", "#90CAF9", "#FFB74D", "#F48FB1", "#B0BEC5")

    fun percent(p: Int?): Int = (p ?: 100).coerceIn(MIN_PERCENT, MAX_PERCENT)

    /** Warna sah dalam huruf besar, atau "" bila kosong/tidak sah (= ikut tema). */
    fun normalizeColor(hex: String?): String = hex?.trim()?.takeIf { HEX.matches(it) }?.uppercase() ?: ""

    /** ARGB untuk `Color(Long)`, atau null bila mengikuti tema. */
    fun argb(hex: String?): Long? = normalizeColor(hex).takeIf { it.isNotEmpty() }?.substring(1)?.toLong(16)?.or(0xFF000000L)
}
