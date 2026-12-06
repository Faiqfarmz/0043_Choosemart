# CHOOSEMART – Laporan Progres Pengembangan Project 

## 1. Deskripsi Project

CHOOSEMART merupakan aplikasi marketplace berbasis Android yang dikembangkan untuk membantu memperkenalkan dan mengelola produk UMKM secara digital.

Project ini dikembangkan menggunakan Kotlin dengan Jetpack Compose untuk bagian Android, serta Express.js dan MySQL untuk backend. Pengembangan dilakukan menggunakan arsitektur MVVM dan Repository agar pengelolaan data serta komunikasi antara aplikasi dan API lebih terstruktur.

## 2. Progres Pengerjaan

Berikut merupakan rincian tahapan pengembangan CHOOSEMART berdasarkan riwayat commit GitHub.

### Minggu Pengerjaan: 26 November – 7 Desember 2026

| No. | Tanggal | Commit | Deskripsi Pengerjaan |
|---|---|---|---|
| 1 | 26 Nov 2026 | Inisialisasi project CHOOSEMART | Membuat project Android CHOOSEMART sebagai dasar pengembangan aplikasi. |
| 2 | 26 Nov 2026 | Membuat struktur awal arsitektur MVVM | Menyiapkan struktur package dan pemisahan komponen aplikasi menggunakan pola MVVM. |
| 3 | 26 Nov 2026 | Mengintegrasikan Retrofit dan arsitektur Repository | Mengintegrasikan Retrofit sebagai library komunikasi HTTP dan menyiapkan Repository untuk pengelolaan data. |
| 4 | 27 Nov 2026 | Membuat model respons dan repository API produk | Membuat model data respons API dan Repository untuk mengambil serta mengelola data produk. |
| 5 | 28 Nov 2026 | Membuat ViewModel untuk pengelolaan data produk | Mengembangkan ViewModel sebagai penghubung antara Repository dan tampilan aplikasi. |
| 6 | 29 Nov 2026 | Menghubungkan aplikasi Android dengan API backend | Menghubungkan aplikasi Android dengan layanan backend agar data produk dapat diakses melalui API. |
| 7 | 29 Nov 2026 | Menambahkan model dan repository login admin | Membuat model autentikasi dan Repository untuk proses login Admin. |
| 8 | 30 Nov 2026 | Membuat ViewModel autentikasi admin | Mengembangkan ViewModel untuk menangani proses login dan status autentikasi Admin. |
| 9 | 30 Nov 2026 | Memisahkan repository backend dari Android | Memisahkan source code backend menjadi repository tersendiri agar pengembangan Android dan backend lebih terorganisasi. |
| 10 | Awal Des 2026 | Menambahkan halaman login untuk admin CHOOSEMART | Membuat tampilan login Admin sebagai akses menuju fitur pengelolaan aplikasi. |

## 3. Pengembangan Lanjutan Fitur CRUD Produk

Setelah tahapan awal pengembangan, project dilanjutkan dengan pengerjaan fitur pengelolaan produk pada halaman Admin.

Kegiatan yang dilakukan meliputi:

1. Menambahkan fungsi Repository untuk menambah produk.
2. Menambahkan fungsi Repository untuk mengedit produk.
3. Menambahkan fungsi Repository untuk menghapus produk.
4. Mengembangkan ViewModel untuk operasi CRUD produk.
5. Membuat tampilan CRUD produk pada halaman Admin.
6. Memperbaiki proses tambah dan edit produk agar komunikasi antara Android dan backend berjalan sesuai format respons API.

## 4. Teknologi yang Digunakan

**Android Application**
- Kotlin
- Jetpack Compose
- Material Design 3
- Retrofit
- Gson
- OkHttp
- ViewModel
- StateFlow
- MVVM Architecture

**Backend**
- Node.js
- Express.js
- MySQL
- REST API
- JSON Web Token (JWT)
- bcryptjs

**Tools**
- Android Studio
- Visual Studio Code
- Postman
- Git
- GitHub

## 5. Hasil Pengerjaan

Berdasarkan tahapan pengembangan yang telah dilakukan, hasil sementara project CHOOSEMART meliputi:

- Project Android berhasil dibuat dan memiliki struktur arsitektur MVVM.
- Aplikasi Android berhasil dihubungkan dengan backend melalui Retrofit.
- Model data dan Repository produk telah dikembangkan.
- Fitur autentikasi Admin telah dikembangkan.
- Halaman login Admin telah dibuat.
- Backend telah dipisahkan dari repository Android.
- Fitur tambah, edit, dan hapus produk telah dikembangkan.
- Halaman pengelolaan produk pada Admin telah dibuat.
- Proses tambah dan edit produk telah diuji dan berhasil diperbaiki.

## 6. Repository Project

**Repository Android:**

https://github.com/Faiqfarmz/0043_Choosemart

**Repository Backend:**

https://github.com/Faiqfarmz/CHOOSEMART-Backend

## 7. Kesimpulan

Selama proses pengembangan, CHOOSEMART telah mengalami perkembangan dari tahap inisialisasi project, penerapan arsitektur MVVM, integrasi API backend, pengembangan autentikasi Admin, hingga implementasi fitur pengelolaan produk.

Pengembangan selanjutnya akan difokuskan pada penyempurnaan katalog produk dan implementasi fitur marketplace lainnya sesuai kebutuhan project akhir.

---

**Developer:** Faiqfarmz

**Project:** CHOOSEMART

**Mata Kuliah:** Pengembangan Aplikasi Mobile (PAM)
