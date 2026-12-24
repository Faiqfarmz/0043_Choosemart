
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val BerandaNavy = Color(0xFF172B4D)
private val BerandaBackground = Color(0xFFF3F5F9)

@Composable
fun BerandaScreen(
    onMulaiBelanja: () -> Unit,
    onLacakPesanan: () -> Unit,
    onLoginAdmin: () -> Unit,
    onPesananSaya: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BerandaBackground)
            .padding(20.dp)
    ) {
        Text(
            "CHOOSEMART",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = BerandaNavy
        )

        Text(
            "Belanja mudah, cepat, dan nyaman.",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                BerandaNavy,
                                Color(0xFF344F78)
                            )
                        )
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Text(
                        "Selamat Datang!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Temukan berbagai produk pilihan dan nikmati pengalaman belanja yang praktis bersama CHOOSEMART.",
                        color = Color.White.copy(alpha = 0.85f)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onMulaiBelanja,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "Mulai Belanja",
                            color = BerandaNavy,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Menu Utama",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = BerandaNavy
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuBeranda(
            judul = "Mulai Belanja",
            deskripsi = "Lihat dan pilih produk yang tersedia",
            onClick = onMulaiBelanja
        )

        MenuBeranda(
            judul = "Pesanan Saya",
            deskripsi = "Lihat riwayat pesanan yang pernah dibuat",
            onClick = onPesananSaya
        )

        MenuBeranda(
            judul = "Lacak Pesanan",
            deskripsi = "Periksa status pesanan menggunakan kode",
            onClick = onLacakPesanan
        )

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = onLoginAdmin,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "Login Administrator",
                color = BerandaNavy,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun MenuBeranda(
    judul: String,
    deskripsi: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                judul,
                color = BerandaNavy,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                deskripsi,
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
