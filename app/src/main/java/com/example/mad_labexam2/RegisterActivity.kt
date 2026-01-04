package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get references to UI elements
        val fullName = findViewById<EditText>(R.id.registerFullName)
        val username = findViewById<EditText>(R.id.registerUserName)
        val email = findViewById<EditText>(R.id.registerEmail)
        val password = findViewById<EditText>(R.id.registerPassword)
        val registerButton = findViewById<Button>(R.id.btnregisterRegister)
        val loginText = findViewById<TextView>(R.id.textregisterLogin)

        // Handle Register button click
        registerButton.setOnClickListener {
            val fullNameText = fullName.text.toString().trim()
            val usernameText = username.text.toString().trim()
            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString().trim()

            // Validate form inputs
            if (validateForm(fullNameText, usernameText, emailText, passwordText)) {
                // If valid, navigate to LoginActivity
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, Login::class.java)
                startActivity(intent)
                finish() // Close current activity
            }
        }

        // Handle "Already have an account? Log in" click
        loginText.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish() // Close current activity
        }
    }

    // Function to validate the form
    private fun validateForm(fullName: String, username: String, email: String, password: String): Boolean {
        // Validate Full Name (only letters)
        if (fullName.isEmpty() || !fullName.matches(Regex("^[a-zA-Z\\s]+\$"))) {
            showToast("Full Name must contain only letters")
            return false
        }

        // Validate Username (8 characters or more)
        if (username.isEmpty() || username.length < 8) {
            showToast("Username must be at least 8 characters long")
            return false
        }

        // Validate Email format
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToast("Enter a valid email address")
            return false
        }

        // Validate Password (at least 8 characters, contains letters & numbers)
        if (password.isEmpty() || password.length < 8 || !password.matches(Regex("^(?=.*[a-zA-Z])(?=.*[0-9]).{8,}$"))) {
            showToast("Password must be at least 8 characters long and contain letters & numbers")
            return false
        }

        return true
    }

    // Helper function to show Toast messages
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
