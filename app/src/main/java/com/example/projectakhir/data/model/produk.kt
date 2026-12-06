
package com.example.projectakhir.data.model

import com.google.gson.annotations.SerializedName

data class Produk(
    val id: Int,
    val nama: String,
    val harga: Double,
    val deskripsi: String,
    val kategori: String,

    @SerializedName("kategori_id")
    val kategoriId: Int? = null,

    val stok: Int = 0,

    val gambar: String? = null
)
