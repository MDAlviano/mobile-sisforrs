package com.alvin.sd_rumahsakit.data.model

import java.util.Date

data class Appointment(
    val id: Int,
    val idPasien: String,
    val tanggalKunjungan: String,
    val poliTujuan: String,
    val status: String,
    val createdAt: String
)
