package com.alvin.sd_rumahsakit.data.repository

import com.alvin.sd_rumahsakit.data.remote.HttpHandler
import org.json.JSONObject

object AuthRepository {
    fun login(username: String, password: String): String {
        val body = JSONObject().apply {
            put("username", username)
            put("password", password)
        }

        return HttpHandler.post("login", body)
    }
}