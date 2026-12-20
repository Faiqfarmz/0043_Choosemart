
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.viewmodel.LacakPesananViewModel
import java.text.NumberFormat
import java.util.Locale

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
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        TextButton(onClick = onKembali) {
            Text("← Kembali")
        }

        Text(
            text = "Lacak Pesanan",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Masukkan kode pesanan dan nomor HP yang digunakan saat checkout.")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = kodePesanan,
            onValueChange = { kodePesanan = it },
            label = { Text("Kode Pesanan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = noHp,
            onValueChange = { noHp = it },
            label = { Text("Nomor HP") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.lacakPesanan(kodePesanan, noHp)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("Lacak Pesanan")
            }
        }

        error?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        pesanan?.let { data ->
            Spacer(modifier = Modifier.height(24.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Detail Pesanan",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Kode: ${data.kodePesanan}")
            Text("Nama: ${data.namaPelanggan}")
            Text("Nomor HP: ${data.noHp}")
            Text("Alamat: ${data.alamat}")

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Status: ${data.statusPesanan}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text("Pembayaran: ${data.metodePembayaran}")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Produk yang Dibeli",
                style = MaterialTheme.typography.titleMedium
            )

            data.items.forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = item.namaProduk,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("Jumlah: ${item.jumlah}")
                        Text("Harga: ${formatRupiah.format(item.harga.toDoubleOrNull() ?: 0.0)}")
                        Text("Subtotal: ${formatRupiah.format(item.subtotal.toDoubleOrNull() ?: 0.0)}")
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Total: ${formatRupiah.format(data.totalHarga.toDoubleOrNull() ?: 0.0)}",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}
