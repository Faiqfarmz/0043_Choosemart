package com.example.projectakhir.data.model

data class AdminLoginRequest(
    val email: String,
    val password: String
)

data class AdminLoginData(
    val id: Int,
    val nama: String,
    val email: String,
    val token: String
)