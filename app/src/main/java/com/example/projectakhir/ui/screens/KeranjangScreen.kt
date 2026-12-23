
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.viewmodel.KeranjangViewModel
import java.text.NumberFormat
import java.util.Locale

private val Navy = Color(0xFF172B4D)
private val LightBackground = Color(0xFFF3F5F9)
private val SoftNavy = Color(0xFFE8EDF5)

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

    val formatRupiah =
        NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    val total = daftarKeranjang.sumOf { it.subtotal }

    Scaffold(
        modifier = modifier,
        containerColor = LightBackground,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Keranjang Belanja",
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )
                        Text(
                            "CHOOSEMART",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                    }
                },
                navigationIcon = {
                    OutlinedButton(
                        onClick = onKembali,
                        modifier = Modifier.padding(start = 8.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Kembali", color = Navy)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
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
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = SoftNavy,
                        modifier = Modifier.padding(bottom = 20.dp)
                    ) {
                        Box(
                            modifier = Modifier.padding(28.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "🛒",
                                style = MaterialTheme.typography.displayMedium
                            )
                        }
                    }

                    Text(
                        "Keranjang Masih Kosong",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Yuk, temukan produk favoritmu!",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onKembali,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Navy
                        )
                    ) {
                        Text("Mulai Belanja")
                    }
                }

            } else {

                Text(
                    text = "Produk Pilihanmu",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Text(
                    text = "${daftarKeranjang.size} jenis produk",
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(16.dp))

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
                            shape = RoundedCornerShape(18.dp),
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
                                    text = item.produk.nama,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Navy
                                )

                                Spacer(modifier = Modifier.height(5.dp))

                                Text(
                                    text = formatRupiah.format(
                                        item.produk.harga
                                    ),
                                    color = Color.Gray
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = SoftNavy
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    keranjangViewModel
                                                        .kurangiJumlah(item.produk.id)
                                                }
                                            ) {
                                                Text(
                                                    "-",
                                                    color = Navy,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }

                                        Text(
                                            text = item.jumlah.toString(),
                                            modifier = Modifier.padding(
                                                horizontal = 14.dp
                                            ),
                                            fontWeight = FontWeight.Bold,
                                            color = Navy
                                        )

                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = SoftNavy
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    keranjangViewModel
                                                        .tambahJumlah(item.produk.id)
                                                },
                                                enabled = item.jumlah < item.produk.stok
                                            ) {
                                                Text(
                                                    "+",
                                                    color = Navy,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }

                                    Text(
                                        text = formatRupiah.format(
                                            item.subtotal
                                        ),
                                        fontWeight = FontWeight.Bold,
                                        color = Navy
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedButton(
                                    onClick = {
                                        keranjangViewModel
                                            .hapusProduk(item.produk.id)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        "Hapus Produk",
                                        color = Color(0xFFB3261E)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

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
                            "Ringkasan Belanja",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Navy
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "Total Belanja",
                                color = Color.Gray
                            )

                            Text(
                                formatRupiah.format(total),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Navy
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = onCheckout,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Navy
                            )
                        ) {
                            Text(
                                "Lanjut Checkout",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}