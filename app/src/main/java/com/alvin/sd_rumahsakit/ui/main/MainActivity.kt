package com.alvin.sd_rumahsakit.ui.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alvin.sd_rumahsakit.R
import com.alvin.sd_rumahsakit.data.model.Kunjungan
import com.alvin.sd_rumahsakit.data.repository.KunjunganRepository
import com.alvin.sd_rumahsakit.ui.appointment.CreateAppointmentActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var btnToCreateAppointment: MaterialButton
    private lateinit var rv: RecyclerView

    private val list = mutableListOf<Kunjungan>()
    private var idPasien: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnToCreateAppointment = findViewById(R.id.btnToAppointment)
        rv = findViewById(R.id.rvHistory)

        idPasien = intent.getStringExtra("idPasien")!!

        btnToCreateAppointment.setOnClickListener {
            Intent(this@MainActivity, CreateAppointmentActivity::class.java).also {
                it.putExtra("idPasien", idPasien)
                startActivity(it)
            }
        }

        setAdapter()
        setData(idPasien)
    }

    override fun onStart() {
        super.onStart()

        setData(idPasien)
    }

    private fun setAdapter() {
        val adapter = HistoryAdapter(list)
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)
    }

    private fun setData(idPasien: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = KunjunganRepository.getKunjungan(idPasien)

                withContext(Dispatchers.Main) {
                    if (response.isNotEmpty()) {
                        list.clear()
                        list.addAll(response)
                        rv.adapter?.notifyDataSetChanged()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Log.e("fetch histories", e.message.toString())
                    val root = findViewById<View>(R.id.viewMain)
                    Snackbar.make(root, "Gagal mengambil data", Snackbar.LENGTH_INDEFINITE)
                        .setAction("Ulangi") {
                            setData(idPasien)
                        }
                        .show()
                }
            }
        }
    }
}