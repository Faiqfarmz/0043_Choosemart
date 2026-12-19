
package com.example.projectakhir.ui.screens

import android.util.Log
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.model.ProdukRequest
import com.example.projectakhir.viewmodel.ProdukViewModel
import java.text.NumberFormat
import java.util.Locale

private val daftarKategori = listOf(
    1 to "Makanan",
    2 to "Minuman",
    3 to "Kerajinan"
)

@Composable
fun KelolaProdukScreen(
    modifier: Modifier = Modifier,
    viewModel: ProdukViewModel = viewModel(),
    onKembali: () -> Unit
) {
    val daftarProduk by viewModel.daftarProduk.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isOperationLoading by viewModel.isOperationLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val successMessage by viewModel.successMessage.collectAsState()

    var tampilForm by remember { mutableStateOf(false) }
    var produkDiedit by remember { mutableStateOf<Produk?>(null) }
    var produkDihapus by remember { mutableStateOf<Produk?>(null) }

    val formatRupiah = remember {
        NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    }

    LaunchedEffect(Unit) {
        viewModel.getProduk()
    }

    LaunchedEffect(successMessage) {
        if (successMessage != null) {
            tampilForm = false
            produkDiedit = null
            produkDihapus = null
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Kelola Produk",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Daftar produk CHOOSEMART")

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    viewModel.clearMessage()
                    produkDiedit = null
                    tampilForm = true
                },
                modifier = Modifier.weight(1f),
                enabled = !isOperationLoading
            ) {
                Text("Tambah Produk")
            }

            OutlinedButton(
                onClick = onKembali,
                modifier = Modifier.weight(1f)
            ) {
                Text("Kembali")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (successMessage != null) {
            Text(
                text = successMessage!!,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (error != null) {
            Text(
                text = error!!,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else if (daftarProduk.isEmpty()) {
            Text("Belum ada produk.")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = daftarProduk,
                    key = { it.id }
                ) { produk ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = produk.nama,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text("Kategori: ${produk.kategori}")
                            Text("Stok: ${produk.stok}")

                            Text(
                                text = formatRupiah.format(produk.harga),
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )

                            Text(produk.deskripsi)

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        viewModel.clearMessage()
                                        produkDiedit = produk
                                        tampilForm = true
                                    },
                                    enabled = !isOperationLoading
                                ) {
                                    Text("Edit")
                                }

                                OutlinedButton(
                                    onClick = {
                                        viewModel.clearMessage()
                                        produkDihapus = produk
                                    },
                                    enabled = !isOperationLoading
                                ) {
                                    Text("Hapus")
                                }
                            }
                        }
                    }
                }
            }
        }

        if (isOperationLoading) {
            Spacer(modifier = Modifier.height(8.dp))
            CircularProgressIndicator()
        }
    }

    if (tampilForm) {
        ProdukFormDialog(
            produk = produkDiedit,
            isLoading = isOperationLoading,
            error = error,
            onDismiss = {
                if (!isOperationLoading) {
                    tampilForm = false
                    produkDiedit = null
                    viewModel.clearMessage()
                }
            },
            onSimpan = { request ->
                Log.d(
                    "CHOOSEMART_FORM",
                    "Mengirim produk: ${request.namaProduk}"
                )

                if (produkDiedit == null) {
                    viewModel.tambahProduk(request)
                } else {
                    viewModel.updateProduk(
                        id = produkDiedit!!.id,
                        request = request
                    )
                }
            }
        )
    }

    produkDihapus?.let { produk ->
        AlertDialog(
            onDismissRequest = {
                if (!isOperationLoading) {
                    produkDihapus = null
                }
            },
            title = {
                Text("Hapus Produk")
            },
            text = {
                Text("Apakah kamu yakin ingin menghapus ${produk.nama}?")
            },
            confirmButton = {
                TextButton(
                    enabled = !isOperationLoading,
                    onClick = {
                        viewModel.hapusProduk(produk.id)
                    }
                ) {
                    Text("Ya, Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !isOperationLoading,
                    onClick = {
                        produkDihapus = null
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun ProdukFormDialog(
    produk: Produk?,
    isLoading: Boolean,
    error: String?,
    onDismiss: () -> Unit,
    onSimpan: (ProdukRequest) -> Unit
) {
    var nama by remember(produk?.id) {
        mutableStateOf(produk?.nama ?: "")
    }

    var deskripsi by remember(produk?.id) {
        mutableStateOf(produk?.deskripsi ?: "")
    }

    var harga by remember(produk?.id) {
        mutableStateOf(produk?.harga?.toString() ?: "")
    }

    var stok by remember(produk?.id) {
        mutableStateOf(produk?.stok?.toString() ?: "")
    }

    val kategoriAwal = produk?.kategoriId
        ?: daftarKategori.firstOrNull {
            it.second.equals(produk?.kategori, ignoreCase = true)
        }?.first

    var kategoriId by remember(produk?.id) {
        mutableStateOf(kategoriAwal)
    }

    var kategoriMenuTerbuka by remember {
        mutableStateOf(false)
    }

    var pesanValidasi by remember {
        mutableStateOf<String?>(null)
    }

    val namaKategori = daftarKategori.firstOrNull {
        it.first == kategoriId
    }?.second ?: "Pilih kategori"

    AlertDialog(
        onDismissRequest = {
            if (!isLoading) onDismiss()
        },
        title = {
            Text(
                if (produk == null) "Tambah Produk"
                else "Edit Produk"
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                        pesanValidasi = null
                    },
                    label = { Text("Nama Produk") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading,
                    isError = nama.isNotBlank() &&
                            nama.trim().length < 3
                )

                OutlinedTextField(
                    value = deskripsi,
                    onValueChange = {
                        deskripsi = it
                        pesanValidasi = null
                    },
                    label = { Text("Deskripsi") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading,
                    isError = deskripsi.isNotBlank() &&
                            deskripsi.trim().length < 10
                )

                OutlinedTextField(
                    value = harga,
                    onValueChange = {
                        harga = it
                        pesanValidasi = null
                    },
                    label = { Text("Harga") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    )
                )

                OutlinedTextField(
                    value = stok,
                    onValueChange = {
                        stok = it
                        pesanValidasi = null
                    },
                    label = { Text("Stok") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )

                Box {
                    OutlinedButton(
                        onClick = {
                            kategoriMenuTerbuka = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isLoading
                    ) {
                        Text("Kategori: $namaKategori")
                    }

                    DropdownMenu(
                        expanded = kategoriMenuTerbuka,
                        onDismissRequest = {
                            kategoriMenuTerbuka = false
                        }
                    ) {
                        daftarKategori.forEach { kategori ->
                            DropdownMenuItem(
                                text = {
                                    Text(kategori.second)
                                },
                                onClick = {
                                    kategoriId = kategori.first
                                    kategoriMenuTerbuka = false
                                    pesanValidasi = null
                                }
                            )
                        }
                    }
                }

                if (pesanValidasi != null) {
                    Text(
                        text = pesanValidasi!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                if (error != null) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                if (isLoading) {
                    CircularProgressIndicator()
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = !isLoading,
                onClick = {
                    val namaBersih = nama.trim()
                    val deskripsiBersih = deskripsi.trim()
                    val hargaAngka = harga.trim().toDoubleOrNull()
                    val stokAngka = stok.trim().toIntOrNull()

                    when {
                        namaBersih.isEmpty() -> {
                            pesanValidasi = "Nama produk wajib diisi."
                        }

                        namaBersih.length < 3 ||
                                namaBersih.length > 60 -> {
                            pesanValidasi =
                                "Nama produk harus terdiri dari 3 sampai 60 karakter."
                        }

                        !namaBersih.any { it.isLetter() } -> {
                            pesanValidasi =
                                "Nama produk tidak boleh hanya angka atau simbol."
                        }

                        !namaBersih.matches(
                            Regex("^[\\p{L}\\p{N}\\s.,'()\\-]+$")
                        ) -> {
                            pesanValidasi =
                                "Nama produk mengandung karakter yang tidak diperbolehkan."
                        }

                        deskripsiBersih.isEmpty() -> {
                            pesanValidasi = "Deskripsi wajib diisi."
                        }

                        deskripsiBersih.length < 10 ||
                                deskripsiBersih.length > 1000 -> {
                            pesanValidasi =
                                "Deskripsi harus terdiri dari 10 sampai 1000 karakter."
                        }

                        !deskripsiBersih.any { it.isLetter() } -> {
                            pesanValidasi =
                                "Deskripsi harus mengandung huruf."
                        }

                        hargaAngka == null ||
                                !hargaAngka.isFinite() ||
                                hargaAngka <= 0 -> {
                            pesanValidasi =
                                "Harga harus berupa angka lebih dari 0."
                        }

                        stokAngka == null || stokAngka < 0 -> {
                            pesanValidasi =
                                "Stok harus berupa bilangan bulat 0 atau lebih."
                        }

                        kategoriId == null -> {
                            pesanValidasi = "Kategori wajib dipilih."
                        }

                        else -> {
                            pesanValidasi = null

                            onSimpan(
                                ProdukRequest(
                                    namaProduk = namaBersih,
                                    deskripsi = deskripsiBersih,
                                    harga = hargaAngka,
                                    stok = stokAngka,
                                    kategoriId = kategoriId!!,
                                    gambar = produk?.gambar
                                )
                            )
                        }
                    }
                }
            ) {
                Text(if (isLoading) "Menyimpan..." else "Simpan")
            }
        },
        dismissButton = {
            TextButton(
                enabled = !isLoading,
                onClick = onDismiss
            ) {
                Text("Batal")
            }
        }
    )
}
