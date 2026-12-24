
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.remote.ApiConfig
import com.example.projectakhir.data.model.PesananAdmin

class PesananRiwayatRepository {

    private val apiService = ApiConfig.getApiService()

    suspend fun getRiwayatPesanan(noHp: String): List<PesananAdmin> {
        val response = apiService.getRiwayatPesanan(noHp)

        if (response.isSuccessful) {
            val body = response.body()

            if (body?.success == true) {
                return body.data ?: emptyList()
            }

            throw Exception(body?.message ?: "Gagal mengambil riwayat pesanan.")
        }

        throw Exception("Gagal mengambil riwayat pesanan: ${response.code()}")
    }
}
