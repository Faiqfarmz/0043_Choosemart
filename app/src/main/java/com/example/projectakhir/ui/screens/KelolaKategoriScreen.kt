
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.Kategori
import com.example.projectakhir.viewmodel.KategoriViewModel

private val Navy = Color(0xFF172B4D)
private val NavyLight = Color(0xFF29466F)
private val Background = Color(0xFFF4F6FA)
private val TextDark = Color(0xFF263449)
private val TextMuted = Color(0xFF8290A3)

@Composable
fun KelolaKategoriScreen(
    modifier: Modifier = Modifier,
    onKembali: () -> Unit,
    viewModel: KategoriViewModel = viewModel()
) {
    val daftarKategori by viewModel.daftarKategori.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val pesan by viewModel.pesan.collectAsState()
    val error by viewModel.error.collectAsState()

    var namaKategori by remember { mutableStateOf("") }
    var kategoriEdit by remember { mutableStateOf<Kategori?>(null) }
    var kategoriHapus by remember { mutableStateOf<Kategori?>(null) }

    LaunchedEffect(Unit) {
        viewModel.ambilKategori()
    }

    LaunchedEffect(pesan, error) {
        if (pesan != null || error != null) {
            kotlinx.coroutines.delay(2500)
            viewModel.resetPesan()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onKembali) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Navy
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = "Kelola Kategori",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )
                Text(
                    text = "Atur kategori produk CHOOSEMART",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = null,
                        tint = Navy
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = if (kategoriEdit == null) "Tambah Kategori"
                        else "Edit Kategori",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = namaKategori,
                    onValueChange = { namaKategori = it },
                    label = { Text("Nama Kategori") },
                    placeholder = { Text("Masukkan nama kategori") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        val nama = namaKategori.trim()

                        if (nama.isNotEmpty()) {
                            val edit = kategoriEdit

                            if (edit == null) {
                                viewModel.tambahKategori(nama)
                            } else {
                                viewModel.updateKategori(edit.id, nama)
                            }

                            namaKategori = ""
                            kategoriEdit = null
                        }
                    },
                    enabled = !isLoading && namaKategori.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Navy
                    )
                ) {
                    Text(
                        text = if (kategoriEdit == null)
                            "Tambah Kategori"
                        else "Simpan Perubahan",
                        fontWeight = FontWeight.Bold
                    )
                }

                if (kategoriEdit != null) {
                    TextButton(
                        onClick = {
                            kategoriEdit = null
                            namaKategori = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Batal Edit", color = TextMuted)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        pesan?.let {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5F5EB)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = it,
                    color = Color(0xFF237A46),
                    modifier = Modifier.padding(14.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        error?.let {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFEBEE)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(14.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Daftar Kategori",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Surface(
                color = Color(0xFFE5EAF2),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "${daftarKategori.size} Kategori",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    ),
                    color = Navy,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Navy)
                }
            }

            daftarKategori.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Category,
                            contentDescription = null,
                            tint = TextMuted,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Belum ada kategori",
                            color = TextMuted,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = daftarKategori,
                        key = { it.id }
                    ) { kategori ->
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
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFE9EEF6)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Category,
                                        contentDescription = null,
                                        tint = Navy,
                                        modifier = Modifier
                                            .padding(12.dp)
                                            .size(25.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = kategori.namaKategori,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = TextDark
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "ID Kategori: ${kategori.id}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextMuted
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        kategoriEdit = kategori
                                        namaKategori = kategori.namaKategori
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Edit",
                                        tint = NavyLight
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        kategoriHapus = kategori
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Hapus",
                                        tint = Color(0xFFD64545)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    kategoriHapus?.let { kategori ->
        AlertDialog(
            onDismissRequest = {
                kategoriHapus = null
            },
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    text = "Hapus Kategori",
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )
            },
            text = {
                Text(
                    text = "Yakin ingin menghapus kategori ${kategori.namaKategori}?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.hapusKategori(kategori.id)
                        kategoriHapus = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD64545)
                    )
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        kategoriHapus = null
                    }
                ) {
                    Text("Batal", color = Navy)
                }
            }
        )
    }
}
