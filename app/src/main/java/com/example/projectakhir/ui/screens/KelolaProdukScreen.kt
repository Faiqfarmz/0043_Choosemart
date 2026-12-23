
package com.example.projectakhir.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.model.ProdukRequest
import com.example.projectakhir.viewmodel.ProdukViewModel
import java.text.NumberFormat
import java.util.Locale

private val ProdukNavy = Color(0xFF172B4D)
private val ProdukNavyLight = Color(0xFF29466F)
private val ProdukBackground = Color(0xFFF4F6FA)
private val ProdukTextDark = Color(0xFF263449)
private val ProdukTextMuted = Color(0xFF8290A3)
private val ProdukRed = Color(0xFFD64545)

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
            .background(ProdukBackground)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Kelola Produk",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = ProdukNavy
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Kelola seluruh produk CHOOSEMART",
                    style = MaterialTheme.typography.bodySmall,
                    color = ProdukTextMuted
                )
            }

            TextButton(
                onClick = onKembali,
                enabled = !isOperationLoading
            ) {
                Text(
                    text = "Kembali",
                    color = ProdukNavy,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = ProdukNavy
            ),
            elevation = CardDefaults.cardElevation(3.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Manajemen Produk",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Tambahkan dan atur produk yang tersedia di CHOOSEMART.",
                    color = Color.White.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        viewModel.clearMessage()
                        produkDiedit = null
                        tampilForm = true
                    },
                    enabled = !isOperationLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = ProdukNavy
                    )
                ) {
                    Text(
                        text = "Tambah Produk",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        if (successMessage != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5F5EB)
                )
            ) {
                Text(
                    text = successMessage!!,
                    color = Color(0xFF237A46),
                    modifier = Modifier.padding(14.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

        if (error != null && !tampilForm) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFEBEE)
                )
            ) {
                Text(
                    text = error!!,
                    color = ProdukRed,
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
                text = "Daftar Produk",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = ProdukTextDark
            )

            Surface(
                color = Color(0xFFE5EAF2),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "${daftarProduk.size} Produk",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    ),
                    color = ProdukNavy,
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
                    CircularProgressIndicator(color = ProdukNavy)
                }
            }

            daftarProduk.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Belum ada produk",
                            style = MaterialTheme.typography.titleMedium,
                            color = ProdukTextDark,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Silakan tambahkan produk baru.",
                            color = ProdukTextMuted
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
                        items = daftarProduk,
                        key = { it.id }
                    ) { produk ->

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
                                    text = produk.nama,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = ProdukNavy
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Surface(
                                    color = Color(0xFFE9EEF6),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = produk.kategori,
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 5.dp
                                        ),
                                        color = ProdukNavy,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = formatRupiah.format(produk.harga),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = ProdukNavyLight
                                )

                                Spacer(modifier = Modifier.height(5.dp))

                                Text(
                                    text = "Stok: ${produk.stok}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = ProdukTextDark
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = produk.deskripsi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ProdukTextMuted
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            viewModel.clearMessage()
                                            produkDiedit = produk
                                            tampilForm = true
                                        },
                                        enabled = !isOperationLoading,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text(
                                            text = "Edit",
                                            color = ProdukNavy,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.clearMessage()
                                            produkDihapus = produk
                                        },
                                        enabled = !isOperationLoading,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = ProdukRed
                                        )
                                    ) {
                                        Text(
                                            text = "Hapus",
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (isOperationLoading) {
            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                color = ProdukNavy
            )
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
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    text = "Hapus Produk",
                    fontWeight = FontWeight.Bold,
                    color = ProdukNavy
                )
            },
            text = {
                Text(
                    text = "Apakah kamu yakin ingin menghapus ${produk.nama}?"
                )
            },
            confirmButton = {
                Button(
                    enabled = !isOperationLoading,
                    onClick = {
                        viewModel.hapusProduk(produk.id)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProdukRed
                    ),
                    shape = RoundedCornerShape(10.dp)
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
                    Text(
                        text = "Batal",
                        color = ProdukNavy
                    )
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
        shape = RoundedCornerShape(20.dp),
        title = {
            Column {
                Text(
                    text = if (produk == null) "Tambah Produk"
                    else "Edit Produk",
                    fontWeight = FontWeight.Bold,
                    color = ProdukNavy
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Lengkapi informasi produk berikut.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ProdukTextMuted
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 430.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                        pesanValidasi = null
                    },
                    label = { Text("Nama Produk") },
                    placeholder = { Text("Masukkan nama produk") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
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
                    placeholder = { Text("Masukkan deskripsi produk") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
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
                    placeholder = { Text("Contoh: 15000") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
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
                    placeholder = { Text("Masukkan jumlah stok") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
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
                        enabled = !isLoading,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Kategori: $namaKategori",
                            color = ProdukNavy
                        )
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
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (error != null) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = ProdukNavy
                    )
                }
            }
        },
        confirmButton = {
            Button(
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
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ProdukNavy
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    if (isLoading) "Menyimpan..." else "Simpan",
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(
                enabled = !isLoading,
                onClick = onDismiss
            ) {
                Text(
                    text = "Batal",
                    color = ProdukNavy
                )
            }
        }
    )
}
