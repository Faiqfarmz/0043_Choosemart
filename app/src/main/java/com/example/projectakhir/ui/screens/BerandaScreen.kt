
package com.example.projectakhir.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BerandaNavy = Color(0xFF405581)
private val BerandaDark = Color(0xFF263858)
private val BerandaBackground = Color(0xFFF5F6FA)

@Composable
fun BerandaScreen(
    onMulaiBelanja: () -> Unit,
    onLacakPesanan: () -> Unit,
    onLoginAdmin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BerandaBackground)
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(38.dp))

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "CHOOSEMART",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BerandaNavy,
                    letterSpacing = 0.5.sp
                )

                Text(
                    text = "Choose Local, Support Local.",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFE3E9F5)
            ) {
                Text(
                    text = "🛍️",
                    modifier = Modifier.padding(12.dp),
                    fontSize = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // HERO BANNER
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = BerandaNavy
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                BerandaNavy,
                                BerandaDark
                            )
                        )
                    )
                    .padding(22.dp)
            ) {
                Column {
                    Text(
                        text = "SELAMAT DATANG DI",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Belanja Produk Lokal Lebih Mudah!",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Temukan berbagai produk UMKM pilihan dalam satu aplikasi CHOOSEMART.",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 13.sp,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = Color.White.copy(alpha = 0.18f)
                    ) {
                        Text(
                            text = "Dukung Produk Lokal 🇮🇩",
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 8.dp
                            ),
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // MENU TITLE
        Text(
            text = "Mulai Jelajahi CHOOSEMART",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF252D40)
        )

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = "Pilih layanan yang ingin kamu gunakan.",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(18.dp))

        // MULAI BELANJA
        Button(
            onClick = onMulaiBelanja,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BerandaNavy
            )
        ) {
            Text(
                text = "🛍️   Mulai Belanja",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(13.dp))

        // LACAK PESANAN
        OutlinedButton(
            onClick = onLacakPesanan,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = BerandaNavy
            )
        ) {
            Text(
                text = "📦   Lacak Pesanan",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(13.dp))

        // LOGIN ADMIN
        TextButton(
            onClick = onLoginAdmin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Login Administrator",
                fontSize = 13.sp,
                color = BerandaNavy,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        HorizontalDivider(
            color = Color(0xFFE1E4EC)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "CHOOSEMART • Choose Local, Support Local.",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 10.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}
