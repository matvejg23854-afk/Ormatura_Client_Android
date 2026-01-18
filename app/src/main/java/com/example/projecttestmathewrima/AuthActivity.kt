package com.example.projecttestmathewrima

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
class AuthActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.auth)


        val buttonGoAuthTGBOT = findViewById<Button>(R.id.auth_tgbot)
        buttonGoAuthTGBOT.setOnClickListener {
            // Переход на AuthActivity
            val intent = Intent(this, AuthTgBot::class.java)
            startActivity(intent)
        }
    }
}
