
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.data.model.PesananDetailAdmin
import com.example.projectakhir.data.model.UpdateStatusPesananRequest
import com.example.projectakhir.data.remote.ApiConfig

class AdminPesananRepository {

    private val apiService = ApiConfig.getApiService()

    private fun getToken(): String {
        val token =
            com.example.projectakhir.data.session.AdminSession.token
                ?: throw Exception("Sesi Admin berakhir. Silakan login kembali.")

        return "Bearer $token"
    }

    suspend fun getAllPesanan(): List<PesananAdmin> {
        val response = apiService.getAllPesanan(getToken())

        if (response.isSuccessful) {
            return response.body()?.data ?: emptyList()
        }

        throw Exception("Gagal mengambil pesanan: ${response.code()}")
    }

    suspend fun getPesananById(id: Int): PesananDetailAdmin {
        val response = apiService.getPesananById(getToken(), id)

        if (response.isSuccessful) {
            return response.body()?.data
                ?: throw Exception("Detail pesanan kosong.")
        }

        throw Exception("Gagal mengambil detail: ${response.code()}")
    }

    suspend fun updateStatusPesanan(
        id: Int,
        status: String
    ): String {
        val response = apiService.updateStatusPesanan(
            getToken(),
            id,
            UpdateStatusPesananRequest(status)
        )

        if (response.isSuccessful) {
            return response.body()?.message
                ?: "Status pesanan berhasil diperbarui."
        }

        throw Exception("Gagal mengubah status: ${response.code()}")
    }
}
