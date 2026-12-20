package com.example.projectakhir.data.model

import com.google.gson.annotations.SerializedName

data class Kategori(
    val id: Int,
    @SerializedName("nama_kategori")
    val namaKategori: String
)

data class KategoriRequest(
    @SerializedName("nama_kategori")
    val namaKategori: String
)