package com.alvin.sd_rumahsakit.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.alvin.sd_rumahsakit.R
import com.alvin.sd_rumahsakit.data.repository.AuthRepository
import com.alvin.sd_rumahsakit.ui.main.MainActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            if (etUsername.text.toString().isNotEmpty() && etPassword.text.toString()
                    .isNotEmpty()
            ) {
                performLogin(etUsername.text.toString(), etPassword.text.toString())
            } else {
                Toast.makeText(this@LoginActivity, "Please fill all fields!", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun performLogin(username: String, password: String) {
        btnLogin.isEnabled = false
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = AuthRepository.login(username, password)
                val json = JSONObject(response)

                withContext(Dispatchers.Main) {
                    if (json.getBoolean("status")) {
                        Toast.makeText(this@LoginActivity, "Login Success!", Toast.LENGTH_SHORT)
                            .show()

                        Intent(this@LoginActivity, MainActivity::class.java).also {
                            it.putExtra("idPasien", json.getString("id_pasien"))
                            startActivity(it)
                            finish()
                        }
                    } else {
                        btnLogin.isEnabled = true
                        Toast.makeText(this@LoginActivity, "Login Failed!", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    btnLogin.isEnabled = true
                    Toast.makeText(this@LoginActivity, e.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}