package org.delcom.pam_p4_ifs23041.network.fruits.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23041.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruit
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruitAdd
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruits
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseProfile

interface IFruitRepository {
    // Ambil profile developer
    suspend fun getProfile(): ResponseMessage<ResponseProfile?>

    // Ambil semua data Buah
    suspend fun getAllFruits(
        search: String? = null
    ): ResponseMessage<ResponseFruits?>

    // Tambah data buah
    suspend fun postFruit(
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part
    ): ResponseMessage<ResponseFruitAdd?>

    // Ambil data buah berdasarkan ID
    suspend fun getFruitById(
        fruitId: String
    ): ResponseMessage<ResponseFruit?>


    // Ubah data buah
    suspend fun putFruit(
        fruitId: String,
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // Hapus data buah
    suspend fun deleteFruit(
        fruitId: String
    ): ResponseMessage<String?>
}