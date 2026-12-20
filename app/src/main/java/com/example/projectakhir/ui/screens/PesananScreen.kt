
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.data.model.PesananDetailAdmin
import com.example.projectakhir.viewmodel.AdminPesananViewModel
import java.text.NumberFormat
import java.util.Locale

private val daftarStatusPesanan = listOf(
    "Menunggu Pembayaran",
    "Diproses",
    "Selesai",
    "Dibatalkan"
)

private fun formatRupiah(nilai: String): String {
    val angka = nilai.toDoubleOrNull() ?: 0.0

    return NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("id-ID")
    ).format(angka)
}

@Composable
fun PesananScreen(
    modifier: Modifier = Modifier,
    viewModel: AdminPesananViewModel = viewModel(),
    onKembali: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.getAllPesanan()
    }

    val detail = uiState.detailPesanan

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = {
                    if (detail != null) {
                        viewModel.clearDetail()
                    } else {
                        onKembali()
                    }
                }
            ) {
                Text("← Kembali")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = if (detail == null) "Kelola Pesanan" else "Detail Pesanan",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        uiState.error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        uiState.message?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (uiState.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (detail != null) {
            DetailPesananContent(
                pesanan = detail,
                onUpdateStatus = { status ->
                    viewModel.updateStatusPesanan(detail.id, status)
                }
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (!uiState.isLoading && uiState.daftarPesanan.isEmpty()) {
                    item {
                        Text("Belum ada pesanan.")
                    }
                }

                items(
                    items = uiState.daftarPesanan,
                    key = { it.id }
                ) { pesanan ->
                    PesananCard(
                        pesanan = pesanan,
                        onClick = {
                            viewModel.getPesananById(pesanan.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PesananCard(
    pesanan: PesananAdmin,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = pesanan.kodePesanan,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("Pelanggan: ${pesanan.namaPelanggan}")
            Text("No. HP: ${pesanan.noHp}")
            Text("Total: ${formatRupiah(pesanan.totalHarga)}")

            Spacer(modifier = Modifier.height(8.dp))

            StatusPesanan(pesanan.statusPesanan)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Lihat Detail →",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun DetailPesananContent(
    pesanan: PesananDetailAdmin,
    onUpdateStatus: (String) -> Unit
) {
    var statusDipilih by remember(pesanan.id, pesanan.statusPesanan) {
        mutableStateOf(pesanan.statusPesanan)
    }

    var dropdownTerbuka by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = pesanan.kodePesanan,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Nama: ${pesanan.namaPelanggan}")
                        Text("No. HP: ${pesanan.noHp}")
                        Text("Alamat: ${pesanan.alamat}")
                        Text("Pembayaran: ${pesanan.metodePembayaran}")
                        Text("Tanggal: ${pesanan.createdAt}")
                        Text("Total: ${formatRupiah(pesanan.totalHarga)}")

                        Spacer(modifier = Modifier.height(8.dp))

                        StatusPesanan(pesanan.statusPesanan)
                    }
                }
            }

            item {
                Text(
                    text = "Produk yang Dipesan",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            items(
                items = pesanan.items,
                key = { it.id }
            ) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text(
                            text = item.namaProduk,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text("Harga: ${formatRupiah(item.harga)}")
                        Text("Jumlah: ${item.jumlah}")
                        Text("Subtotal: ${formatRupiah(item.subtotal)}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Ubah Status Pesanan",
            style = MaterialTheme.typography.titleMedium
        )

        Box {
            OutlinedButton(
                onClick = {
                    dropdownTerbuka = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(statusDipilih)
            }

            DropdownMenu(
                expanded = dropdownTerbuka,
                onDismissRequest = {
                    dropdownTerbuka = false
                }
            ) {
                daftarStatusPesanan.forEach { status ->
                    DropdownMenuItem(
                        text = {
                            Text(status)
                        },
                        onClick = {
                            statusDipilih = status
                            dropdownTerbuka = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                onUpdateStatus(statusDipilih)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = statusDipilih != pesanan.statusPesanan
        ) {
            Text("Simpan Perubahan Status")
        }
    }
}

@Composable
private fun StatusPesanan(status: String) {
    Surface(
        color = when (status) {
            "Selesai" -> MaterialTheme.colorScheme.primaryContainer
            "Dibatalkan" -> MaterialTheme.colorScheme.errorContainer
            "Diproses" -> MaterialTheme.colorScheme.secondaryContainer
            else -> MaterialTheme.colorScheme.surfaceVariant
        },
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(
                horizontal = 10.dp,
                vertical = 6.dp
            ),
            style = MaterialTheme.typography.labelMedium
        )
    }
}
