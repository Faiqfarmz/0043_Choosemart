
package com.example.projectakhir.data.model

data class Produk(
    val id: Int,
    val nama: String,
    val harga: Double,
    val deskripsi: String,
    val kategori: String,
    val gambar: String? = null
)
