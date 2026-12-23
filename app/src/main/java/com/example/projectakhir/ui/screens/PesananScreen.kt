package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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

private val Navy = Color(0xFF142B4A)
private val NavyLight = Color(0xFF263F60)
private val BackgroundLight = Color(0xFFF4F6FA)
private val TextDark = Color(0xFF202B3C)
private val TextGrey = Color(0xFF788397)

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
            .background(BackgroundLight)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {
                    if (detail != null) {
                        viewModel.clearDetail()
                    } else {
                        onKembali()
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Navy
                )
            ) {
                Text("← Kembali")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = if (detail == null) {
                        "Manajemen Pesanan"
                    } else {
                        "Detail Pesanan"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Text(
                    text = if (detail == null) {
                        "Kelola transaksi pelanggan"
                    } else {
                        "Informasi lengkap transaksi"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGrey
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        uiState.error?.let {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = it,
                    modifier = Modifier.padding(14.dp),
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

        uiState.message?.let {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5F3EA)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = it,
                    modifier = Modifier.padding(14.dp),
                    color = Color(0xFF237A45)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

        if (uiState.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                color = Navy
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
            Column {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Navy
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Daftar Transaksi",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = "Pantau dan kelola seluruh pesanan pelanggan CHOOSEMART.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFDCE5F0)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "${uiState.daftarPesanan.size} Pesanan",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (!uiState.isLoading && uiState.daftarPesanan.isEmpty()) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "Belum Ada Pesanan",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Navy
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "Pesanan pelanggan akan muncul di halaman ini.",
                                        color = TextGrey,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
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
}

@Composable
private fun PesananCard(
    pesanan: PesananAdmin,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "KODE PESANAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextGrey,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = pesanan.kodePesanan,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                }

                StatusPesanan(pesanan.statusPesanan)
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = Color(0xFFE9EDF2)
            )

            Text(
                text = pesanan.namaPelanggan,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "No. HP: ${pesanan.noHp}",
                style = MaterialTheme.typography.bodyMedium,
                color = TextGrey
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Total Pembayaran",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextGrey
                    )

                    Text(
                        text = formatRupiah(pesanan.totalHarga),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                }

                Text(
                    text = "Lihat Detail →",
                    color = Navy,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelLarge
                )
            }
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Informasi Pelanggan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = pesanan.kodePesanan,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = Color(0xFFE9EDF2)
                        )

                        DetailInfo("Nama Pelanggan", pesanan.namaPelanggan)
                        DetailInfo("Nomor HP", pesanan.noHp)
                        DetailInfo("Alamat", pesanan.alamat)
                        DetailInfo("Metode Pembayaran", pesanan.metodePembayaran)
                        DetailInfo("Tanggal Pesanan", pesanan.createdAt)

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Total Pembayaran",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextGrey
                        )

                        Text(
                            text = formatRupiah(pesanan.totalHarga),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        StatusPesanan(pesanan.statusPesanan)
                    }
                }
            }

            item {
                Text(
                    text = "Produk yang Dipesan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )
            }

            items(
                items = pesanan.items,
                key = { it.id }
            ) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text(
                            text = item.namaProduk,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        DetailInfo("Harga", formatRupiah(item.harga))
                        DetailInfo("Jumlah", "${item.jumlah}")
                        DetailInfo("Subtotal", formatRupiah(item.subtotal))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Ubah Status Pesanan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Spacer(modifier = Modifier.height(10.dp))

                Box {
                    OutlinedButton(
                        onClick = {
                            dropdownTerbuka = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Navy
                        )
                    ) {
                        Text(
                            text = statusDipilih,
                            modifier = Modifier.weight(1f)
                        )

                        Text("⌄")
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

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        onUpdateStatus(statusDipilih)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    enabled = statusDipilih != pesanan.statusPesanan,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Navy,
                        disabledContainerColor = Color(0xFFB8C1CE)
                    )
                ) {
                    Text(
                        text = "Simpan Perubahan Status",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailInfo(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier.padding(bottom = 9.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextGrey
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = TextDark,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun StatusPesanan(status: String) {
    val backgroundColor = when (status) {
        "Selesai" -> Color(0xFFE0F2E7)
        "Dibatalkan" -> Color(0xFFFCE4E4)
        "Diproses" -> Color(0xFFE2ECFA)
        else -> Color(0xFFFFF1D6)
    }

    val textColor = when (status) {
        "Selesai" -> Color(0xFF237A45)
        "Dibatalkan" -> Color(0xFFC0392B)
        "Diproses" -> Color(0xFF285A96)
        else -> Color(0xFF9A6812)
    }

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(20.dp)
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(
                horizontal = 11.dp,
                vertical = 7.dp
            ),
            color = textColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}