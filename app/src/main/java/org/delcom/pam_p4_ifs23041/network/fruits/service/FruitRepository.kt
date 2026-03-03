package org.delcom.pam_p4_ifs23041.network.fruits.service


import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23041.helper.SuspendHelper
import org.delcom.pam_p4_ifs23041.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruit
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruitAdd
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruits
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseProfile

class FruitRepository (private val fruitApiService: FruitApiService): IFruitRepository {
    override suspend fun getProfile(): ResponseMessage<ResponseProfile?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.getProfile()
        }
    }

    override suspend fun getAllFruits(search: String?): ResponseMessage<ResponseFruits?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.getAllFruits(search)
        }
    }

    override suspend fun postFruit(
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part
    ): ResponseMessage<ResponseFruitAdd?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.postFruit(
                nama = nama,
                nama_latin = nama_latin,
                deskripsi = deskripsi,
                warna = warna,
                musim_panen = musim_panen,
                file = file
            )
        }
    }

    override suspend fun getFruitById(fruitId: String): ResponseMessage<ResponseFruit?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.getFruitById(fruitId)
        }
    }

    override suspend fun putFruit(
        fruitId: String,
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part?
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.putFruit(
                fruitId = fruitId,
                nama = nama,
                nama_latin = nama_latin,
                deskripsi = deskripsi,
                warna = warna,
                musim_panen = musim_panen,
                file = file
            )
        }
    }

    override suspend fun deleteFruit(fruitId: String): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            fruitApiService.deleteFruit(fruitId)
        }
    }
}