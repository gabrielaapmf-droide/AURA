package com.example.telademensagens

enum class MessageType {
    RECEIVED, SENT, AUDIO
}

data class Message(
    val text: String = "",
    val time: String,
    val type: MessageType,
    val duration: String = ""
)