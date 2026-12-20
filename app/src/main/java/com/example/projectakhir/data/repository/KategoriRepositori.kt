package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.Kategori
import com.example.projectakhir.data.model.KategoriRequest
import com.example.projectakhir.data.remote.ApiService

class KategoriRepository(
    private val apiService: ApiService
) {
    suspend fun getKategori(): List<Kategori> {
        val response = apiService.getKategori()

        if (response.isSuccessful) {
            return response.body()?.data
                ?: throw Exception("Data kategori tidak ditemukan")
        } else {
            throw Exception("Gagal mengambil kategori: ${response.code()}")
        }
    }

    suspend fun tambahKategori(
        token: String,
        nama: String
    ) {
        val response = apiService.tambahKategori(
            "Bearer $token",
            KategoriRequest(nama)
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal menambahkan kategori: ${response.code()}")
        }
    }

    suspend fun updateKategori(
        token: String,
        id: Int,
        nama: String
    ) {
        val response = apiService.updateKategori(
            "Bearer $token",
            id,
            KategoriRequest(nama)
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal mengubah kategori: ${response.code()}")
        }
    }

    suspend fun hapusKategori(
        token: String,
        id: Int
    ) {
        val response = apiService.hapusKategori(
            "Bearer $token",
            id
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal menghapus kategori: ${response.code()}")
        }
    }
}