package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

// Detect touch anywhere on the screen (firstPage)
        findViewById<View>(R.id.firstPage).setOnClickListener {
            val intent = Intent(this, SecondPageActivity::class.java) // Navigate to SecondActivity
            startActivity(intent)
            finish() // Finish MainActivity to prevent back navigation
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.firstPage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}