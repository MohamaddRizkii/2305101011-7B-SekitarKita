# Pengumpulan UTS Pemrograman Mobile — SekitarKita

## Identitas Mahasiswa
* **Nama:** Mohamad Rizki
* **NIM:** 2305101011
* **Kelas:** 7B
* **Program Studi:** Teknik Informatika
* **Mata Kuliah:** Pemrograman Mobile
* **Tahun Akademik:** 2026/2027

---

## Deskripsi
Repository ini berisi *source code*, dokumentasi, dan hasil implementasi aplikasi mobile untuk pengerjaan Ujian Tengah Semester (UTS) mata kuliah **Pemrograman Mobile**.

Aplikasi yang dikembangkan bernama **SekitarKita**, yaitu aplikasi mobile untuk berbagi informasi mengenai kondisi lingkungan di sekitar pengguna, seperti jalan rusak, lampu jalan, sampah, drainase, kemacetan, dan fasilitas umum.

### Deskripsi Pengerjaan UTS
Pada pengerjaan UTS ini, fokus utama berada pada tahap perancangan dan implementasi antarmuka pengguna (*User Interface* / UI) aplikasi **SekitarKita** menggunakan **Jetpack Compose**. 

Aplikasi dirancang dengan konsep berbagi informasi lingkungan melalui tampilan seperti *feed* media sosial. Pengguna dapat melihat informasi yang tersedia, melakukan pencarian, memilih kategori informasi, menambahkan informasi baru, melihat informasi tersimpan, serta melihat halaman profil.

> **Catatan:** Pada tahap UTS, implementasi difokuskan pada tampilan antarmuka dan navigasi dasar antarhalaman. Pengembangan fitur penyimpanan data dan pengelolaan data secara permanen akan dilanjutkan pada tahap pengembangan berikutnya.

---

## Teknologi yang Digunakan
* **Bahasa Pemrograman:** Kotlin
* **Framework UI:** Jetpack Compose
* **UI Design:** Material 3
* **IDE:** Android Studio
* **Build System:** Gradle Kotlin DSL
* **Database:** Belum digunakan pada tahap UTS

---

## Fitur yang Diimplementasikan

### 1. Beranda
* Menampilkan daftar informasi lingkungan.
* Menampilkan kategori informasi.
* Menampilkan lokasi informasi.
* Menampilkan jumlah interaksi pada postingan.

### 2. Pencarian
* Mencari informasi berdasarkan kata kunci.
* Menampilkan hasil pencarian berdasarkan judul, deskripsi, lokasi, dan kategori.

### 3. Tambah Informasi
* Form untuk menambahkan informasi baru.
* Input judul informasi.
* Input deskripsi.
* Pemilihan kategori.
* Input lokasi.

### 4. Tersimpan
* Menyediakan halaman untuk melihat informasi yang disimpan.

### 5. Profil
* Menampilkan informasi profil pengguna.
* Menampilkan statistik informasi dan interaksi.

### 6. Navigasi Aplikasi
* Beranda
* Cari
* Tambah
* Tersimpan
* Profil

---

## Struktur Folder

```text
SekitarKita/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/
│           │       └── example/
│           │           └── sekitarkita/
│           │               ├── MainActivity.kt
│           │               │
│           │               ├── data/
│           │               │   ├── Post.kt
│           │               │   └── SamplePosts.kt
│           │               │
│           │               └── ui/
│           │                   ├── OtherPage.kt
│           │                   │
│           │                   ├── components/
│           │                   │   ├── BottomNavigation.kt
│           │                   │   └── CategorySelector.kt
│           │                   │
│           │                   ├── home/
│           │                   │   ├── HomeScreen.kt
│           │                   │   └── PostCard.kt
│           │                   │
│           │                   ├── post/
│           │                   │   └── AddPostScreen.kt
│           │                   │
│           │                   └── theme/
│           │                       ├── Color.kt
│           │                       ├── Theme.kt
│           │                       └── Type.kt
│           │
│           └── res/
│               └── ...
│
├── screenshots/
│   ├── beranda.png
│   ├── cari.png
│   ├── tambah.png
│   ├── tersimpan.png
│   └── profil.png
│
└── README.md
