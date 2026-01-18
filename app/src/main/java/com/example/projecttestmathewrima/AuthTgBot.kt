package com.example.projecttestmathewrima

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
class AuthTgBot: AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth_tg_bot)


        val buttonGoAuthTGBOT = findViewById<Button>(R.id.tgbotauth)
        buttonGoAuthTGBOT.setOnClickListener {
            // Переход на AuthActivity
            val intent = Intent(this, MenuChats::class.java)
            startActivity(intent)
        }



    }
}
