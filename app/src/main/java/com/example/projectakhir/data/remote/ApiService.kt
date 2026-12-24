
package com.example.projectakhir.data.remote

import com.example.projectakhir.data.model.ApiResponse
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.model.ProdukRequest
import com.example.projectakhir.data.model.AdminLoginRequest
import com.example.projectakhir.data.model.AdminLoginData
import com.example.projectakhir.data.model.PesananRequest
import com.example.projectakhir.data.model.PesananResponse
import com.example.projectakhir.data.model.Kategori
import com.example.projectakhir.data.model.KategoriRequest
import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.data.model.PesananDetailAdmin
import com.example.projectakhir.data.model.UpdateStatusPesananRequest
import com.example.projectakhir.data.model.UpdateStatusPesananResponse
import com.example.projectakhir.data.model.LacakPesananApiResponse

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {

    // Menampilkan seluruh produk
    @GET("api/produk")
    suspend fun getProduk(): Response<ApiResponse<List<Produk>>>

    // Menampilkan detail produk berdasarkan ID
    @GET("api/produk/{id}")
    suspend fun getProdukById(
        @Path("id") id: Int
    ): Response<ApiResponse<Produk>>

    // Login Admin
    @POST("api/admin/login")
    suspend fun loginAdmin(
        @Body request: AdminLoginRequest
    ): Response<ApiResponse<AdminLoginData>>

    // Menambahkan produk
    @POST("api/produk")
    suspend fun tambahProduk(
        @Header("Authorization") authorization: String,
        @Body request: ProdukRequest
    ): Response<ApiResponse<Produk>>

    // Mengedit produk
    @PUT("api/produk/{id}")
    suspend fun updateProduk(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
        @Body request: ProdukRequest
    ): Response<ApiResponse<Produk>>

    // Menghapus produk
    @DELETE("api/produk/{id}")
    suspend fun hapusProduk(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Any>>

    // Membuat pesanan Checkout
    @POST("api/pesanan")
    suspend fun buatPesanan(
        @Body request: PesananRequest
    ): Response<ApiResponse<PesananResponse>>

    // Menampilkan seluruh kategori
    @GET("api/kategori")
    suspend fun getKategori(): Response<ApiResponse<List<Kategori>>>

    // Menambahkan kategori
    @POST("api/kategori")
    suspend fun tambahKategori(
        @Header("Authorization") authorization: String,
        @Body request: KategoriRequest
    ): Response<ApiResponse<Kategori>>

    // Mengedit kategori
    @PUT("api/kategori/{id}")
    suspend fun updateKategori(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
        @Body request: KategoriRequest
    ): Response<ApiResponse<Any>>

    // Menghapus kategori
    @DELETE("api/kategori/{id}")
    suspend fun hapusKategori(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Any>>

    // ==========================================
    // ADMIN ORDER MANAGEMENT
    // ==========================================

    // Menampilkan seluruh pesanan (Admin)
    @GET("api/pesanan")
    suspend fun getAllPesanan(
        @Header("Authorization") authorization: String
    ): Response<ApiResponse<List<PesananAdmin>>>

    // Menampilkan detail pesanan (Admin)
    @GET("api/pesanan/{id}")
    suspend fun getPesananById(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int
    ): Response<ApiResponse<PesananDetailAdmin>>

    // Mengubah status pesanan (Admin)
    @PUT("api/pesanan/{id}/status")
    suspend fun updateStatusPesanan(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
        @Body request: UpdateStatusPesananRequest
    ): Response<ApiResponse<UpdateStatusPesananResponse>>

    // ==========================================
    // CUSTOMER ORDER HISTORY
    // ==========================================

    // Mengambil riwayat pesanan pelanggan
    @GET("api/pesanan/riwayat")
    suspend fun getRiwayatPesanan(
        @Query("no_hp") noHp: String
    ): Response<ApiResponse<List<PesananAdmin>>>

    // ==========================================
    // CUSTOMER ORDER TRACKING
    // ==========================================

    // Melacak pesanan pelanggan menggunakan kode dan nomor HP
    @GET("api/pesanan/lacak")
    suspend fun lacakPesanan(
        @Query("kode_pesanan") kodePesanan: String,
        @Query("no_hp") noHp: String
    ): Response<LacakPesananApiResponse>
}
