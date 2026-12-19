
package com.example.projectakhir.data.model

import com.google.gson.annotations.SerializedName

data class PesananRequest(
    @SerializedName("nama_pelanggan")
    val namaPelanggan: String,

    @SerializedName("no_hp")
    val noHp: String,

    val alamat: String,

    @SerializedName("metode_pembayaran")
    val metodePembayaran: String,

    val items: List<DetailPesananRequest>
)

data class DetailPesananRequest(
    @SerializedName("produk_id")
    val produkId: Int,

    val jumlah: Int
)
