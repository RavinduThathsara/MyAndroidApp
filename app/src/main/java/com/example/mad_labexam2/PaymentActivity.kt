package com.example.mad_labexam2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PaymentActivity : AppCompatActivity() {

    private lateinit var spinner: Spinner
    private lateinit var nameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var bankNameInput: EditText
    private lateinit var cardNumberInput: EditText
    private lateinit var expireDateInput: EditText
    private lateinit var cvvInput: EditText
    private lateinit var checkBox: CheckBox
    private lateinit var payNowBtn: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.backArrow).setOnClickListener {
            finish() // Navigates to the previous page
        }

        // 🔔 Navigate to Notifications
        findViewById<ImageView>(R.id.iconNotificationPayment).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSearchPayment).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        // ⚙️ Navigate to Settings
        findViewById<ImageView>(R.id.iconSettingPayment).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<ImageView>(R.id.homeIcon).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<ImageView>(R.id.hotelIcon).setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<ImageView>(R.id.locationIcon).setOnClickListener {
            startActivity(Intent(this, LocationActivity::class.java))
        }

        findViewById<ImageView>(R.id.carIcon).setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<ImageView>(R.id.userIcon).setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }

        // Initialize views
        spinner = findViewById(R.id.cardTypeSpinner)
        nameInput = findViewById(R.id.cardHolderName)
        emailInput = findViewById(R.id.cardHolderEmail)
        bankNameInput = findViewById(R.id.bankName)
        cardNumberInput = findViewById(R.id.cardNumber)
        expireDateInput = findViewById(R.id.expireDate)
        cvvInput = findViewById(R.id.cvv)
        checkBox = findViewById(R.id.acceptTerms)
        payNowBtn = findViewById(R.id.payNowButton)

        // Set spinner values
        val cardTypes = arrayOf("Visa", "MasterCard", "American Express")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cardTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        // Pay Now button click
        payNowBtn.setOnClickListener {
            if (validateForm()) {
                // Navigate to payment success
                val intent = Intent(this, PaymentSuccessActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun validateForm(): Boolean {
        val name = nameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val bank = bankNameInput.text.toString().trim()
        val cardNumber = cardNumberInput.text.toString().trim()
        val expiry = expireDateInput.text.toString().trim()
        val cvv = cvvInput.text.toString().trim()

        if (name.isEmpty()) {
            nameInput.error = "Enter cardholder's name"
            return false
        }

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.error = "Enter a valid email"
            return false
        }

        if (bank.isEmpty()) {
            bankNameInput.error = "Enter bank name"
            return false
        }

        if (cardNumber.length != 16 || !cardNumber.all { it.isDigit() }) {
            cardNumberInput.error = "Card number must be 16 digits"
            return false
        }

        if (!expiry.matches(Regex("\\d{2}/\\d{2}"))) {
            expireDateInput.error = "Enter expiry in MM/YY"
            return false
        }

        if (cvv.length != 3 || !cvv.all { it.isDigit() }) {
            cvvInput.error = "CVV must be 3 digits"
            return false
        }

        if (!checkBox.isChecked) {
            Toast.makeText(this, "Please accept the terms and conditions", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }
}
