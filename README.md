# CHOOSEMART – Laporan Progres Pengembangan Project

## 1. Deskripsi Project

CHOOSEMART merupakan aplikasi marketplace berbasis Android yang dikembangkan untuk membantu memperkenalkan dan mengelola produk UMKM secara digital.

Project ini dikembangkan menggunakan Kotlin dengan Jetpack Compose untuk bagian Android, serta Express.js dan MySQL untuk backend. Pengembangan dilakukan menggunakan arsitektur MVVM dan Repository agar pengelolaan data serta komunikasi antara aplikasi dan API lebih terstruktur.

Aplikasi CHOOSEMART memiliki dua jenis pengguna, yaitu pelanggan dan admin. Pelanggan dapat melihat produk, melakukan pembelian, serta melacak pesanan. Sementara itu, admin dapat mengelola produk, kategori, dan transaksi pelanggan.

## 2. Progres Pengerjaan

Pengembangan CHOOSEMART dilakukan secara bertahap mulai dari pembuatan project, integrasi backend, pengembangan fitur utama, hingga penyempurnaan sistem transaksi.

### Minggu Pertama – Inisialisasi Project dan Pengembangan Dasar

**Periode pengerjaan: 26 November – 7 Desember 2026**

Pada minggu pertama, pengerjaan difokuskan pada pembuatan struktur awal aplikasi Android, penerapan arsitektur MVVM, integrasi API, serta pengembangan autentikasi admin.

| No. | Tanggal | Commit | Deskripsi Pengerjaan |
|---|---|---|---|
| 1 | 26 Nov 2026 | Inisialisasi project CHOOSEMART | Membuat project Android CHOOSEMART sebagai dasar pengembangan aplikasi. |
| 2 | 26 Nov 2026 | Membuat struktur awal arsitektur MVVM | Menyiapkan struktur package dan pemisahan komponen aplikasi menggunakan pola MVVM. |
| 3 | 26 Nov 2026 | Mengintegrasikan Retrofit dan arsitektur Repository | Mengintegrasikan Retrofit sebagai library komunikasi HTTP dan menyiapkan Repository untuk pengelolaan data. |
| 4 | 27 Nov 2026 | Membuat model respons dan repository API produk | Membuat model data respons API dan Repository untuk mengambil serta mengelola data produk. |
| 5 | 28 Nov 2026 | Membuat ViewModel untuk pengelolaan data produk | Mengembangkan ViewModel sebagai penghubung antara Repository dan tampilan aplikasi. |
| 6 | 29 Nov 2026 | Menghubungkan aplikasi Android dengan API backend | Menghubungkan aplikasi Android dengan layanan backend agar data produk dapat diakses melalui API. |
| 7 | 29 Nov 2026 | Menambahkan model dan repository login admin | Membuat model autentikasi dan Repository untuk proses login admin. |
| 8 | 30 Nov 2026 | Membuat ViewModel autentikasi admin | Mengembangkan ViewModel untuk menangani proses login dan status autentikasi admin. |
| 9 | 30 Nov 2026 | Memisahkan repository backend dari Android | Memisahkan source code backend menjadi repository tersendiri agar pengembangan Android dan backend lebih terorganisasi. |
| 10 | Awal Des 2026 | Menambahkan halaman login untuk admin CHOOSEMART | Membuat tampilan login admin sebagai akses menuju fitur pengelolaan aplikasi. |

**Hasil Minggu Pertama:**

- Project Android berhasil dibuat.
- Struktur arsitektur MVVM mulai diterapkan.
- Retrofit dan Repository berhasil diintegrasikan.
- Model data dan Repository produk telah dikembangkan.
- Aplikasi mulai terhubung dengan backend.
- Fitur autentikasi admin mulai dikembangkan.
- Halaman login admin telah dibuat.
- Backend telah dipisahkan ke repository tersendiri.

### Minggu Kedua – Pengembangan Fitur Produk dan Admin

Pada minggu kedua, pengembangan difokuskan pada penyempurnaan antarmuka aplikasi, pengelolaan produk, kategori, dan dashboard admin.

#### 1. Pengembangan Halaman Beranda

- Membuat tampilan halaman beranda aplikasi.
- Menambahkan navigasi menuju katalog produk dan fitur lainnya.
- Menyesuaikan tampilan menggunakan tema warna navy dan putih.
- Mengembangkan antarmuka menggunakan Jetpack Compose.

#### 2. Pengembangan Katalog Produk

- Membuat halaman katalog produk.
- Menampilkan daftar produk dari database melalui REST API.
- Menampilkan informasi nama produk, harga, stok, kategori, deskripsi, dan gambar.
- Mengembangkan halaman detail produk.
- Menambahkan tampilan kategori produk.

#### 3. Pengembangan Autentikasi Admin

- Menyempurnakan halaman login admin.
- Menghubungkan proses login dengan backend.
- Mengimplementasikan autentikasi menggunakan JSON Web Token (JWT).
- Menambahkan pengelolaan sesi admin.
- Menambahkan validasi input login.

#### 4. Pengembangan Dashboard Admin

- Membuat halaman dashboard admin.
- Menambahkan navigasi untuk pengelolaan produk, kategori, dan pesanan.
- Mengembangkan tampilan halaman pengelolaan data.

#### 5. Pengembangan CRUD Produk

- Menambahkan fungsi Repository untuk menambah produk.
- Menambahkan fungsi Repository untuk mengedit produk.
- Menambahkan fungsi Repository untuk menghapus produk.
- Mengembangkan ViewModel untuk operasi CRUD produk.
- Membuat tampilan CRUD produk pada halaman admin.
- Menambahkan validasi input produk.
- Memperbaiki proses tambah dan edit produk agar komunikasi antara Android dan backend berjalan sesuai format respons API.

#### 6. Pengembangan Kategori

- Membuat halaman pengelolaan kategori.
- Menambahkan fitur tambah kategori.
- Menambahkan fitur edit kategori.
- Menambahkan fitur hapus kategori.
- Menghubungkan pengelolaan kategori dengan backend.

#### 7. Pengembangan Backend

- Mengembangkan controller untuk pengelolaan produk.
- Mengembangkan routes untuk API produk.
- Mengembangkan autentikasi admin.
- Menghubungkan backend dengan database MySQL melalui Laragon.
- Mengatur komunikasi data menggunakan format JSON.

**Hasil Minggu Kedua:**

Aplikasi telah memiliki halaman beranda, katalog produk, detail produk, login admin, dashboard admin, serta fitur pengelolaan produk dan kategori yang terhubung dengan backend.

### Minggu Ketiga – Pengembangan Transaksi dan Integrasi Sistem

Pada minggu ketiga, pengembangan difokuskan pada implementasi proses transaksi pelanggan, pengelolaan pesanan admin, serta integrasi keseluruhan fitur aplikasi.

#### 1. Pengembangan Keranjang Belanja

- Membuat halaman keranjang belanja.
- Menambahkan produk ke keranjang.
- Mengatur jumlah produk yang dibeli.
- Menghitung subtotal dan total harga secara otomatis.
- Menambahkan fitur penghapusan produk dari keranjang.

#### 2. Pengembangan Checkout

- Membuat halaman checkout.
- Menambahkan formulir data pelanggan.
- Menambahkan input nama pelanggan, nomor HP, dan alamat.
- Menyediakan pilihan metode pembayaran Transfer Bank, E-Wallet, dan COD.
- Menghubungkan proses checkout dengan backend.
- Menyimpan transaksi ke database MySQL.

#### 3. Pengembangan Konfirmasi Pesanan

- Membuat halaman konfirmasi setelah checkout berhasil.
- Menampilkan kode pesanan yang dihasilkan backend.
- Menampilkan informasi transaksi pelanggan.
- Menyediakan fitur menyalin kode pesanan.

#### 4. Pengembangan Pelacakan Pesanan

- Membuat fitur pelacakan pesanan pelanggan.
- Menggunakan kode pesanan dan nomor HP untuk mencari transaksi.
- Menampilkan informasi pesanan dan status transaksi.
- Menghubungkan fitur pelacakan dengan endpoint backend.

#### 5. Pengembangan Riwayat Pesanan Pelanggan

- Membuat halaman Pesanan Saya.
- Menambahkan fitur mengambil riwayat pesanan berdasarkan nomor HP.
- Menampilkan daftar transaksi pelanggan.
- Menampilkan kode pesanan, total harga, metode pembayaran, dan status pesanan.
- Menambahkan akses menuju halaman pelacakan dari daftar pesanan.

#### 6. Pengembangan Manajemen Pesanan Admin

- Membuat halaman pengelolaan pesanan admin.
- Menampilkan daftar pesanan yang masuk.
- Menampilkan detail transaksi pelanggan.
- Menambahkan fitur perubahan status pesanan.
- Menggunakan status Menunggu Pembayaran, Diproses, Selesai, dan Dibatalkan.

#### 7. Integrasi dan Pengujian

- Mengintegrasikan aplikasi Android dengan backend menggunakan Retrofit.
- Memastikan komunikasi data melalui REST API.
- Menguji proses pengambilan data produk.
- Menguji proses login admin.
- Menguji proses checkout dan penyimpanan pesanan.
- Menguji fitur riwayat dan pelacakan pesanan.
- Memperbaiki kesalahan dan menyempurnakan antarmuka aplikasi.

**Hasil Minggu Ketiga:**

Fitur transaksi pelanggan dan pengelolaan pesanan admin telah dikembangkan dan diintegrasikan dengan backend serta database MySQL.

## 3. Teknologi yang Digunakan

### Android Application

- Kotlin
- Jetpack Compose
- Material Design 3
- Retrofit
- Gson
- OkHttp
- ViewModel
- StateFlow
- MVVM Architecture
- Repository Pattern

### Backend

- Node.js
- Express.js
- MySQL
- REST API
- JSON Web Token (JWT)
- bcryptjs

### Tools

- Android Studio
- Visual Studio Code
- Postman
- Laragon
- Git
- GitHub

## 4. Arsitektur Sistem

Aplikasi Android menggunakan pola arsitektur MVVM dan Repository Pattern untuk memisahkan antarmuka, pengelolaan state, serta akses data.

Alur komunikasi sistem:

```text
Android Application
       |
       v
Jetpack Compose UI
       |
       v
ViewModel
       |
       v
Repository
       |
       v
Retrofit API Service
       |
       v
Node.js + Express.js
       |
       v
MySQL Database
```

Dengan arsitektur tersebut, proses pengelolaan data dan komunikasi antara aplikasi Android dengan backend menjadi lebih terstruktur.

## 5. Hasil Akhir Project

Setelah melalui tahapan pengembangan, CHOOSEMART telah memiliki aplikasi Android yang terintegrasi dengan backend dan database MySQL.

### Fitur Pelanggan

- Melihat halaman beranda.
- Melihat katalog produk.
- Melakukan pencarian produk.
- Melihat produk berdasarkan kategori.
- Melihat detail produk.
- Menambahkan produk ke keranjang.
- Mengatur jumlah pembelian.
- Melakukan checkout.
- Memilih metode pembayaran.
- Mendapatkan kode pesanan.
- Menyalin kode pesanan.
- Melihat riwayat pesanan.
- Melacak status pesanan.

### Fitur Admin

- Login admin menggunakan autentikasi JWT.
- Melihat dashboard admin.
- Mengelola data produk.
- Menambahkan produk.
- Mengedit produk.
- Menghapus produk.
- Mengelola kategori.
- Melihat daftar pesanan.
- Melihat detail pesanan.
- Memperbarui status pesanan.

## 6. Repository Project

**Repository Android:**

https://github.com/Faiqfarmz/0043_Choosemart

**Repository Backend:**

https://github.com/Faiqfarmz/CHOOSEMART-Backend

Kedua repository dikembangkan secara terpisah agar pengelolaan aplikasi Android dan backend lebih terorganisasi.

## 7. Kesimpulan

Selama proses pengembangan, CHOOSEMART mengalami perkembangan dari tahap inisialisasi project, penerapan arsitektur MVVM, integrasi API backend, pengembangan autentikasi admin, hingga implementasi fitur marketplace dan transaksi pelanggan.

Melalui penerapan Kotlin, Jetpack Compose, MVVM, Repository Pattern, Retrofit, Node.js, Express.js, dan MySQL, aplikasi dikembangkan dengan pemisahan tanggung jawab yang lebih terstruktur.

Project ini menjadi implementasi pengembangan aplikasi mobile yang mengintegrasikan antarmuka Android, REST API, autentikasi admin, dan database untuk mendukung proses penjualan produk UMKM secara digital.

---

**Developer:** Faiqfarmz

**Project:** CHOOSEMART

**Mata Kuliah:** Pengembangan Aplikasi Mobile (PAM)
