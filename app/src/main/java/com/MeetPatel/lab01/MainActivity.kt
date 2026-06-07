//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: MainActivity.kt

package com.MeetPatel.lab01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect Kotlin variables to the XML views by their ID
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin   = findViewById<Button>(R.id.btnLogin)

        // Set up the Login button click listener
        btnLogin.setOnClickListener {

            // Read what the user typed
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Validate — don't allow empty fields
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter username and password",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener   // stop here, don't navigate
            }

            // Save username into the singleton Repository
            UserRepository.username = username

            // Navigate to WelcomeActivity
            val intent = Intent(this, WelcomeActivity::class.java)
            startActivity(intent)
        }
    }
}