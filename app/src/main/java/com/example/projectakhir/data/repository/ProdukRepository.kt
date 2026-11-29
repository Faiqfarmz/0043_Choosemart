
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.ApiResponse
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.remote.ApiService

class ProdukRepository(
    private val apiService: ApiService
) {

    suspend fun getProduk(): List<Produk> {
        val response = apiService.getProduk()

        if (response.isSuccessful) {
            val result: ApiResponse<List<Produk>>? = response.body()
            return result?.data ?: emptyList()
        } else {
            throw Exception(
                "Gagal mengambil data produk: ${response.code()} ${response.message()}"
            )
        }
    }

    suspend fun getProdukById(id: Int): Produk {
        val response = apiService.getProdukById(id)

        if (response.isSuccessful) {
            val result: ApiResponse<Produk>? = response.body()
            return result?.data
                ?: throw Exception("Data produk tidak ditemukan")
        } else {
            throw Exception(
                "Gagal mengambil detail produk: ${response.code()} ${response.message()}"
            )
        }
    }
}
