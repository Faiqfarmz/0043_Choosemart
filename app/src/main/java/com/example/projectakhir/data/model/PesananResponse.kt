
package com.example.projectakhir.data.model

import com.google.gson.annotations.SerializedName

data class PesananResponse(
    val id: Int,

    @SerializedName("kode_pesanan")
    val kodePesanan: String,

    @SerializedName("total_harga")
    val totalHarga: Double,

    @SerializedName("status_pesanan")
    val statusPesanan: String
)
