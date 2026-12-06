
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.ApiResponse
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.model.ProdukRequest
import com.example.projectakhir.data.remote.ApiService
import com.example.projectakhir.data.session.AdminSession

class ProdukRepository(
    private val apiService: ApiService
) {

    // Menampilkan seluruh produk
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

    // Menampilkan detail produk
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

    // Menambahkan produk
    suspend fun tambahProduk(request: ProdukRequest): Produk {
        val token = AdminSession.token
            ?: throw Exception("Token Admin tidak ditemukan. Silakan login kembali.")

        val response = apiService.tambahProduk(
            authorization = "Bearer $token",
            request = request
        )

        if (response.isSuccessful) {
            val result: ApiResponse<Produk>? = response.body()
            return result?.data
                ?: throw Exception("Data produk tidak ditemukan")
        } else {
            throw Exception(
                "Gagal menambahkan produk: ${response.code()} ${response.message()}"
            )
        }
    }

    // Mengedit produk
    suspend fun updateProduk(
        id: Int,
        request: ProdukRequest
    ): Produk {
        val token = AdminSession.token
            ?: throw Exception("Token Admin tidak ditemukan. Silakan login kembali.")

        val response = apiService.updateProduk(
            authorization = "Bearer $token",
            id = id,
            request = request
        )

        if (response.isSuccessful) {
            val result: ApiResponse<Produk>? = response.body()
            return result?.data
                ?: throw Exception("Data produk hasil edit tidak ditemukan")
        } else {
            throw Exception(
                "Gagal mengedit produk: ${response.code()} ${response.message()}"
            )
        }
    }

    // Menghapus produk
    suspend fun hapusProduk(id: Int) {
        val token = AdminSession.token
            ?: throw Exception("Token Admin tidak ditemukan. Silakan login kembali.")

        val response = apiService.hapusProduk(
            authorization = "Bearer $token",
            id = id
        )

        if (!response.isSuccessful) {
            throw Exception(
                "Gagal menghapus produk: ${response.code()} ${response.message()}"
            )
        }
    }
}
