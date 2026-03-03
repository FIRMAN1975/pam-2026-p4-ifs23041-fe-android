package org.delcom.pam_p4_ifs23041.network.fruits.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23041.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruit
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruitAdd
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruits
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseProfile
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface FruitApiService {
    // Ambil profile developer
    @GET("profile")
    suspend fun getProfile(): ResponseMessage<ResponseProfile?>

    // Ambil semua data buah
    @GET("fruits")
    suspend fun getAllFruits(
        @Query("search") search: String? = null
    ): ResponseMessage<ResponseFruits?>

    // Tambah data buah
    @Multipart
    @POST("/fruits")
    suspend fun postFruit(
        @Part("nama") nama: RequestBody,
        @Part("nama_latin") nama_latin: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("warna") warna: RequestBody,
        @Part("musim_panen") musim_panen: RequestBody,
        @Part file: MultipartBody.Part
    ): ResponseMessage<ResponseFruitAdd?>

    // Ambil data buah berdasarkan ID
    @GET("fruits/{fruitId}")
    suspend fun getFruitById(
        @Path("fruitId") fruitId: String
    ): ResponseMessage<ResponseFruit?>


    // Ubah data buah
    @Multipart
    @PUT("/fruits/{fruitId}")
    suspend fun putFruit(
        @Path("fruitId") fruitId: String,
        @Part("nama") nama: RequestBody,
        @Part("nama_latin") nama_latin: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("manfaat") warna: RequestBody,
        @Part("efekSamping") musim_panen: RequestBody,
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // Hapus data buah
    @DELETE("fruits/{fruitId}")
    suspend fun deleteFruit(
        @Path("fruitId") fruitId: String
    ): ResponseMessage<String?>
}