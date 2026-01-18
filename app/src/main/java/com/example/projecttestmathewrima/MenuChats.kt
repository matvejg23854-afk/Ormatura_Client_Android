package com.example.projecttestmathewrima

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MenuChats : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_chats)

        val users = listOf(
            User("Шрек", "19:23", false, R.drawable.shrek),
            User("Пушкин", "18:50", true, R.drawable.pushkin),
            User("Дональд Трамп", "20:10", false, R.drawable.donald)
        )

        val container = findViewById<LinearLayout>(R.id.usersContainer)

        for (user in users) {
            val view = layoutInflater.inflate(R.layout.activity_item_user, container, false)

            view.findViewById<ImageView>(R.id.avatar).setImageResource(user.avatarRes)
            view.findViewById<TextView>(R.id.name).text = user.name
            view.findViewById<TextView>(R.id.lastSeen).text = "Был недавно..."

            // Сделать контакт кликабельным
            view.setOnClickListener {
                val intent = Intent(this, ChatActivity::class.java)
                intent.putExtra("userName", user.name)
                intent.putExtra("avatarRes", user.avatarRes)
                startActivity(intent)
            }

            container.addView(view)
        }
    }
}



