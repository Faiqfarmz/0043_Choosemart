
package com.example.projectakhir.data.remote

import com.example.projectakhir.data.model.ApiResponse
import com.example.projectakhir.data.model.Produk
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import com.example.projectakhir.data.model.AdminLoginRequest
import com.example.projectakhir.data.model.AdminLoginData
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @GET("api/produk")
    suspend fun getProduk(): Response<ApiResponse<List<Produk>>>

    @GET("api/produk/{id}")
    suspend fun getProdukById(
        @Path("id") id: Int
    ): Response<ApiResponse<Produk>>

    @POST("api/admin/login")
    suspend fun loginAdmin(
        @Body request: AdminLoginRequest
    ): Response<ApiResponse<AdminLoginData>>
}
