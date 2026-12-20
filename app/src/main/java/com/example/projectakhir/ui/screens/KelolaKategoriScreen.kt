package com.example.projectakhir.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.Kategori
import com.example.projectakhir.viewmodel.KategoriViewModel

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
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Kelola Kategori",
                style = MaterialTheme.typography.headlineSmall
            )

            TextButton(onClick = onKembali) {
                Text("Kembali")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = namaKategori,
            onValueChange = { namaKategori = it },
            label = { Text("Nama Kategori") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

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
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (kategoriEdit == null) "Tambah Kategori"
                else "Simpan Perubahan"
            )
        }

        if (kategoriEdit != null) {
            TextButton(
                onClick = {
                    kategoriEdit = null
                    namaKategori = ""
                }
            ) {
                Text("Batal Edit")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        pesan?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }

        error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        HorizontalDivider()

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Daftar Kategori",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
            }

            daftarKategori.isEmpty() -> {
                Text("Belum ada kategori.")
            }

            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = daftarKategori,
                        key = { it.id }
                    ) { kategori ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = kategori.namaKategori,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text("ID: ${kategori.id}")

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            kategoriEdit = kategori
                                            namaKategori = kategori.namaKategori
                                        }
                                    ) {
                                        Text("Edit")
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            kategoriHapus = kategori
                                        }
                                    ) {
                                        Text("Hapus")
                                    }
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
            title = {
                Text("Hapus Kategori")
            },
            text = {
                Text("Yakin ingin menghapus kategori ${kategori.namaKategori}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.hapusKategori(kategori.id)
                        kategoriHapus = null
                    }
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
                    Text("Batal")
                }
            }
        )
    }
}