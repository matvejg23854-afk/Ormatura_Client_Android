package com.example.projecttestmathewrima

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    private val messages = ArrayList<Message>()
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val chatName = intent.getStringExtra("userName")
        findViewById<TextView>(R.id.chatName).text = chatName
        findViewById<ImageView>(R.id.chatAvatar).setImageResource(R.drawable.ic_launcher_background)
        val avatarRes = intent.getIntExtra("avatarRes", R.drawable.ic_launcher_foreground)
        findViewById<ImageView>(R.id.chatAvatar).setImageResource(avatarRes)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val input = findViewById<EditText>(R.id.inputMsg)
        val sendBtn = findViewById<Button>(R.id.sendBtn)

        adapter = ChatAdapter(messages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        sendBtn.setOnClickListener {
            val text = input.text.toString()
            if (text.trim().isNotEmpty()) {
                // добавляем сообщение от себя
                messages.add(Message("You", text.trim()))
                adapter.notifyItemInserted(messages.size - 1)
                recyclerView.scrollToPosition(messages.size - 1)
                input.text.clear()
            }
        }
    }
}