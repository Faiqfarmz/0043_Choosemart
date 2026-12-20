
package com.example.projectakhir.data.model

import com.google.gson.annotations.SerializedName

data class PesananAdmin(
    val id: Int,
    @SerializedName("kode_pesanan")
    val kodePesanan: String,
    @SerializedName("nama_pelanggan")
    val namaPelanggan: String,
    @SerializedName("no_hp")
    val noHp: String,
    val alamat: String,
    @SerializedName("total_harga")
    val totalHarga: String,
    @SerializedName("metode_pembayaran")
    val metodePembayaran: String,
    @SerializedName("status_pesanan")
    val statusPesanan: String,
    @SerializedName("created_at")
    val createdAt: String
)

data class DetailPesananAdmin(
    val id: Int,
    @SerializedName("pesanan_id")
    val pesananId: Int,
    @SerializedName("produk_id")
    val produkId: Int,
    @SerializedName("nama_produk")
    val namaProduk: String,
    val harga: String,
    val jumlah: Int,
    val subtotal: String
)

data class PesananDetailAdmin(
    val id: Int,
    @SerializedName("kode_pesanan")
    val kodePesanan: String,
    @SerializedName("nama_pelanggan")
    val namaPelanggan: String,
    @SerializedName("no_hp")
    val noHp: String,
    val alamat: String,
    @SerializedName("total_harga")
    val totalHarga: String,
    @SerializedName("metode_pembayaran")
    val metodePembayaran: String,
    @SerializedName("status_pesanan")
    val statusPesanan: String,
    @SerializedName("created_at")
    val createdAt: String,
    val items: List<DetailPesananAdmin>
)

data class UpdateStatusPesananRequest(
    @SerializedName("status_pesanan")
    val statusPesanan: String
)

data class UpdateStatusPesananResponse(
    val id: Int,
    @SerializedName("status_pesanan")
    val statusPesanan: String
)
