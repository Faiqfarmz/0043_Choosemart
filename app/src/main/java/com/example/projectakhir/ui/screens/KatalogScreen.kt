
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.viewmodel.ProdukViewModel
import java.text.NumberFormat
import java.util.Locale

private val KatalogNavy = Color(0xFF142B4A)
private val KatalogBackground = Color(0xFFF4F6FA)
private val KatalogGrey = Color(0xFF788397)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KatalogScreen(
    modifier: Modifier = Modifier,
    viewModel: ProdukViewModel = viewModel(),
    onProdukClick: (Produk) -> Unit,
    onKeranjangClick: () -> Unit
) {
    val daftarProduk by viewModel.daftarProduk.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    var pencarian by remember { mutableStateOf("") }
    var kategoriDipilih by remember { mutableStateOf("Semua") }

    LaunchedEffect(Unit) {
        viewModel.getProduk()
    }

    val daftarKategori = listOf("Semua") +
            daftarProduk.map { it.kategori }.distinct()

    val produkTampil = daftarProduk.filter { produk ->
        val cocokNama = produk.nama.contains(
            pencarian,
            ignoreCase = true
        )

        val cocokKategori =
            kategoriDipilih == "Semua" ||
                    produk.kategori == kategoriDipilih

        cocokNama && cocokKategori
    }

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Scaffold(
        modifier = modifier,
        containerColor = KatalogBackground,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "CHOOSEMART",
                            fontWeight = FontWeight.ExtraBold,
                            color = KatalogNavy
                        )

                        Text(
                            text = "Choose Local, Support Local.",
                            style = MaterialTheme.typography.labelSmall,
                            color = KatalogGrey
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = onKeranjangClick,
                        modifier = Modifier.padding(end = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = KatalogNavy
                        )
                    ) {
                        Text("Keranjang")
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
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(14.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = KatalogNavy
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Belanja Produk Lokal",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Temukan berbagai produk pilihan dari UMKM lokal. Dukung usaha lokal bersama CHOOSEMART.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFDCE5F0)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Belanja Mudah • Produk Berkualitas",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Temukan Produk",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = KatalogNavy
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = pencarian,
                onValueChange = {
                    pencarian = it
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Cari nama produk...")
                },
                leadingIcon = {
                    Text(
                        text = "⌕",
                        style = MaterialTheme.typography.headlineSmall,
                        color = KatalogGrey
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = KatalogNavy,
                    unfocusedBorderColor = Color(0xFFDCE1E8),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Kategori Produk",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = KatalogNavy
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(daftarKategori) { kategori ->
                    FilterChip(
                        selected = kategoriDipilih == kategori,
                        onClick = {
                            kategoriDipilih = kategori
                        },
                        label = {
                            Text(kategori)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = KatalogNavy,
                            selectedLabelColor = Color.White,
                            containerColor = Color.White
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = kategoriDipilih == kategori,
                            borderColor = Color(0xFFDCE1E8),
                            selectedBorderColor = KatalogNavy
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Produk Pilihan",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = KatalogNavy
                )

                Text(
                    text = "${produkTampil.size} Produk",
                    style = MaterialTheme.typography.labelMedium,
                    color = KatalogGrey
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            when {
                isLoading -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            color = KatalogNavy
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Memuat produk...",
                            color = KatalogGrey
                        )
                    }
                }

                error != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Gagal memuat produk",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = KatalogNavy
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = error ?: "",
                            color = MaterialTheme.colorScheme.error
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.getProduk()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = KatalogNavy
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Coba Lagi")
                        }
                    }
                }

                produkTampil.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Produk Tidak Ditemukan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = KatalogNavy
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Coba kata kunci atau kategori lainnya.",
                            color = KatalogGrey
                        )
                    }
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(
                            items = produkTampil,
                            key = { it.id }
                        ) { produk ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onProdukClick(produk)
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
                                    modifier = Modifier.padding(13.dp)
                                ) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        color = Color(0xFFEAF0F7),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(82.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "CHOOSEMART",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = KatalogNavy
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = produk.nama,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = KatalogNavy,
                                        maxLines = 2,
                                        minLines = 2
                                    )

                                    Spacer(modifier = Modifier.height(5.dp))

                                    Text(
                                        text = produk.kategori,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = KatalogGrey
                                    )

                                    Spacer(modifier = Modifier.height(9.dp))

                                    Text(
                                        text = formatRupiah.format(produk.harga),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = KatalogNavy
                                    )

                                    Spacer(modifier = Modifier.height(5.dp))

                                    Text(
                                        text = "Stok: ${produk.stok}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = KatalogGrey
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        color = KatalogNavy,
                                        shape = RoundedCornerShape(9.dp)
                                    ) {
                                        Text(
                                            text = "Lihat Detail →",
                                            modifier = Modifier.padding(
                                                horizontal = 8.dp,
                                                vertical = 9.dp
                                            ),
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}