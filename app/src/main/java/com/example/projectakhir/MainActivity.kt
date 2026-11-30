
package com.example.projectakhir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projectakhir.ui.screens.DashboardAdminScreen
import com.example.projectakhir.ui.screens.LoginAdminScreen
import com.example.projectakhir.ui.theme.ProjectAkhirTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ProjectAkhirTheme {

                var halamanAktif by remember {
                    mutableStateOf("login")
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when (halamanAktif) {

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
                                onLogout = {
                                    halamanAktif = "login"
                                }
                            )
                        }

                        "produk" -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                                    .padding(20.dp)
                            ) {
                                Text(
                                    text = "Kelola Produk",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Text("Halaman pengelolaan produk akan dibuat pada tahap berikutnya.")

                                Spacer(modifier = Modifier.height(16.dp))

                                Button(
                                    onClick = {
                                        halamanAktif = "dashboard"
                                    }
                                ) {
                                    Text("Kembali ke Dashboard")
                                }
                            }
                        }

                        "kategori" -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                                    .padding(20.dp)
                            ) {
                                Text(
                                    text = "Kelola Kategori",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Text("Halaman pengelolaan kategori akan dibuat pada tahap berikutnya.")

                                Spacer(modifier = Modifier.height(16.dp))

                                Button(
                                    onClick = {
                                        halamanAktif = "dashboard"
                                    }
                                ) {
                                    Text("Kembali ke Dashboard")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
