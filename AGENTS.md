# TernakKU AI Agent Guidelines

## Design System Mandate
**SETIA IKUTI DESIGN.md di root project.** Setiap komponen UI, warna, typografi, spacing, dan layout wajib sejalan dengan DESAIN.md. Tidak ada exceptions.

## Larangan Kerja (Dilarangkat)

### 1. Warna
- [Dilarang] Menggunakan warna di luar palet grayscale: #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF
- [Dilarang] Warna super-app (hijau, biru, ungu, pink) di mana saja
- [Dilarang] Warna graduien atau transparan yang tidak sesuai spec
- [Dilarang] Warna teks yang tidak kontras terhadap background grayscale

### 2. Tipografi
- [Dilarang] Mengubah ukuran font di luar type scale Material 3
- [Dilarang] Menggunakan font weight lain selain Medium/Normal
- [Dilarang] Mengabaikan hierarki type scale: Display → Title → Body → Label

### 3. Komponen
- [Dilarang] Membuat button dengan radius "pill" atau rounding yang tidak konsisten
- [Dilarang] Membuat card dengan radius di luar 12dp
- [Dilarang] Input field tanpa latar #0E0E0E di dark mode atau #FFFFFF di light mode
- [Dilarang] Tombol dengan height di bawah 48dp atau di atas 56dp

### 4. Layout & Spacing
- [Dilarang] Hardcode spasing angka acak (bukan pakai token 4, 8, 12, 16, 24, 32)
- [Dilarang] Margin horizontal di luar 16dp di screen utama
- [Dilarang] Layout yang tidak mengikuti struktur: Top Bar → Content → FAB

### 5. Navigasi & Logika
- [Dilarang] Mengubah route flow (LOGIN → REGISTER → LIST → DETAIL → FORM)
- [Dilarang] Mengubah business logic, API, database, atau state ViewModel
- [Dilarang] Menambah atau menghapus screen
- [Dilarang] Mengganti formatRupiah dengan format lain
- [Dilarang] Mengubah field order di FormScreen (Nama → Jenis → Tanggal → Harga → Status)

### 6. States yang Wajib Dihormati
- [Wajib] Loading state: CircularProgressIndicator di center
- [Wajib] Empty state: Pesan "Belum ada data" dengan ikon
- [Wajib] Error state: Banner warna error di atas form/daftar
- [Wajib] Success state: Toast pesan setelah action selesai

## Wajib Dipenuhi (Must-Have)

### 1. Warna Semua Komponen
- Setiap OutlinedTextField: latar #0E0E0E (dark) atau #FFFFFF (light), border #7B7B7B, teks kontras
- Setiap Button: height 52dp (filled) atau 48dp (outlined), radius 8dp
- Setiap Card: radius 12dp, elevation 1dp, padding 16dp

### 2. Tipografi Hierarki
- Judul: displayLarge/headlineMedium (34sp/24sp, Medium)
- Subjudul: bodyMedium/titleSmall (15sp/13sp, Regular/Medium)
- Label field: labelMedium (13sp, Medium)
- Teks info: bodySmall/labelSmall (12sp/13sp, Normal/Medium)

### 3. Navigasi Fade Transition
- NavHost harus pakai transition fade 200ms antar screen
- Tidak ada slide/zoom/scale transisi yang tidak sesuai

### 4. Reusable Components (Buat di ui/components/)
- GrayscaleOutlinedTextField — sudah dibuat, pakai di semua screen
- GrayscaleFilledButton — button utama height 52dp, radius 8dp
- StatusChip — untuk status Tersedia/Terjual
- ErrorBanner — untuk menampilkan error state
- LoadingSkeleton — untuk loading state

### 5. Theme Update
- Color.kt: Semua warna dari palet grayscale hanya
- Type.kt: Ukuran font ikuti type scale Material 3
- Theme.kt: darkColorScheme penuh sesuai DESAIN.md

### 6. Build Verification
- Jalankan `./gradlew assembleDebug`
- Harus menghasilkan `BUILD SUCCESSFUL`
- Jika ada error, perbaiki sebelum install ke emulator

## Contoh Prompt untuk Agent

```
Use the DESIGN.md in this repo root.
Build a mobile home screen that follows it closely.
Prioritize native spacing, typography, and component behavior.
Gunakan hanya grayscale palette: #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF.
Jangan mengubah ViewModel, navigasi, atau apapun di layer bisnis.
```

## Penalti jika Melanggar
Jika agent membuat UI yang melanggar DESAIN.md atau AGENTS.md:
1. Build akan gagal atau tampil warna yang salah
2. Akan dikembalikan untuk perbaikan desain
3. Logika bisnis tidak akan pernah disentuh, hanya desain yang diedit