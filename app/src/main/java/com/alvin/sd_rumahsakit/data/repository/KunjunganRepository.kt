package com.alvin.sd_rumahsakit.data.repository

import com.alvin.sd_rumahsakit.data.model.Kunjungan
import com.alvin.sd_rumahsakit.data.remote.HttpHandler
import org.json.JSONArray
import org.json.JSONObject

object KunjunganRepository {
    fun getKunjungan(idPasien: String): List<Kunjungan> {
        var list = mutableListOf<Kunjungan>()
        try {
            val response = HttpHandler.get("kunjungan?id_pasien=$idPasien")
            val jsonObject = JSONObject(response)
            val jsonArray = jsonObject.getJSONArray("data")

            list = jsonParser(jsonArray) { data ->
                Kunjungan(
                    idKunjungan = data.getString("id_kunjungan"),
                    idPasien = data.getString("id_pasien"),
                    tanggalKunjungan = data.getString("tanggal_kunjungan"),
                    diagnosa = data.getString("diagnosa"),
                    biaya = data.getInt("biaya")
                )
            }
        } catch (e: Exception) {
            e.message
        }

        return list

    }

    fun <T> jsonParser(jsonArray: JSONArray, transformer: (JSONObject) -> T): MutableList<T> {
        val list = mutableListOf<T>()
        for (i in 0 until jsonArray.length()) {
            try {
                val jsonObject = jsonArray.getJSONObject(i)
                list.add(transformer(jsonObject))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        return list
    }
}