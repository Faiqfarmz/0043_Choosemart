
package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.PesananPelanggan
import com.example.projectakhir.data.remote.RetrofitClient

class LacakPesananRepository {

    suspend fun lacakPesanan(
        kodePesanan: String,
        noHp: String
    ): PesananPelanggan {

        val response = RetrofitClient.apiService.lacakPesanan(
            kodePesanan,
            noHp
        )

        val body = response.body()

        if (response.isSuccessful && body?.success == true) {
            return body.data
                ?: throw Exception("Data pesanan tidak ditemukan.")
        }

        throw Exception(
            body?.message ?: "Pesanan tidak ditemukan. Periksa kembali data Anda."
        )
    }
}
