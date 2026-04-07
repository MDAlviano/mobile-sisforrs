package com.alvin.sd_rumahsakit.data.model

import java.util.Date

data class Kunjungan(
    val idKunjungan: String,
    val idPasien: String,
    val tanggalKunjungan: String,
    val diagnosa: String,
    val biaya: Int
)