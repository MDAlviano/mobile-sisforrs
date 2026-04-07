package com.alvin.sd_rumahsakit.ui.appointment

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.alvin.sd_rumahsakit.R
import com.alvin.sd_rumahsakit.data.repository.AppointmentRepository
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.Calendar

class CreateAppointmentActivity : AppCompatActivity() {

    private lateinit var btnCreate: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_appointment)

        supportActionBar?.title = "Buat Pertemuan Baru"

        val idPasien = intent.getStringExtra("idPasien")

        if (idPasien.isNullOrEmpty()) {
            Toast.makeText(this, "idPasien not found", Toast.LENGTH_SHORT).show()
        }

        btnCreate = findViewById(R.id.btnCreate)

        val items = listOf("Poli Umum", "Poli Gigi", "Poli KIA", "Poli Spesialis")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        val spinner = findViewById<Spinner>(R.id.spJenisPoli)
        spinner.adapter = adapter

        val etDate = findViewById<TextInputEditText>(R.id.etDate)

        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog =
                DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate = "$selectedYear-${
                        String.format(
                            "%02d",
                            selectedMonth + 1
                        )
                    }-${String.format("%02d", selectedDay)}"
                    etDate.setText(formattedDate)
                }, year, month, day)

            datePickerDialog.show()
        }

        btnCreate.setOnClickListener {
            performCreate(idPasien!!, etDate.text.toString(), spinner.selectedItem.toString())
        }
    }

    private fun performCreate(idPasien: String, date: String, poli: String) {
        btnCreate.isEnabled = false
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = AppointmentRepository.createAppointment(idPasien, date, poli)
                val json = JSONObject(response)

                withContext(Dispatchers.Main) {
                    if (json.getBoolean("status")) {
                        finish()
                        Toast.makeText(
                            this@CreateAppointmentActivity,
                            "Success create appointment",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        btnCreate.isEnabled = true
                        Toast.makeText(
                            this@CreateAppointmentActivity,
                            "Failed to create appointment",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    btnCreate.isEnabled = true
                    Toast.makeText(
                        this@CreateAppointmentActivity,
                        "Failed create appointment",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}