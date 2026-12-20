
package com.example.projectakhir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.session.AdminSession

import com.example.projectakhir.ui.screen.CheckoutScreen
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

                        "beranda" -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Text(
                                    text = "CHOOSEMART",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold
                                )

                                Text("Choose Local, Support Local.")

                                Spacer(modifier = Modifier.height(32.dp))

                                Button(
                                    onClick = {
                                        halamanAktif = "katalog"
                                    }
                                ) {
                                    Text("Mulai Belanja")
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        halamanAktif = "lacakPesanan"
                                    }
                                ) {
                                    Text("Lacak Pesanan")
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        halamanAktif = "login"
                                    }
                                ) {
                                    Text("Login Admin")
                                }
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
                            CheckoutScreen(
                                keranjangViewModel = keranjangViewModel,
                                onBack = {
                                    halamanAktif = "keranjang"
                                }
                            )
                        }

                        "lacakPesanan" -> {
                            LacakPesananScreen(
                                onKembali = {
                                    halamanAktif = "beranda"
                                }
                            )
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
