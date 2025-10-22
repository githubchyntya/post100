package com.pmobile.post100

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")

        val resultText = findViewById<TextView>(R.id.textResult)
        resultText.text = """
            Full Name: $fullName
            Username: $username
            Age: $age
            Email: $email
            Gender: $gender
        """.trimIndent()
    }
}
