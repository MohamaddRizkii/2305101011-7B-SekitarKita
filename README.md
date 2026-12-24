#  SekitarKita

### Aplikasi Berbagi Informasi Permasalahan Lingkungan dan Fasilitas Umum Berbasis Android

---

##  Identitas Mahasiswa

| Keterangan | Informasi |
|---|---|
| **Nama** | Mohamad Rizki |
| **NIM** | 2305101011 |
| **Kelas** | 7B-TIF |
| **Program Studi** | Teknik Informatika |
| **Mata Kuliah** | Pemrograman Mobile |
| **Tahun Akademik** | 2026/2027 |

---

##  Deskripsi Proyek

**SekitarKita** merupakan aplikasi mobile berbasis Android yang dikembangkan sebagai media untuk berbagi informasi mengenai permasalahan lingkungan dan fasilitas umum di sekitar masyarakat.

Permasalahan seperti jalan rusak, lampu penerangan jalan yang mati, sampah, drainase, kemacetan, dan kondisi fasilitas umum lainnya sering ditemukan dalam kehidupan sehari-hari. Informasi mengenai permasalahan tersebut terkadang belum terdokumentasi dengan baik dan sulit diketahui oleh orang lain.

Oleh karena itu, SekitarKita dikembangkan agar pengguna dapat membuat dan membagikan informasi mengenai permasalahan di lingkungan sekitarnya melalui postingan yang dilengkapi foto, judul, deskripsi, kategori, dan lokasi.

Aplikasi ini menggunakan konsep penyimpanan data lokal sehingga dapat digunakan tanpa memerlukan koneksi ke server atau akun online. Seluruh data aplikasi disimpan menggunakan **Room Database (SQLite)** pada perangkat Android.

##  Tujuan Pengembangan

1. Memudahkan pengguna dalam membagikan informasi mengenai permasalahan lingkungan dan fasilitas umum.
2. Menyediakan media dokumentasi permasalahan melalui foto dan deskripsi.
3. Memudahkan pengguna menemukan informasi berdasarkan kata kunci dan kategori.
4. Menyediakan fitur interaksi antarprofil melalui like dan komentar.
5. Menerapkan penggunaan database lokal untuk menyimpan data aplikasi secara permanen pada perangkat.

---

##  Fitur Aplikasi

### 1. Beranda
Menampilkan daftar postingan mengenai permasalahan lingkungan dan fasilitas umum yang telah dibuat oleh pengguna.

### 2. Tambah Postingan
Pengguna dapat membuat postingan baru dengan mengisi:
- Judul postingan.
- Deskripsi permasalahan.
- Kategori permasalahan.
- Lokasi kejadian.
- Foto pendukung.

### 3. Pencarian
Mencari postingan berdasarkan kata kunci tertentu.

### 4. Filter Kategori
Menampilkan postingan berdasarkan kategori yang tersedia, seperti:
- Semua
- Jalan Rusak
- Penerangan Jalan
- Sampah
- Drainase
- Kemacetan
- Fasilitas Umum
- Lainnya

### 5. Like
Pengguna dapat memberikan atau membatalkan tanda suka pada postingan.

### 6. Komentar
Pengguna dapat memberikan komentar pada postingan serta menghapus komentar miliknya sendiri.

### 7. Bookmark
Menyimpan postingan yang dianggap penting agar dapat dilihat kembali.

### 8. Tersimpan
Menampilkan daftar postingan yang telah disimpan oleh profil aktif.

### 9. Manajemen Profil
Pengguna dapat membuat profil baru, berpindah profil, dan mengubah nama profil.

### 10. Hapus Postingan
Pengguna dapat menghapus postingan yang dibuat oleh profilnya sendiri.

### 11. Hapus Profil
Pengguna dapat menghapus profil lain yang tidak sedang digunakan.

---

##  Teknologi yang Digunakan

### Mobile

| Teknologi | Keterangan |
|---|---|
| **Bahasa Pemrograman** | Kotlin |
| **Framework UI** | Jetpack Compose |
| **UI Design** | Material Design 3 |
| **Database Lokal** | Room Database (SQLite) |
| **Image Loading** | Coil |
| **IDE** | Android Studio |
| **Build System** | Gradle |

### Backend

Aplikasi ini tidak menggunakan backend terpisah maupun REST API. Seluruh proses pengolahan data dilakukan secara lokal pada perangkat Android.

### Database

| Keterangan | Informasi |
|---|---|
| **DBMS** | SQLite |
| **Library** | Room Persistence Library |
| **Nama Database** | `sekitarkita_database` |
| **Penyimpanan** | Lokal pada perangkat Android |

---

##  Arsitektur Aplikasi

SekitarKita menggunakan arsitektur aplikasi Android dengan pemisahan antara tampilan, pengelolaan data, dan penyimpanan database.

Berikut penjelasan setiap bagian:

### 1. Presentation Layer
Dibangun menggunakan **Jetpack Compose** untuk menampilkan antarmuka aplikasi dan menerima interaksi dari pengguna.

### 2. Repository Layer
Menggunakan `AppRepository` sebagai penghubung antara bagian aplikasi dengan DAO untuk mengelola proses pengambilan dan penyimpanan data.

### 3. Data Layer
Menggunakan Room Database untuk mengelola proses penyimpanan, pengubahan, dan pengambilan data.

### 4. Local Database
Menggunakan SQLite sebagai tempat penyimpanan data postingan, komentar, profil, like, dan bookmark.

**Alur pengolahan data aplikasi:**

```text
Pengguna
   |
   v
Jetpack Compose
   |
   v
AppRepository
   |
   v
DAO
   |
   v
Room Database (SQLite)
```

---

##  Struktur Repository

Berikut struktur folder repository SekitarKita:

```text
SekitarKita/
│
├── mobile/
│   └── SekitarKita/
│       ├── app/
│       │   └── src/
│       │       └── main/
│       │           ├── java/
│       │           │   └── com/example/sekitarkita/
│       │           │       ├── data/
│       │           │       ├── repository/
│       │           │       ├── ui/
│       │           │       └── MainActivity.kt
│       │           │
│       │           └── AndroidManifest.xml
│       │
│       ├── gradle/
│       ├── build.gradle.kts
│       ├── settings.gradle.kts
│       └── gradlew
│
├── database/
│   ├── dokumentasi-database.md
│   └── screenshots/
│
├── screenshots/
│   ├── beranda.png
│   ├── cari.png
│   ├── tambah-postingan.png
│   ├── tersimpan.png
│   └── profil.png
│
├── apk/
│   └── SekitarKita.apk
│
└── README.md
```

### Keterangan Folder

| Folder/File | Fungsi |
|---|---|
| `mobile/` | Menyimpan source code project Android. |
| `database/` | Menyimpan dokumentasi struktur database dan bukti database lokal. |
| `screenshots/` | Menyimpan dokumentasi tampilan aplikasi. |
| `apk/` | Menyimpan file APK hasil build aplikasi. |
| `README.md` | Dokumentasi utama repository. |

*Catatan: Struktur tersebut merupakan rancangan repository dan dapat disesuaikan dengan struktur folder yang digunakan saat pengumpulan.*

---

##  Persyaratan Menjalankan Aplikasi

Untuk menjalankan aplikasi SekitarKita, diperlukan beberapa perangkat lunak dan tools berikut:

1. **Android Studio** sebagai IDE pengembangan aplikasi.
2. **Android SDK** sesuai konfigurasi project.
3. **JDK** yang kompatibel dengan konfigurasi Gradle.
4. **Emulator Android** atau perangkat Android fisik.
5. **Kabel USB** apabila menjalankan aplikasi melalui perangkat fisik.

### Dependensi Utama

- Kotlin
- Jetpack Compose
- Material 3
- Room Database
- Coil

---

##  Cara Menjalankan Aplikasi

Ikuti langkah-langkah berikut untuk menjalankan project SekitarKita:

### 1. Clone Repository

Buka terminal atau Command Prompt, kemudian jalankan perintah:

```bash
git clone https://github.com/MohamaddRizkii/2305101011-7B-SekitarKita.git
```

### 2. Buka Project

1. Buka Android Studio.
2. Pilih menu **Open**.
3. Arahkan ke folder `mobile/SekitarKita`.
4. Tunggu hingga proses Gradle Sync selesai.

### 3. Jalankan Aplikasi

1. Hubungkan perangkat Android atau jalankan emulator.
2. Pastikan perangkat telah terdeteksi oleh Android Studio.
3. Klik tombol **Run**.
4. Tunggu hingga aplikasi SekitarKita berhasil dijalankan.

---

##  Konfigurasi Database

SekitarKita menggunakan **Room Database dengan SQLite** sebagai penyimpanan data lokal.

Database dibuat secara otomatis oleh Room ketika aplikasi pertama kali dijalankan. Oleh karena itu, tidak diperlukan konfigurasi koneksi server, pembuatan database MySQL, maupun import SQL secara manual.

### Informasi Database

- **Nama Database:** `sekitarkita_database`
- **Jenis Database:** SQLite
- **Library:** Room Persistence Library
- **Lokasi Penyimpanan:** Internal aplikasi pada perangkat Android.

### Entity Database

| No. | Entity | Fungsi |
|---|---|---|
| 1 | `PostEntity` | Menyimpan data postingan. |
| 2 | `CommentEntity` | Menyimpan data komentar. |
| 3 | `ProfileEntity` | Menyimpan data profil pengguna. |
| 4 | `LikeEntity` | Menyimpan data like. |
| 5 | `BookmarkEntity` | Menyimpan data bookmark. |

---

##  Screenshot Hasil Implementasi

Dokumentasi hasil implementasi aplikasi SekitarKita disimpan pada folder `screenshots/` di repository GitHub.

Screenshot yang disertakan meliputi:

1. Halaman Beranda.
2. Halaman Pencarian.
3. Halaman Buat Postingan.
4. Halaman Postingan Tersimpan.
5. Halaman Menu Profil.
6. Tambah Profil
7. Hapus Postingan
8. Komen Postingan

---

##  File APK

File APK aplikasi SekitarKita dapat ditemukan pada folder `apk/` setelah proses build selesai.

**Nama File:** `SekitarKita.apk`

File APK dapat digunakan untuk memasang dan menjalankan aplikasi secara langsung pada perangkat Android yang kompatibel.

---

##  Referensi

1. Android Developers. [Jetpack Compose](https://developer.android.com/develop/ui/compose).
2. Android Developers. [Room Persistence Library](https://developer.android.com/training/data-storage/room).
3. Kotlin Documentation. [Kotlin Programming Language](https://kotlinlang.org/docs/home.html).
4. Coil Documentation. [Coil for Android](https://coil-kt.github.io/coil/).

---

##  Informasi Project

| Keterangan | Informasi |
|---|---|
| **Nama Aplikasi** | SekitarKita |
| **Platform** | Android |
| **Jenis Aplikasi** | Aplikasi berbagi informasi lingkungan dan fasilitas umum |
| **Mata Kuliah** | Pemrograman Mobile |
| **Tahun Akademik** | 2026/2027 |

---

**SekitarKita — Berbagi Informasi, Peduli Lingkungan Sekitar.** 
