package com.example.projectakhir.data.model


import com.google.gson.annotations.SerializedName

data class ProdukRequest(
    @SerializedName("nama_produk")
    val namaProduk: String,

    val deskripsi: String,

    val harga: Double,

    val stok: Int,

    @SerializedName("kategori_id")
    val kategoriId: Int,

    val gambar: String? = null
)
