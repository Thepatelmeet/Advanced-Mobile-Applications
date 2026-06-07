//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: MessageAdapter.kt

package com.MeetPatel.lab01

import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(
    private val messages: List<Message>,
    private val onMessageClick: (Message) -> Unit
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    inner class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val container: LinearLayout = view.findViewById(R.id.messageContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.tvMessage.text = message.text

        if (message.type == MessageType.SEND) {
            // SEND → Left side, green background
            holder.container.gravity = Gravity.START
            holder.tvMessage.setBackgroundColor(Color.parseColor("#DCF8C6"))
        } else {
            // RECEIVE → Right side, gray background
            holder.container.gravity = Gravity.END
            holder.tvMessage.setBackgroundColor(Color.parseColor("#E0E0E0"))
        }

        // Click listener to open detail page
        holder.itemView.setOnClickListener {
            onMessageClick(message)
        }
    }

    override fun getItemCount() = messages.size
}