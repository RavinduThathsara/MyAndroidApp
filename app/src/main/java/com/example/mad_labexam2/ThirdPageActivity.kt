package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ThirdPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_third_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔙 Back Arrow: Navigate to SecondPageActivity
        findViewById<ImageView>(R.id.backArrow1).setOnClickListener {
            startActivity(Intent(this, SecondPageActivity::class.java))
            finish() // Closes current activity
        }

        // ➡️ Next Button: Navigate to FourthPageActivity (Next Page)
        findViewById<Button>(R.id.btnNext2).setOnClickListener {
            startActivity(Intent(this, FourthPageActivity::class.java)) // Replace with actual next page
            finish() // Closes current activity
        }

        // ⏭ Skip Button: Navigate to LoginActivity (Skip to Login)
        findViewById<Button>(R.id.btnSkip2).setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            finish() // Closes current activity
        }
    }
}
