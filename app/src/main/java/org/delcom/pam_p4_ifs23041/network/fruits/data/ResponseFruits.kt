package org.delcom.pam_p4_ifs23041.network.fruits.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseFruits (
    val fruits: List<ResponseFruitData>
)

@Serializable
data class ResponseFruit (
    val fruit: ResponseFruitData
)

@Serializable
data class ResponseFruitAdd (
    val fruitId: String
)

@Serializable
data class ResponseFruitData(
    val id: String,
    val nama: String,
    val nama_latin : String,
    val deskripsi: String,
    val warna: String,
    val musim_panen: String,
    val createdAt: String,
    val updatedAt: String
)