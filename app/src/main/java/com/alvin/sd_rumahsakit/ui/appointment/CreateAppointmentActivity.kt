package com.alvin.sd_rumahsakit.ui.appointment

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.alvin.sd_rumahsakit.R
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class CreateAppointmentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_appointment)

        supportActionBar?.title = "Buat Pertemuan Baru"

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

            val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                val formattedDate = "$selectedYear-${String.format("%02d", selectedMonth + 1)}-${String.format("%02d", selectedDay)}"
                etDate.setText(formattedDate)
            }, year, month, day)

            datePickerDialog.show()
        }
    }
}