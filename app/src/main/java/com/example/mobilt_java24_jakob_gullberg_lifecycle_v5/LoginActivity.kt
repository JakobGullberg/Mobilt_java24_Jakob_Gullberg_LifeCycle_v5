package com.example.mobilt_java24_jakob_gullberg_lifecycle_v5

import android.os.Bundle
import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import android.view.View
import androidx.appcompat.widget.PopupMenu

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Kollar om användaren redan är inloggad
        val sharedPref = getSharedPreferences("user_pref", Context.MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("logged_in", false)
        if (isLoggedIn) {
            startActivity(Intent(this, FormActivity::class.java))
            finish() // Stänger LoginActivity
            return
        }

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
                // Sparar inloggning i SharedPreferences
                sharedPref.edit().putBoolean("logged_in", true).apply()

                // Gå vidare till nästa activity
                startActivity(Intent(this, FormActivity::class.java))
            } else {
                Toast.makeText(this, "Fel användarnamn eller lösenord", Toast.LENGTH_SHORT).show()
            }
        }

        //  PopupMenu-knappen - Gick inte via themes.xml.
        val btnMenu = findViewById<Button>(R.id.btnMenu)
        btnMenu.setOnClickListener { view: View ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.main_menu, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_login -> {
                        val sharedPref = getSharedPreferences("user_pref", Context.MODE_PRIVATE)
                        sharedPref.edit().putBoolean("logged_in", false).apply()

                        startActivity(Intent(this, LoginActivity::class.java))
                        true
                    }
                    R.id.menu_form -> {
                        startActivity(Intent(this, FormActivity::class.java))
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }

    }

}
