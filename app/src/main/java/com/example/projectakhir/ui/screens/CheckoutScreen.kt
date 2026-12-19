
package com.example.projectakhir.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.DetailPesananRequest
import com.example.projectakhir.data.model.PesananRequest
import com.example.projectakhir.viewmodel.KeranjangViewModel
import com.example.projectakhir.viewmodel.PesananViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CheckoutScreen(
    keranjangViewModel: KeranjangViewModel,
    onBack: () -> Unit,
    pesananViewModel: PesananViewModel = viewModel()
) {
    val daftarKeranjang by keranjangViewModel.daftarKeranjang.collectAsState()
    val isLoading by pesananViewModel.isLoading.collectAsState()
    val pesananBerhasil by pesananViewModel.pesananBerhasil.collectAsState()
    val error by pesananViewModel.error.collectAsState()

    var namaPelanggan by remember { mutableStateOf("") }
    var noHp by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var metodePembayaran by remember { mutableStateOf("Transfer Bank") }

    val pilihanPembayaran = listOf(
        "Transfer Bank",
        "E-Wallet",
        "COD"
    )

    val totalHarga = daftarKeranjang.sumOf { it.subtotal }

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Kembali")
        }

        Text(
            text = "Checkout",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Data Pelanggan",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = namaPelanggan,
            onValueChange = { namaPelanggan = it },
            label = { Text("Nama Pelanggan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = noHp,
            onValueChange = { noHp = it },
            label = { Text("Nomor HP") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat Pengiriman") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Metode Pembayaran",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        pilihanPembayaran.forEach { pilihan ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = metodePembayaran == pilihan,
                    onClick = { metodePembayaran = pilihan }
                )
                Text(text = pilihan)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Ringkasan Pesanan",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        daftarKeranjang.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${item.produk.nama} x${item.jumlah}")
                Text(formatRupiah.format(item.subtotal))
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
                text = "Total Pembayaran",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = formatRupiah.format(totalHarga),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (error != null) {
            Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                val request = PesananRequest(
                    namaPelanggan = namaPelanggan,
                    noHp = noHp,
                    alamat = alamat,
                    metodePembayaran = metodePembayaran,
                    items = daftarKeranjang.map {
                        DetailPesananRequest(
                            produkId = it.produk.id,
                            jumlah = it.jumlah
                        )
                    }
                )

                pesananViewModel.buatPesanan(request)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading &&
                    daftarKeranjang.isNotEmpty() &&
                    namaPelanggan.isNotBlank() &&
                    noHp.isNotBlank() &&
                    alamat.isNotBlank()
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Buat Pesanan")
            }
        }
    }

    if (pesananBerhasil != null) {
        AlertDialog(
            onDismissRequest = {},
            title = {
                Text("Pesanan Berhasil")
            },
            text = {
                Text(
                    "Kode pesanan: ${pesananBerhasil?.kodePesanan}\n" +
                            "Total: ${formatRupiah.format(pesananBerhasil?.totalHarga ?: 0.0)}"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        keranjangViewModel.kosongkanKeranjang()
                        pesananViewModel.resetStatus()
                        onBack()
                    }
                ) {
                    Text("Selesai")
                }
            }
        )
    }
}
