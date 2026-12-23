
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projectakhir.data.model.Produk
import java.text.NumberFormat
import java.util.Locale

private val DetailNavy = Color(0xFF142B4A)
private val DetailBackground = Color(0xFFF4F6FA)
private val DetailGrey = Color(0xFF788397)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailProdukScreen(
    produk: Produk,
    onKembali: () -> Unit,
    onTambahKeranjang: (Produk) -> Unit
) {
    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Scaffold(
        containerColor = DetailBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Detail Produk",
                        fontWeight = FontWeight.Bold,
                        color = DetailNavy
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = onKembali
                    ) {
                        Text(
                            text = "← Kembali",
                            color = DetailNavy,
                            fontWeight = FontWeight.Bold
                        )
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = DetailNavy
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFEAF0F7)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "CHOOSEMART",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = DetailNavy
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = produk.nama,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Surface(
                        color = DetailNavy.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            text = produk.kategori,
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 7.dp
                            ),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = formatRupiah.format(produk.harga),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }
            }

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
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        text = "Deskripsi Produk",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DetailNavy
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = produk.deskripsi.ifBlank {
                            "Belum ada deskripsi produk."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = DetailGrey
                    )
                }
            }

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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Ketersediaan Produk",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = DetailNavy
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = if (produk.stok > 0) {
                                "Produk tersedia"
                            } else {
                                "Produk sedang habis"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = DetailGrey
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (produk.stok > 0) {
                            Color(0xFFE0F2E7)
                        } else {
                            Color(0xFFFCE4E4)
                        }
                    ) {
                        Text(
                            text = "${produk.stok} Stok",
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 9.dp
                            ),
                            fontWeight = FontWeight.Bold,
                            color = if (produk.stok > 0) {
                                Color(0xFF237A45)
                            } else {
                                Color(0xFFC0392B)
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    onTambahKeranjang(produk)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                enabled = produk.stok > 0,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DetailNavy,
                    disabledContainerColor = Color(0xFFB8C1CE)
                )
            ) {
                Text(
                    text = if (produk.stok > 0) {
                        "Tambah ke Keranjang"
                    } else {
                        "Stok Habis"
                    },
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}