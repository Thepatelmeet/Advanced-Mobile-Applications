//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: WelcomeActivity.kt

package com.MeetPatel.lab01

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Connect Kotlin variables to XML views
        val tvWelcome   = findViewById<TextView>(R.id.tvWelcome)
        val btnEmail    = findViewById<Button>(R.id.btnEmail)
        val btnMaps     = findViewById<Button>(R.id.btnMaps)
        val btnGoToChat = findViewById<Button>(R.id.btnGoToChat)

        // Retrieve username from singleton Repository and display it
        val username = UserRepository.username
        tvWelcome.text = "Welcome back, $username"

        // Email Intent — opens email app
        btnEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
            }
            startActivity(Intent.createChooser(emailIntent, "Send Email"))
        }

        // Maps Intent — opens Google Maps
        btnMaps.setOnClickListener {
            val mapsIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=Ottawa")
            )
            startActivity(mapsIntent)
        }

        // Navigate to ChatActivity for Lab 2
        btnGoToChat.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }
    }
}