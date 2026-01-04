package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FifthPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fifth_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Back Button: Navigate to FourthPageActivity (Previous Page)
        val backButton = findViewById<ImageView>(R.id.btnBack3)
        backButton.setOnClickListener {
            val intent = Intent(this, FourthPageActivity::class.java)
            startActivity(intent)
            finish() // Closes FifthPageActivity
        }

        // Let's Start Button: Navigate to HomeActivity (Main Page)
        val startButton = findViewById<Button>(R.id.btnLetStart)
        startButton.setOnClickListener {
            val intent = Intent(this, Login::class.java) // Replace with actual home screen
            startActivity(intent)
            finish() // Closes FifthPageActivity
        }
    }
}
