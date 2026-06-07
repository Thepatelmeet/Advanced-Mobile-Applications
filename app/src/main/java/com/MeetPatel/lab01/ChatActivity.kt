//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: ChatActivity.kt

package com.MeetPatel.lab01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    // List that holds all messages
    private val messageList = mutableListOf<Message>()

    // Adapter to display messages in RecyclerView
    private lateinit var adapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        // Connect to XML views
        val etMessage  = findViewById<EditText>(R.id.etMessage)
        val btnSend    = findViewById<Button>(R.id.btnSend)
        val btnReceive = findViewById<Button>(R.id.btnReceive)
        val rvMessages = findViewById<RecyclerView>(R.id.rvMessages)

        // Set up the RecyclerView with the adapter
        adapter = MessageAdapter(messageList) { message ->
            // When a message is tapped, go to DetailActivity
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("message_text", message.text)
            intent.putExtra("message_type", message.type.name)
            startActivity(intent)
        }
        rvMessages.adapter = adapter
        rvMessages.layoutManager = LinearLayoutManager(this)

        // Send button — adds message to the LEFT
        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                messageList.add(Message(text, MessageType.SEND))
                adapter.notifyItemInserted(messageList.size - 1)
                rvMessages.scrollToPosition(messageList.size - 1)
                etMessage.text.clear()
            }
        }

        // Receive button — adds message to the RIGHT
        btnReceive.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                messageList.add(Message(text, MessageType.RECEIVE))
                adapter.notifyItemInserted(messageList.size - 1)
                rvMessages.scrollToPosition(messageList.size - 1)
                etMessage.text.clear()
            }
        }
    }
}