
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.viewmodel.LacakPesananViewModel
import java.text.NumberFormat
import java.util.Locale

private val LacakNavy = Color(0xFF172B4D)
private val LacakBackground = Color(0xFFF3F5F9)
private val LacakSoftNavy = Color(0xFFE8EDF5)

@Composable
fun LacakPesananScreen(
    onKembali: () -> Unit,
    viewModel: LacakPesananViewModel = viewModel()
) {
    var kodePesanan by remember { mutableStateOf("") }
    var noHp by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val pesanan by viewModel.pesanan.collectAsState()
    val error by viewModel.error.collectAsState()

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("id-ID")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LacakBackground)
    ) {

        // HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp)
        ) {
            TextButton(onClick = onKembali) {
                Text(
                    "← Kembali ke Beranda",
                    color = LacakNavy,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Lacak Pesanan",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = LacakNavy
            )

            Text(
                "CHOOSEMART",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // FORM PENCARIAN
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "Temukan Pesananmu",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = LacakNavy
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Masukkan kode pesanan dan nomor HP yang digunakan saat checkout.",
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedTextField(
                        value = kodePesanan,
                        onValueChange = { kodePesanan = it },
                        label = { Text("Kode Pesanan") },
                        placeholder = { Text("Contoh: CHM-123456") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = noHp,
                        onValueChange = { noHp = it },
                        label = { Text("Nomor HP") },
                        placeholder = { Text("Nomor HP saat checkout") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {
                            viewModel.lacakPesanan(kodePesanan, noHp)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        enabled = !isLoading &&
                                kodePesanan.isNotBlank() &&
                                noHp.isNotBlank(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LacakNavy
                        )
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                strokeWidth = 2.dp,
                                color = Color.White
                            )
                        } else {
                            Text(
                                "Lacak Pesanan",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // PESAN ERROR
            if (error != null) {
                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEBEE)
                    )
                ) {
                    Text(
                        text = error ?: "",
                        color = Color(0xFFB3261E),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            // HASIL PESANAN
            pesanan?.let { data ->

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Detail Pesanan",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = LacakNavy
                )

                Spacer(modifier = Modifier.height(12.dp))

                // INFORMASI PELANGGAN
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            "Informasi Pelanggan",
                            fontWeight = FontWeight.Bold,
                            color = LacakNavy,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        InfoPesanan("Kode Pesanan", data.kodePesanan)
                        InfoPesanan("Nama Pelanggan", data.namaPelanggan)
                        InfoPesanan("Nomor HP", data.noHp)
                        InfoPesanan("Alamat", data.alamat)
                        InfoPesanan("Pembayaran", data.metodePembayaran)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // STATUS PESANAN
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = LacakSoftNavy
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            "Status Pesanan",
                            color = LacakNavy,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            data.statusPesanan,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = LacakNavy
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // DAFTAR PRODUK
                Text(
                    "Produk yang Dibeli",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = LacakNavy
                )

                Spacer(modifier = Modifier.height(12.dp))

                data.items.forEach { item ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                item.namaProduk,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = LacakNavy
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            InfoPesanan(
                                "Jumlah",
                                "${item.jumlah} produk"
                            )

                            InfoPesanan(
                                "Harga",
                                formatRupiah.format(
                                    item.harga.toDoubleOrNull() ?: 0.0
                                )
                            )

                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = LacakSoftNavy
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Subtotal",
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Gray
                                )

                                Text(
                                    formatRupiah.format(
                                        item.subtotal.toDoubleOrNull() ?: 0.0
                                    ),
                                    fontWeight = FontWeight.Bold,
                                    color = LacakNavy
                                )
                            }
                        }
                    }
                }

                // TOTAL PEMBAYARAN
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = LacakNavy
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            "Total Pembayaran",
                            color = Color.White.copy(alpha = 0.8f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            formatRupiah.format(
                                data.totalHarga.toDoubleOrNull() ?: 0.0
                            ),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun InfoPesanan(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            label,
            color = Color.Gray,
            modifier = Modifier.weight(1f)
        )

        Text(
            value,
            color = LacakNavy,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1.3f)
        )
    }
}