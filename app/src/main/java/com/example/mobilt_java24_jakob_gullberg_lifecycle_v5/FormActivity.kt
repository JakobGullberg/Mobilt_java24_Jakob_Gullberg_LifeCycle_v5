package com.example.mobilt_java24_jakob_gullberg_lifecycle_v5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

            Toast.makeText(this, "Data sparad!", Toast.LENGTH_SHORT).show()

            // Här kan du spara datan med SharedPreferences eller Room database
        }
    }
}
