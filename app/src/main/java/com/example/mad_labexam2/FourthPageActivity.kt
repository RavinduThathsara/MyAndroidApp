package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FourthPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fourth_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔙 Back Button: Navigate to ThirdPageActivity
        findViewById<ImageView>(R.id.backArrow2).setOnClickListener {
            startActivity(Intent(this, ThirdPageActivity::class.java))
            finish() // Closes FourthPageActivity
        }

        // ⏭ Skip Button: Navigate to LoginActivity (Skip to Login)
        findViewById<Button>(R.id.btnSkip3).setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            finish() // Closes FourthPageActivity
        }

        // ➡️ Next Button: Navigate to FifthPageActivity
        findViewById<Button>(R.id.btnNext3).setOnClickListener {
            startActivity(Intent(this, FifthPageActivity::class.java)) // Ensure this activity exists
            finish() // Closes FourthPageActivity
        }
    }
}
