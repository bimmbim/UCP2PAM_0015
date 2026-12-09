package com.example.ucp2pam.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Palet Warna TernakKU — SEHARUSNYA hanya hitam, putih, dan abu-abu.
 * Semua slot darkColorScheme dimetakan ke nilai grayscale ini.
 * Warna super-app (hijau, biru, ungu) DIBUANG sesuai DESAIN.md.
 */
object ColorTheme {
    // --- Nama lama (kompatibilitas) ---
    val Obsidian = Color(0xFF0A0A0A)       // latar tua lama
    val ObsidianSoft = Color(0xFF111111)   // surface ringan lama
    val Charcoal = Color(0xFF1A1A1A)       // border card lama
    val CharcoalLight = Color(0xFF252525)  // border fokus lama
    val BorderGray = Color(0xFF2A2A2A)     // border tebal lama
    val BorderGrayLight = Color(0xFF3A3A3A)// border tebal lighter lama
    val WhitePure = Color(0xFFFFFFFF)      // teks & ikon lama
    val Silver = Color(0xFFA0A0A0)         // secondary subtitle lama
    val SilverDim = Color(0xFF5A5A5A)      // teks secondary tua lama
    // Status & error lama (hanya untuk referensi, tidak digunakan di tema baru)
    // val StatusAvailable = Color(0xFFFFFFFF) // TERSEDIA outline
    // val StatusSold = Color(0xFF7A7A7A)      // TERJUAL dim
    // val ErrorBackground = Color(0xFF0A0A0A) // Box error lama

    // --- Nama baru (desain TernakKU: hanya hitam, putih, abu) ---
    // Semua warna di bawah ini hanya komponen R,G,B dengan nilai abu-gris.
    // Tidak ada warna "asli" (hijau, biru, ungu) di punakapan apapun.

    // Latar dan permukaan
    val Background = Color(0xFF000000)      // #000000 - latar utama (Dark) / #FFFFFF (Light)
    val Surface = Color(0xFF0E0E0E)         // #0E0E0E - permukaan/ dialog/ input terfokus (Dark) / #FFFFFF (Light)
    val SurfaceVariant = Color(0xFF262626)  // #262626 - permukaan sekunder

    // Teks
    val TextPrimary = Color(0xFFFFFFFF)     // #FFFFFF - teks utama/ judul (Dark) / #000000 (Light)
    val TextSecondary = Color(0xFF8C8C8C)   // #8C8C8C - teks sekunder/ label
    val TextTertiary = Color(0xFF5C5C5C)    // #5C5C5C - teks redup/ placeholder

    // Tombol utama: isi #FFFFFF, teks #000000
    val Primary = Color(0xFFFFFFFF)         // #FFFFFF - container tombol utama (Light)
    val OnPrimary = Color(0xFF000000)       // #000000 - teks tombol utama (Dark mode override)

    // Border warna
    val Outline = Color(0xFF7B7B7B)         // #7B7B7B - garis tipis antar elemen
    val OutlineLight = Color(0xFFB0B0B0)    // #B0B0B0 - garis lighter
    val OutlineFocus = Color(0xFFFFFFFF)    // #FFFFFF - border saat fokus di input

    // Status hewan (hanya abu-abu)
    val StatusAvailable = Color(0xFFFFFFFF) // #FFFFFF - putih terisi untuk "tersedia"
    val StatusSold = Color(0xFF5C5C5C)      // #5C5C5C - abu untuk "terjual" (dim)

    // Error
    val Error = Color(0xFFB00000)           // #B00000 - merah error
    val ErrorBackground = Color(0xFF0E0E0E) // #0E0E0E - latar kotak error
    val OnError = Color(0xFFFFFFFF)         // #FFFFFF - teks di dalam error

    // Warna soft/transparan (abu-gris dengan alpha)
    val WhiteSoft = Color(0x26FFFFFF)       // putih 40% opacity
    val BlackSoft = Color(0x26000000)       // hitam 40% opacity

    // Warna khusus untuk border input & komponen
    val InputBorderFocus = Color(0xFFFFFFFF)   // #FFFFFF - border saat text field fokus
    val InputBorderDefault = Color(0xFF7B7B7B) // #7B7B7B - border text field default
}