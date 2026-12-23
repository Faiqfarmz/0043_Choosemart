
package com.example.projectakhir

import android.os.Bundle
import androidx.activity.ComponentActivity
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

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when (halamanAktif) {

                        // BERANDA CHOOSEMART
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
                                    }
                                )
                            }
                        }

                        // KATALOG PRODUK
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

                        // DETAIL PRODUK
                        "detail" -> {
                            produkDipilih?.let { produk ->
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
                            }
                        }

                        // KERANJANG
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

                        // CHECKOUT
                        "checkout" -> {
                            CheckoutScreen(
                                keranjangViewModel = keranjangViewModel,
                                onBack = {
                                    halamanAktif = "keranjang"
                                }
                            )
                        }

                        // LACAK PESANAN
                        "lacakPesanan" -> {
                            LacakPesananScreen(
                                onKembali = {
                                    halamanAktif = "beranda"
                                }
                            )
                        }

                        // LOGIN ADMIN
                        "login" -> {
                            LoginAdminScreen(
                                modifier = Modifier.padding(innerPadding),
                                onLoginSuccess = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        // DASHBOARD ADMIN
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

                        // KELOLA PRODUK
                        "produk" -> {
                            KelolaProdukScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKembali = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        // KELOLA KATEGORI
                        "kategori" -> {
                            KelolaKategoriScreen(
                                modifier = Modifier.padding(innerPadding),
                                onKembali = {
                                    halamanAktif = "dashboard"
                                }
                            )
                        }

                        // MANAJEMEN PESANAN ADMIN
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
