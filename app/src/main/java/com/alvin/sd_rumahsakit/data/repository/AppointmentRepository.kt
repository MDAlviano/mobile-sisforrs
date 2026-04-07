package com.alvin.sd_rumahsakit.data.repository

import com.alvin.sd_rumahsakit.data.remote.HttpHandler
import org.json.JSONObject
import java.util.Date

object AppointmentRepository {
    fun createAppointment(idPasien: String, tanggalKunjungan: String, poliTujuan: String): String {
        val body = JSONObject().apply {
            put("id_pasien", idPasien)
            put("tanggal_kunjungan", tanggalKunjungan)
            put("poli_tujuan", poliTujuan)
        }

        return HttpHandler.post("appointment", body)
    }
}