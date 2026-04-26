# Camperas - Aplikasi Pencarian Tenant

## Deskripsi
Camperas adalah aplikasi Android yang membantu pengguna menemukan dan menjelajahi berbagai tenant (warung makan, kedai kopi, dll) di sekitar mereka. Aplikasi ini dibangun menggunakan Jetpack Compose dan mengikuti arsitektur MVVM.

## Fitur yang Sudah Diimplementasikan

### Fase 1-3: ✅ Selesai
- Splash Screen dengan animasi
- Onboarding dengan 3 halaman
- Sistem autentikasi (Login & Register)
- Navigasi dengan Bottom Navigation
- Halaman Profile dan Survey

### Fase 4: ✅ Selesai
- **Halaman Beranda (Home)**
  - Search bar dengan UI modern
  - Daftar tenant pilihan dengan gambar
  - Pencarian real-time
  - UI yang responsif dan menarik
  
- **Halaman Peta (Map)**
  - Placeholder dengan pesan "masih dalam masa pengembangan"
  - UI yang menarik untuk fitur yang akan datang
  - Fokus pada implementasi beranda yang berfungsi penuh

## Teknologi yang Digunakan

### Frontend
- **Jetpack Compose** - UI toolkit modern
- **Material 3** - Design system
- **Navigation Compose** - Navigasi antar halaman
- **ViewModel & StateFlow** - State management

### Libraries
- **Coil** - Image loading dari internet
- **Lifecycle ViewModel Compose** - ViewModel integration

## Setup Project

### Prerequisites
- Android Studio Hedgehog atau yang lebih baru
- Android SDK 24+

### Installation
1. Clone repository ini
2. Buka project di Android Studio
3. Sync project dan build

## Struktur Project

```
app/src/main/java/com/example/camperas/
├── auth/           # Autentikasi (Login, Register)
├── data/           # Data models (User, Tenant)
├── home/           # Halaman Beranda
├── map/            # Halaman Peta
├── profile/        # Halaman Profile
├── survey/         # Halaman Survey
├── ui/theme/       # Theme dan styling
├── MainActivity.kt # Entry point
├── MainScreen.kt   # Main screen dengan navigation
└── NavGraph.kt     # Navigation configuration
```

## Fitur UI/UX

### Design Principles
- **Material 3** - Mengikuti design system Google terbaru
- **Responsive Layout** - Beradaptasi dengan berbagai ukuran layar
- **Accessibility** - Mendukung screen reader dan navigation
- **Dark/Light Theme** - Support untuk kedua tema

### Components
- **SearchBar** - Pencarian dengan rounded corners
- **Tenant Cards** - Card dengan gambar, rating, dan informasi
- **Google Maps** - Peta dengan custom styling
- **Floating Action Button** - Navigasi cepat di peta

## Screenshots

### Halaman Beranda
- Search bar dengan placeholder yang informatif
- Daftar tenant pilihan dalam horizontal scroll
- Setiap tenant ditampilkan dalam card yang menarik

### Halaman Peta
- Placeholder dengan pesan "masih dalam masa pengembangan"
- UI yang menarik untuk fitur yang akan datang
- Fokus pada implementasi beranda yang berfungsi penuh

## Development Notes

### State Management
- Menggunakan `StateFlow` untuk reactive UI
- ViewModel untuk business logic
- Composable functions yang stateless

### Image Loading
- Coil untuk loading gambar dari internet
- Loading indicator saat gambar sedang dimuat
- Error handling untuk gambar yang gagal dimuat

### Maps Integration
- Fitur peta akan diimplementasikan di fase selanjutnya
- Saat ini fokus pada fitur beranda yang berfungsi penuh

## Next Steps (Fase 5+)
- Implementasi detail tenant
- Sistem rating dan review
- Fitur favorit
- Push notifications
- Offline support
- Analytics dan crash reporting

## Contributing
1. Fork repository
2. Buat feature branch
3. Commit changes
4. Push ke branch
5. Buat Pull Request

## License
MIT License - lihat file LICENSE untuk detail

## Support
Untuk pertanyaan atau support, silakan buat issue di repository ini.
