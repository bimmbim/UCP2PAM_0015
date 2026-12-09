# TernakKU Design System

## 1. Design Principles
* Based on Material Design 3 principles
* Structured, systematic, and scalable
* Clear hierarchy through elevation and color roles
* **Grayscale-only: #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF**
* Emphasize usability and predictability

## 2. Color System

### Light Mode
* Primary: #FFFFFF
* On Primary: #000000
* Primary Container: #F5F5F5
* Secondary: #8C8C8C
* Secondary Container: #E0E0E0
* Background: #FFFFFF
* Surface: #FFFFFF
* Surface Variant: #F5F5F5
* Text Primary: #000000
* Text Secondary: #8C8C8C
* Outline: #7B7B7B
* Divider: #B0B0B0
* Error: #B00000

### Dark Mode
* Primary: #000000
* On Primary: #FFFFFF
* Primary Container: #1A1A1A
* Secondary: #8C8C8C
* Secondary Container: #3A3A3A
* Background: #000000
* Surface: #0E0E0E
* Surface Variant: #262626
* Text Primary: #FFFFFF
* Text Secondary: #8C8C8C
* Outline: #5A5A5A
* Error: #B00000

### Color Rules
* Gunakan semantic color roles (Primary, Surface, Container, TextPrimary, TextSecondary)
* Hanya gunakan #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF
* Jaga konsistensi warna di seluruh komponen
* Respect Material contrast guidelines di tema grayscale

## 3. Typography

### Font Family
* Primary: Roboto (default Android)
* Fallback: SansSerif

### Type Scale
* Display Large: 34sp, Medium, lineHeight 40sp
* Display Medium: 30sp, Medium, lineHeight 36sp
* Headline Medium: 24sp, Medium, lineHeight 28sp
* Title Small: 20sp, Medium, lineHeight 24sp
* Body Large: 17sp, Regular, lineHeight 24sp
* Body Medium: 15sp, Regular, lineHeight 22sp
* Body Small: 13sp, Regular, lineHeight 18sp
* Label Large: 15sp, Medium, lineHeight 22sp
* Label Medium: 13sp, Medium, lineHeight 18sp
* Label Small: 12sp, Normal, lineHeight 14sp

### Typo Rules
* Ikuti hierarki type scale: Heading → Title → Body → Label
* Gunakan label untuk tombol dan small UI
* Pastikan kontras teks terhadap background

## 4. Spacing System
* Dasar: 4dp satuan
* Tokens: xs: 4, sm: 8, md: 12, lg: 16, xl: 24, xxl: 32

### Spacing Rules
* Gunakan spasing token
* Rata-grid untuk komponen layout
* Margin horizontal umum: 16dp

## 5. Layout & Safe Area
* Respect safe area
* Struktur: Top Bar → Content → Floating Action (jika ada)
* Margin horizontal standar: 16dp

## 6. Touch & Interaction
* Minimum touch target: 48dp (Android Material)
* Feedback: Ripple effect (Android)
* Tombol height minimal 48dp, radius 8-12dp

## 7. Navigation Patterns
### Top App Bar
* Judul kiri, aksi kanan
* Tombol navigasi kiri (back arrow)

### Navigation Flow
* Stack-based navigation
* Modal untuk dialog & aksi sementara
* Pop upTo untuk logout/bersihkan backstack

## 8. Components

### 8.1 Button Variants
**Filled:** height 52dp, radius 8dp, penuh lewar, warna #FFFFFF container, #000000 teks  
**Outlined:** height 48dp, radius 8dp, border 1dp warna #7B7B7B, teks warna isi  
**Text:** height 32dp, radius 0, teks warna Primary

### 8.2 Card
* Background: Surface (#FFFFFF light, #0E0E0E dark)
* Radius: 12dp
* Padding: 16dp (md spacing)
* Elevation: 1dp untuk card biasa, 4dp untuk card yang terangkat

### 8.3 List
* Rows terstruktur dengan divider
* Leading icon 24dp, trailing icon opsional
* Clickable row dengan ripple effect

### 8.4 Input (Text Field)
* Latar: Surface (#FFFFFF light, #0E0E0E dark)
* Border: Outline (#7B7B7B light, #5A5A5A dark)
* Focus Border: Primary (#FFFFFF saat fokus)
* Label: TextPrimary saat fokus, TextSecondary saat tidak fokus
* Placeholder: TextSecondary
* Cursor: Warna kontras
* Minimum height: 48dp

### 8.5 Status Chip
* Border: 1dp warna Outline
* Radius: 20dp
* Tersedia: latar putih, teks hijau tua #5C5C5C
* Terjual: latar transparan/abu-abu, teks #8C8C8C

## 9. Motion
* Duration: 150–300ms
* Easing: Material easing curves
* Transisi antar screen fade 200ms

## 10. Elevation & Depth
* Elevation levels: 0dp (background), 1dp (card), 2dp (elevated), 4dp (dialog, overlay)
* Shadow warna: abu dengan alpha

## 11. Iconography
* Material Icons (Icons.Default.*)
* Ukuran: Small 18dp, Default 24dp, Large 32dp
* Warna: TextPrimary atau Icon default warna

## 12. Accessibility
* Kontras minimum 4.5:1 untuk text normal, 3:1 untuk large text
* Ukuran touch target minimal 48dp
* Label yang jelas untuk setiap input

## 13. Platform Adaptation (Android)
* Full Material behavior: ripple effect, elevation native
* Native feel prioritized

## 14. Do / Don't

### Do
* ✅ Ikuti Material system secara konsisten
* ✅ Gunakan semantic tokens
* ✅ Gunakan grayscale palette hanya: #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF
* ✅ Maintain predictable behavior antar screen
* ✅ Gunakan elevation untuk hierarki visual

### Don't
* ❌ Mix non-Material styles
* ❌ Override system patterns arbitrari
* ❌ Gunakan warna di luar palet grayscale
* ❌ Inconsistent elevation atau warna antar komponen