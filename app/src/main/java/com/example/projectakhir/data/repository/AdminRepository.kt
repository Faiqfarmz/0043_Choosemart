package com.example.projectakhir.data.repository

import com.example.projectakhir.data.model.AdminLoginRequest
import com.example.projectakhir.data.model.AdminLoginData
import com.example.projectakhir.data.model.ApiResponse
import com.example.projectakhir.data.remote.ApiService

class AdminRepository(
    private val apiService: ApiService
) {
    suspend fun loginAdmin(
        email: String,
        password: String
    ): AdminLoginData {
        val response = apiService.loginAdmin(
            AdminLoginRequest(email, password)
        )

        if (response.isSuccessful) {
            val result = response.body()

            return result?.data
                ?: throw Exception("Data Admin tidak ditemukan")
        } else {
            throw Exception("Email atau password salah")
        }
    }
}
