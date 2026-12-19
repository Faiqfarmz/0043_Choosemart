
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.PesananRequest
import com.example.projectakhir.data.model.PesananResponse
import com.example.projectakhir.data.remote.ApiService

class PesananRepository(
    private val apiService: ApiService
) {

    suspend fun buatPesanan(
        request: PesananRequest
    ): PesananResponse {

        val response = apiService.buatPesanan(request)

        if (response.isSuccessful) {
            return response.body()?.data
                ?: throw Exception("Data pesanan tidak ditemukan.")
        } else {
            throw Exception(
                "Gagal membuat pesanan. Kode: ${response.code()}"
            )
        }
    }
}
