package com.pmobile.post100

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editFullName = findViewById<EditText>(R.id.editFullName)
        val editUsername = findViewById<EditText>(R.id.editUsername)
        val editAge = findViewById<EditText>(R.id.editAge)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val radioMale = findViewById<RadioButton>(R.id.radioMale)
        val radioFemale = findViewById<RadioButton>(R.id.radioFemale)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val gender = if (radioMale.isChecked) "Laki-laki" else "Perempuan"

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("fullName", editFullName.text.toString())
            intent.putExtra("username", editUsername.text.toString())
            intent.putExtra("age", editAge.text.toString())
            intent.putExtra("email", editEmail.text.toString())
            intent.putExtra("gender", gender)
            startActivity(intent)
        }
    }
}
