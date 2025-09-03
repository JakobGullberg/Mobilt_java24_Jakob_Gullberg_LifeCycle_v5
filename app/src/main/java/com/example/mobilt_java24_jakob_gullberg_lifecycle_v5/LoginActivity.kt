package com.example.mobilt_java24_jakob_gullberg_lifecycle_v5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast


class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Hårdkodade credentials
        val usernameCorrect = "user123"
        val passwordCorrect = "password"

        btnLogin.setOnClickListener {
            val inputUsername = etUsername.text.toString()
            val inputPassword = etPassword.text.toString()

            if (inputUsername == usernameCorrect && inputPassword == passwordCorrect) {
                // Gå vidare till nästa activity
                val intent = Intent(this, FormActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Fel användarnamn eller lösenord", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
