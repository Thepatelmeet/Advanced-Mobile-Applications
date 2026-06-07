//Student Name: Meet Patel
//Student ID: 041156278
//Professor name: Omar Mostafa
//Due date: 2026-05-24
//File name: Message.kt

package com.MeetPatel.lab01

// Enum to define the two possible message types
enum class MessageType {
    SEND,    // User pressed the Send button → displayed on the LEFT
    RECEIVE  // User pressed the Receive button → displayed on the RIGHT
}

// Data class to represent a single chat message
data class Message(
    val text: String,       // The message content typed by the user
    val type: MessageType   // Whether it was sent or received
)