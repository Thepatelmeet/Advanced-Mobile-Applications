//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: DetailActivity.kt

package com.MeetPatel.lab01

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Get the data passed from ChatActivity
        val messageText = intent.getStringExtra("message_text") ?: ""
        val messageType = intent.getStringExtra("message_type") ?: ""

        // Display in the TextViews
        findViewById<TextView>(R.id.tvDetailMessage).text = "Message: $messageText"
        findViewById<TextView>(R.id.tvDetailType).text = "Type: $messageType"

        // Back button goes back to previous screen
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}