
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.viewmodel.PesananRiwayatViewModel
import java.text.NumberFormat
import java.util.Locale

private val PesananSayaNavy = Color(0xFF172B4D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PesananSayaScreen(
    noHp: String,
    onKembali: () -> Unit,
    onLacakPesanan: (String, String) -> Unit,
    viewModel: PesananRiwayatViewModel = viewModel()
) {
    var nomorHpInput by remember(noHp) {
        mutableStateOf(noHp)
    }

    val daftarPesanan by viewModel.daftarPesanan.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    LaunchedEffect(noHp) {
        if (noHp.isNotBlank()) {
            viewModel.ambilRiwayatPesanan(noHp)
        }
    }

    Scaffold(
        containerColor = Color(0xFFF3F5F9),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Pesanan Saya",
                        color = PesananSayaNavy,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text("← Kembali", color = PesananSayaNavy)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            if (noHp.isBlank()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            "Cari Riwayat Pesanan",
                            style = MaterialTheme.typography.titleLarge,
                            color = PesananSayaNavy,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            "Masukkan nomor HP yang digunakan saat checkout.",
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = nomorHpInput,
                            onValueChange = {
                                nomorHpInput = it
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Nomor HP")
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.ambilRiwayatPesanan(
                                    nomorHpInput.trim()
                                )
                            },
                            enabled = !isLoading &&
                                    nomorHpInput.isNotBlank(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PesananSayaNavy
                            )
                        ) {
                            Text("Cari Pesanan")
                        }
                    }
                }
            }

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = PesananSayaNavy
                        )
                    }
                }

                error != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            error ?: "Terjadi kesalahan.",
                            color = Color.Red
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                val nomor = if (noHp.isNotBlank()) {
                                    noHp
                                } else {
                                    nomorHpInput.trim()
                                }

                                viewModel.ambilRiwayatPesanan(nomor)
                            },
                            enabled = !isLoading,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PesananSayaNavy
                            )
                        ) {
                            Text("Coba Lagi")
                        }
                    }
                }

                daftarPesanan.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Belum Ada Pesanan",
                                style = MaterialTheme.typography.titleLarge,
                                color = PesananSayaNavy,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "Pesanan yang berhasil dibuat akan muncul di sini.",
                                color = Color.Gray
                            )
                        }
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(
                            items = daftarPesanan,
                            key = { it.id }
                        ) { pesanan ->

                            KartuPesananSaya(
                                pesanan = pesanan,
                                formatRupiah = formatRupiah,
                                onLacak = {
                                    onLacakPesanan(
                                        pesanan.kodePesanan,
                                        pesanan.noHp
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuPesananSaya(
    pesanan: PesananAdmin,
    formatRupiah: NumberFormat,
    onLacak: () -> Unit
) {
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
                "Kode Pesanan",
                color = Color.Gray,
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                pesanan.kodePesanan,
                color = PesananSayaNavy,
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp)
            )

            InfoPesananSaya("Nama", pesanan.namaPelanggan)
            InfoPesananSaya("Tanggal", pesanan.createdAt.take(10))
            InfoPesananSaya("Pembayaran", pesanan.metodePembayaran)

            InfoPesananSaya(
                "Total",
                formatRupiah.format(
                    pesanan.totalHarga.toDoubleOrNull() ?: 0.0
                )
            )

            InfoPesananSaya(
                "Status",
                pesanan.statusPesanan
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onLacak,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PesananSayaNavy
                )
            ) {
                Text("Lacak Pesanan")
            }
        }
    }
}

@Composable
private fun InfoPesananSaya(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            color = Color.Gray
        )

        Text(
            value,
            color = PesananSayaNavy,
            fontWeight = FontWeight.Medium
        )
    }
}
