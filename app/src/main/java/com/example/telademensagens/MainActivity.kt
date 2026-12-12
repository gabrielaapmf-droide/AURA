package com.example.telademensagens

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerMessages)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val mensagens = listOf(
            Message(text = "Como funciona?", time = "10:24", type = MessageType.RECEIVED),
            Message(
                text = "Basta informar o comando de áudio ou mensagem por voz que o aplicativo escreve ou envia um áudio para você",
                time = "10:25",
                type = MessageType.SENT
            ),
            Message(text = "Gostei da praticidade!", time = "10:26", type = MessageType.RECEIVED),
            Message(time = "10:26", type = MessageType.AUDIO, duration = "0:02 / 0:02"),
            Message(text = "Digite uma mensagem...", time = "10:27", type = MessageType.RECEIVED)
        )
        recyclerView.adapter = MessageAdapter(mensagens)
    }}
