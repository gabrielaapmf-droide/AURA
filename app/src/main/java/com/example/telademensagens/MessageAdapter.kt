package com.example.telademensagens

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(private val messages: List<Message>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_RECEIVED = 1
        private const val VIEW_TYPE_SENT = 2
        private const val VIEW_TYPE_AUDIO = 3
    }

    inner class ReceivedViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
    }

    inner class SentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
    }

    inner class AudioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDuration: TextView = view.findViewById(R.id.tvDuration)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
    }

    override fun getItemViewType(position: Int): Int {
        return when (messages[position].type) {
            MessageType.RECEIVED -> VIEW_TYPE_RECEIVED
            MessageType.SENT -> VIEW_TYPE_SENT
            MessageType.AUDIO -> VIEW_TYPE_AUDIO
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_SENT -> {
                val view = inflater.inflate(R.layout.item_message_sent, parent, false)
                SentViewHolder(view)
            }
            VIEW_TYPE_AUDIO -> {
                val view = inflater.inflate(R.layout.item_message_audio, parent, false)
                AudioViewHolder(view)
            }
            else -> {
                val view = inflater.inflate(R.layout.item_message_received, parent, false)
                ReceivedViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        when (holder) {
            is ReceivedViewHolder -> {
                holder.tvMessage.text = message.text
                holder.tvTime.text = message.time
            }
            is SentViewHolder -> {
                holder.tvMessage.text = message.text
                holder.tvTime.text = message.time
            }
            is AudioViewHolder -> {
                holder.tvDuration.text = message.duration
                holder.tvTime.text = message.time
            }
        }
    }

    override fun getItemCount(): Int = messages.size
}