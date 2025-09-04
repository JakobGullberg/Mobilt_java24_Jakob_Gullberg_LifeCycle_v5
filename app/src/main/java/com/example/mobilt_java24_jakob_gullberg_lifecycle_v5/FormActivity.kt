package com.example.mobilt_java24_jakob_gullberg_lifecycle_v5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import android.content.Context
import android.view.Menu
import android.view.MenuItem
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import androidx.appcompat.widget.PopupMenu

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val etAge = findViewById<EditText>(R.id.etAge)
        val cbDriverLicense = findViewById<CheckBox>(R.id.cbDriverLicense)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spCountry = findViewById<Spinner>(R.id.spCountry)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val sharedPref = getSharedPreferences("form_pref", Context.MODE_PRIVATE)

        // Hämtar sparad data
        etAge.setText(sharedPref.getString("age", ""))
        cbDriverLicense.isChecked = sharedPref.getBoolean("hasLicense", false)
        val savedGender = sharedPref.getString("gender", "")
        when (savedGender) {
            "Man" -> rgGender.check(R.id.rbMale)
            "Kvinna" -> rgGender.check(R.id.rbFemale)
        }
        etEmail.setText(sharedPref.getString("email", ""))
        val countryIndex = sharedPref.getInt("countryIndex", 0)
        spCountry.setSelection(countryIndex)

        //  Submit-knapp med validering
        btnSubmit.setOnClickListener {
            val age = etAge.text.toString()
            val hasLicense = cbDriverLicense.isChecked
            val selectedGender = when (rgGender.checkedRadioButtonId) {
                R.id.rbMale -> "Man"
                R.id.rbFemale -> "Kvinna"
                else -> ""
            }
            val email = etEmail.text.toString()
            val country = spCountry.selectedItem.toString()
            val countryPos = spCountry.selectedItemPosition

            //  Validering för ålder
            val agePattern = Regex("^[0-9]{1,3}$")
            if (!age.matches(agePattern)) {
                etAge.error = "Ogiltig ålder"
                return@setOnClickListener
            }

            // Regex-validering för email
            val emailPattern = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
            if (!email.matches(emailPattern)) {
                etEmail.error = "Ogiltig emailadress"
                return@setOnClickListener
            }

            // Sparar data i SharedPreferences
            sharedPref.edit().apply {
                putString("age", age)
                putBoolean("hasLicense", hasLicense)
                putString("gender", selectedGender)
                putString("email", email)
                putInt("countryIndex", countryPos)
                apply()
            }

            Toast.makeText(this, "Data sparad!", Toast.LENGTH_SHORT).show()

        }

        //  PopupMenu-knappen - försökte via themes men fungerade ej.
        val btnMenu = findViewById<Button>(R.id.btnMenu) // OBS: behöver finnas i layout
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
