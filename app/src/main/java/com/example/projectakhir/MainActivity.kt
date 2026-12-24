
package com.example.projectakhir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.session.AdminSession

import com.example.projectakhir.ui.screen.CheckoutScreen
import com.example.projectakhir.ui.screens.BerandaScreen
import com.example.projectakhir.ui.screens.DashboardAdminScreen
import com.example.projectakhir.ui.screens.DetailProdukScreen
import com.example.projectakhir.ui.screens.KatalogScreen
import com.example.projectakhir.ui.screens.KelolaKategoriScreen
import com.example.projectakhir.ui.screens.KelolaProdukScreen
import com.example.projectakhir.ui.screens.KeranjangScreen
import com.example.projectakhir.ui.screens.LoginAdminScreen
import com.example.projectakhir.ui.screens.PesananScreen
import com.example.projectakhir.ui.screens.LacakPesananScreen
import com.example.projectakhir.ui.screens.PesananSayaScreen
import com.example.projectakhir.ui.screens.KonfirmasiPesananScreen
import com.example.projectakhir.ui.theme.ProjectAkhirTheme
import com.example.projectakhir.viewmodel.KeranjangViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProjectAkhirTheme {

                val keranjangViewModel: KeranjangViewModel = viewModel()

                var halamanAktif by remember {
                    mutableStateOf("beranda")
                }

                var produkDipilih by remember {
                    mutableStateOf<Produk?>(null)
                }

                var kodePesananTerakhir by remember {
                    mutableStateOf("")
                }

                var totalPesananTerakhir by remember {
                    mutableStateOf("")
                }

                var noHpPelanggan by remember {
                    mutableStateOf("")
                }

                BackHandler(
                    enabled = halamanAktif != "beranda"
                ) {
                    when (halamanAktif) {
                        "katalog" -> halamanAktif = "beranda"
                        "detail" -> halamanAktif = "katalog"
                        "keranjang" -> halamanAktif = "katalog"
                        "checkout" -> halamanAktif = "keranjang"
                        "lacakPesanan" -> halamanAktif = "beranda"
                        "pesananSaya" -> halamanAktif = "beranda"
                        "checkoutBerhasil" -> halamanAktif = "beranda"
                        "login" -> halamanAktif = "beranda"

                        "dashboard" -> {
                            AdminSession.clear()
                            halamanAktif = "beranda"
                        }

                        "produk", "kategori", "pesanan" -> {
                            halamanAktif = "dashboard"
                        }

                        else -> halamanAktif = "beranda"
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when (halamanAktif) {

                        "beranda" -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                BerandaScreen(
                                    onMulaiBelanja = {
                                        halamanAktif = "katalog"
                                    },
                                    onLacakPesanan = {
                                        halamanAktif = "lacakPesanan"
                                    },
                                    onLoginAdmin = {
                                        halamanAktif = "login"
                                    },
                                    onPesananSaya = {
                                        halamanAktif = "pesananSaya"
                                    }
                                )
                            }
                        }

                        "katalog" -> {
                            KatalogScreen(
                                modifier = Modifier.padding(innerPadding),
                                onProdukClick = { produk ->
                                    produkDipilih = produk
                                    halamanAktif = "detail"
                                },
                                onKeranjangClick = {
                                    halamanAktif = "keranjang"
                                }
                            )
                        }

                        "detail" -> {
                            val produk = produkDipilih

                            if (produk != null) {
                                DetailProdukScreen(
                                    produk = produk,
                                    onKembali = {
                                        halamanAktif = "katalog"
                                    },
                                    onTambahKeranjang = { item ->
                                        val berhasil =
                                            keranjangViewModel.tambahProduk(item)

                                        if (berhasil) {
                                            halamanAktif = "keranjang"
                                        }
                                    }
                                )
                            } else {
                                halamanAktif = "katalog"
                            }
                        }

                        "keranjang" -> {
                            KeranjangScreen(
                                modifier = Modifier.padding(innerPadding),
                                keranjangViewModel = keranjangViewModel,
                                onKembali = {
                                    halamanAktif = "katalog"
                                },
                                onCheckout = {
                                    halamanAktif = "checkout"
                                }
                            )
                        }

                        "checkout" -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                CheckoutScreen(
                                    keranjangViewModel = keranjangViewModel,
                                    onBack = {
                                        halamanAktif = "keranjang"
                                    },
                                    onCheckoutBerhasil = {
                                            kode,
                                            nama,
                                            hp,
                                            alamat,
                                            metode,
                                            total ->

                                        kodePesananTerakhir = kode
                                        totalPesananTerakhir = total
                                        noHpPelanggan = hp

                                        halamanAktif = "checkoutBerhasil"
                                    }
                                )
                            }
                        }

                        "checkoutBerhasil" -> {
                            KonfirmasiPesananScreen(
                                kodePesanan = kodePesananTerakhir,
                                totalHarga = totalPesananTerakhir,
                                onPesananSaya = {
                                    halamanAktif = "pesananSaya"
                                },
                                onBeranda = {
                                    halamanAktif = "beranda"
                                }
                            )
                        }

                        "pesananSaya" -> {
                            PesananSayaScreen(
                                noHp = noHpPelanggan,
                                onKembali = {
                                    halamanAktif = "beranda"
                                },
                                onLacakPesanan = { _, hp ->
                                    noHpPelanggan = hp
                                    halamanAktif = "lacakPesanan"
                                }
                            )
                        }

                        "lacakPesanan" -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                LacakPesananScreen(
                                    onKembali = {
                                        halamanAktif = "beranda"
                                    }
                                )
                            }
                        }

                        "login" -> {
                            LoginAdminScreen(
                                modifier = Modifier.padding(innerPadding),
                                onLoginSuccess = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        "dashboard" -> {
                            DashboardAdminScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKelolaProduk = {
                                    halamanAktif = "produk"
                                },
                                onKelolaKategori = {
                                    halamanAktif = "kategori"
                                },
                                onKelolaPesanan = {
                                    halamanAktif = "pesanan"
                                },
                                onLogout = {
                                    AdminSession.clear()
                                    halamanAktif = "beranda"
                                }
                            )
                        }

                        "produk" -> {
                            KelolaProdukScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKembali = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        "kategori" -> {
                            KelolaKategoriScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKembali = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        "pesanan" -> {
                            PesananScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKembali = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
