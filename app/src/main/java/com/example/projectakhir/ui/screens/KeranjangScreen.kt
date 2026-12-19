
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.viewmodel.KeranjangViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KeranjangScreen(
    modifier: Modifier = Modifier,
    keranjangViewModel: KeranjangViewModel = viewModel(),
    onKembali: () -> Unit,
    onCheckout: () -> Unit
) {
    val daftarKeranjang by
    keranjangViewModel.daftarKeranjang.collectAsState()

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    val total = daftarKeranjang.sumOf {
        it.subtotal
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("Keranjang Belanja")
                },
                navigationIcon = {
                    OutlinedButton(
                        onClick = onKembali,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text("Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            if (daftarKeranjang.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Keranjang masih kosong",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(onClick = onKembali) {
                        Text("Mulai Belanja")
                    }
                }
            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = daftarKeranjang,
                        key = { it.produk.id }
                    ) { item ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = item.produk.nama,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = formatRupiah.format(
                                        item.produk.harga
                                    )
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement =
                                        Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment =
                                            Alignment.CenterVertically
                                    ) {
                                        IconButton(
                                            onClick = {
                                                keranjangViewModel
                                                    .kurangiJumlah(item.produk.id)
                                            }
                                        ) {
                                            Text("-")
                                        }

                                        Text(
                                            text = item.jumlah.toString(),
                                            fontWeight = FontWeight.Bold
                                        )

                                        IconButton(
                                            onClick = {
                                                keranjangViewModel
                                                    .tambahJumlah(item.produk.id)
                                            },
                                            enabled = item.jumlah <
                                                    item.produk.stok
                                        ) {
                                            Text("+")
                                        }
                                    }

                                    Text(
                                        text = formatRupiah.format(
                                            item.subtotal
                                        ),
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                OutlinedButton(
                                    onClick = {
                                        keranjangViewModel
                                            .hapusProduk(item.produk.id)
                                    }
                                ) {
                                    Text("Hapus")
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Total Belanja",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = formatRupiah.format(total),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onCheckout,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Lanjut Checkout")
                }
            }
        }
    }
}
