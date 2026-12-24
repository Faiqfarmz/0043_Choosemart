
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import java.text.NumberFormat
import java.util.Locale

private val KonfirmasiNavy = Color(0xFF172B4D)

@Composable
fun KonfirmasiPesananScreen(
    kodePesanan: String,
    totalHarga: String,
    onPesananSaya: () -> Unit,
    onBeranda: () -> Unit
) {
    val clipboard = LocalClipboardManager.current

    val nominal = totalHarga.toDoubleOrNull() ?: 0.0
    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "✓",
            color = Color(0xFF2E9D68),
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Pesanan Berhasil!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = KonfirmasiNavy
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Terima kasih sudah berbelanja di CHOOSEMART.",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF3F5F9)
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    "Kode Pesanan",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        kodePesanan,
                        modifier = Modifier.weight(1f),
                        color = KonfirmasiNavy,
                        fontWeight = FontWeight.Bold
                    )

                    TextButton(
                        onClick = {
                            clipboard.setText(
                                AnnotatedString(kodePesanan)
                            )
                        }
                    ) {
                        Text("Salin")
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 14.dp)
                )

                Text(
                    "Total Pembayaran",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    formatRupiah.format(nominal),
                    color = KonfirmasiNavy,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onPesananSaya,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = KonfirmasiNavy
            )
        ) {
            Text("Lihat Pesanan Saya")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBeranda,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "Kembali ke Beranda",
                color = KonfirmasiNavy
            )
        }
    }
}
