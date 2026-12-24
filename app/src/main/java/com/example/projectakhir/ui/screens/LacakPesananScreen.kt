
package com.example.projectakhir.ui.screens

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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.viewmodel.LacakPesananViewModel
import java.text.NumberFormat
import java.util.Locale

private val LacakNavy = Color(0xFF172B4D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LacakPesananScreen(
    onKembali: () -> Unit,
    initialKodePesanan: String = "",
    initialNoHp: String = "",
    viewModel: LacakPesananViewModel = viewModel()
) {
    var kodePesanan by remember {
        mutableStateOf(initialKodePesanan)
    }

    var noHp by remember {
        mutableStateOf(initialNoHp)
    }

    val isLoading by viewModel.isLoading.collectAsState()
    val pesanan by viewModel.pesanan.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(initialKodePesanan, initialNoHp) {
        if (
            initialKodePesanan.isNotBlank() &&
            initialNoHp.isNotBlank()
        ) {
            kodePesanan = initialKodePesanan
            noHp = initialNoHp
            viewModel.lacakPesanan(
                initialKodePesanan,
                initialNoHp
            )
        }
    }

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Scaffold(
        containerColor = Color(0xFFF3F5F9),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Lacak Pesanan",
                        color = LacakNavy,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text("← Kembali", color = LacakNavy)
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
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
                        "Cari Pesanan",
                        style = MaterialTheme.typography.titleLarge,
                        color = LacakNavy,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Masukkan kode pesanan dan nomor HP yang digunakan saat checkout.",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = kodePesanan,
                        onValueChange = { kodePesanan = it },
                        label = { Text("Kode Pesanan") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = noHp,
                        onValueChange = { noHp = it },
                        label = { Text("Nomor HP") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone
                        ),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            viewModel.lacakPesanan(
                                kodePesanan.trim(),
                                noHp.trim()
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        enabled = !isLoading &&
                                kodePesanan.isNotBlank() &&
                                noHp.isNotBlank(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LacakNavy
                        )
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = Color.White
                            )
                        } else {
                            Text("Lacak Sekarang")
                        }
                    }
                }
            }

            if (error != null) {
                Spacer(modifier = Modifier.height(14.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEBEE)
                    )
                ) {
                    Text(
                        error ?: "",
                        modifier = Modifier.padding(16.dp),
                        color = Color(0xFFB3261E)
                    )
                }
            }

            pesanan?.let { data ->
                Spacer(modifier = Modifier.height(16.dp))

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
                            "Detail Pesanan",
                            style = MaterialTheme.typography.titleLarge,
                            color = LacakNavy,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        InfoLacak("Kode Pesanan", data.kodePesanan)
                        InfoLacak("Nama", data.namaPelanggan)
                        InfoLacak("Nomor HP", data.noHp)
                        InfoLacak("Alamat", data.alamat)
                        InfoLacak("Pembayaran", data.metodePembayaran)
                        InfoLacak("Status", data.statusPesanan)

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp)
                        )

                        Text(
                            "Produk Pesanan",
                            color = LacakNavy,
                            fontWeight = FontWeight.Bold
                        )

                        data.items.forEach { item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        item.namaProduk,
                                        color = LacakNavy,
                                        fontWeight = FontWeight.Medium
                                    )

                                    Text(
                                        "${item.jumlah} produk",
                                        color = Color.Gray,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }

                                Text(
                                    formatRupiah.format(
                                        item.subtotal.toDoubleOrNull() ?: 0.0
                                    ),
                                    color = LacakNavy,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "Total Pembayaran",
                                color = LacakNavy,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                formatRupiah.format(
                                    data.totalHarga.toDoubleOrNull() ?: 0.0
                                ),
                                color = LacakNavy,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoLacak(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray)
        Text(
            value,
            color = LacakNavy,
            fontWeight = FontWeight.Medium
        )
    }
}
