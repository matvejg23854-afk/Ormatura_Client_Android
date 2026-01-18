package com.example.projecttestmathewrima

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val buttonGoAuth = findViewById<Button>(R.id.buttontoauth)
        buttonGoAuth.setOnClickListener {
            // Переход на AuthActivity
            val intent = Intent(this, AuthActivity::class.java)
            startActivity(intent)
        }
    }
}