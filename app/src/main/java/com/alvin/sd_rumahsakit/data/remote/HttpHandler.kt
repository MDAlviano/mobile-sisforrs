package com.alvin.sd_rumahsakit.data.remote

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object HttpHandler {
    private const val BASE_URL = "http://localhost:8000"

    fun get(endpoint: String): String {
        val url = URL(BASE_URL + "/$endpoint")
        val connection = url.openConnection() as HttpURLConnection

        return try {
            connection.requestMethod = "GET"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                connection.errorStream.bufferedReader().use { it.readText() }
            }
        } catch (e: Exception) {
            "Error get ${e.message}"
        }
    }

    fun post(endpoint: String, body: JSONObject): String {
        val url = URL(BASE_URL + "/$endpoint")
        val connection = url.openConnection() as HttpURLConnection

        return try {
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true

            val outputStream = connection.outputStream
            outputStream.write(body.toString().toByteArray())
            outputStream.flush()
            outputStream.close()

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                connection.errorStream.bufferedReader().use { it.readText() }
            }
        } catch (e: Exception) {
            "Error post ${e.message}"
        }
    }
}