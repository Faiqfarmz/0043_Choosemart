
package com.example.projectakhir.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.data.model.DetailPesananRequest
import com.example.projectakhir.data.model.PesananRequest
import com.example.projectakhir.viewmodel.KeranjangViewModel
import com.example.projectakhir.viewmodel.PesananViewModel
import java.text.NumberFormat
import java.util.Locale

private val CheckoutNavy = Color(0xFF172B4D)
private val CheckoutBackground = Color(0xFFF3F5F9)
private val CheckoutSoftNavy = Color(0xFFE8EDF5)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    keranjangViewModel: KeranjangViewModel,
    onBack: () -> Unit,
    pesananViewModel: PesananViewModel = viewModel()
) {
    val daftarKeranjang by
    keranjangViewModel.daftarKeranjang.collectAsState()

    val isLoading by pesananViewModel.isLoading.collectAsState()
    val pesananBerhasil by pesananViewModel.pesananBerhasil.collectAsState()
    val error by pesananViewModel.error.collectAsState()

    var namaPelanggan by remember { mutableStateOf("") }
    var noHp by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var metodePembayaran by remember { mutableStateOf("Transfer Bank") }

    val pilihanPembayaran = listOf(
        "Transfer Bank",
        "E-Wallet",
        "COD"
    )

    val totalHarga = daftarKeranjang.sumOf { it.subtotal }

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    Scaffold(
        containerColor = CheckoutBackground,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Checkout",
                            fontWeight = FontWeight.Bold,
                            color = CheckoutNavy
                        )
                        Text(
                            "CHOOSEMART",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                    }
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text(
                            "← Kembali",
                            color = CheckoutNavy,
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // HEADER
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CheckoutNavy
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "Selesaikan Pesananmu",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Lengkapi data pengiriman dan pilih metode pembayaran.",
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // DATA PELANGGAN
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "Data Pelanggan",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CheckoutNavy
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = namaPelanggan,
                        onValueChange = { namaPelanggan = it },
                        label = { Text("Nama Pelanggan") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = noHp,
                        onValueChange = { noHp = it },
                        label = { Text("Nomor HP") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone
                        ),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = alamat,
                        onValueChange = { alamat = it },
                        label = { Text("Alamat Pengiriman") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // METODE PEMBAYARAN
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "Metode Pembayaran",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CheckoutNavy
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    pilihanPembayaran.forEach { pilihan ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = if (metodePembayaran == pilihan)
                                        CheckoutSoftNavy
                                    else
                                        Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = metodePembayaran == pilihan,
                                onClick = {
                                    metodePembayaran = pilihan
                                },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = CheckoutNavy
                                )
                            )

                            Text(
                                text = pilihan,
                                fontWeight = if (metodePembayaran == pilihan)
                                    FontWeight.Bold
                                else
                                    FontWeight.Normal,
                                color = CheckoutNavy
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // RINGKASAN PESANAN
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "Ringkasan Pesanan",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CheckoutNavy
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    daftarKeranjang.forEach { item ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 7.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    item.produk.nama,
                                    fontWeight = FontWeight.Medium,
                                    color = CheckoutNavy
                                )

                                Text(
                                    "${item.jumlah} produk",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }

                            Text(
                                formatRupiah.format(item.subtotal),
                                fontWeight = FontWeight.Bold,
                                color = CheckoutNavy
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        color = CheckoutSoftNavy
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Total Pembayaran",
                            fontWeight = FontWeight.Bold,
                            color = CheckoutNavy
                        )

                        Text(
                            formatRupiah.format(totalHarga),
                            fontWeight = FontWeight.Bold,
                            color = CheckoutNavy,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // ERROR MESSAGE
            if (error != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEBEE)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = error ?: "",
                        color = Color(0xFFB3261E),
                        modifier = Modifier.padding(14.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // BUTTON CHECKOUT
            Button(
                onClick = {
                    val request = PesananRequest(
                        namaPelanggan = namaPelanggan,
                        noHp = noHp,
                        alamat = alamat,
                        metodePembayaran = metodePembayaran,
                        items = daftarKeranjang.map {
                            DetailPesananRequest(
                                produkId = it.produk.id,
                                jumlah = it.jumlah
                            )
                        }
                    )

                    pesananViewModel.buatPesanan(request)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CheckoutNavy
                ),
                enabled = !isLoading &&
                        daftarKeranjang.isNotEmpty() &&
                        namaPelanggan.isNotBlank() &&
                        noHp.isNotBlank() &&
                        alamat.isNotBlank()
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Buat Pesanan",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }

    // DIALOG PESANAN BERHASIL
    if (pesananBerhasil != null) {
        AlertDialog(
            onDismissRequest = {},
            shape = RoundedCornerShape(20.dp),
            containerColor = Color.White,
            title = {
                Text(
                    "Pesanan Berhasil!",
                    fontWeight = FontWeight.Bold,
                    color = CheckoutNavy
                )
            },
            text = {
                Column {
                    Text(
                        "Pesanan kamu berhasil dibuat.",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "Kode Pesanan",
                        fontWeight = FontWeight.Bold,
                        color = CheckoutNavy
                    )

                    Text(
                        pesananBerhasil?.kodePesanan ?: "",
                        color = CheckoutNavy
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "Total Pembayaran",
                        fontWeight = FontWeight.Bold,
                        color = CheckoutNavy
                    )

                    Text(
                        formatRupiah.format(
                            pesananBerhasil?.totalHarga ?: 0.0
                        ),
                        color = CheckoutNavy
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        keranjangViewModel.kosongkanKeranjang()
                        pesananViewModel.resetStatus()
                        onBack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CheckoutNavy
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Selesai")
                }
            }
        )
    }
}