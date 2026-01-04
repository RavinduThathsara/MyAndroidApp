package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ➡️ Next Button: Navigate to ThirdPageActivity
        findViewById<Button>(R.id.nextId1).setOnClickListener {
            startActivity(Intent(this, ThirdPageActivity::class.java))
            finish() // Closes current activity
        }

        // ⏭ Skip Button: Navigate to LoginActivity (Skip to Login)
        findViewById<Button>(R.id.skipId).setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            finish() // Closes current activity
        }
    }
}
