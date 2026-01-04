package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find UI elements
        val usernameField = findViewById<EditText>(R.id.loginUserName)
        val passwordField = findViewById<EditText>(R.id.loginPassword)
        val loginButton = findViewById<Button>(R.id.btnloginLogin)
        val registerButton = findViewById<Button>(R.id.btnloginRegister)

        // Login button click listener
        loginButton.setOnClickListener {
            val username = usernameField.text.toString().trim()
            val password = passwordField.text.toString().trim()

            // Validate username
            if (username.length < 8) {
                usernameField.error = "Username must be at least 8 characters"
                return@setOnClickListener
            }

            // Validate password (8+ characters, must contain letters and numbers)
            if (!isValidPassword(password)) {
                passwordField.error = "Password must be at least 8 characters & contain letters & numbers"
                return@setOnClickListener
            }

            // If validation passes, navigate to HomeActivity
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Register button click listener
        registerButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    // Function to check if password is valid (8+ characters, contains letters & numbers)
    private fun isValidPassword(password: String): Boolean {
        val regex = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$"
        return password.matches(regex.toRegex())
    }
}
