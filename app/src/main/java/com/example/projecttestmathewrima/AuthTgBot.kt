package com.example.projecttestmathewrima

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
import android.util.Log
import android.widget.EditText
import getServerStatus

class AuthTgBot: AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth_tg_bot)


        val buttonGoAuthTGBOT = findViewById<Button>(R.id.tgbotauth)
        val editName = findViewById<EditText>(R.id.editTextTextLogin)
        val editPassword = findViewById<EditText>(R.id.editTextTextPasswordUser)
        buttonGoAuthTGBOT.setOnClickListener {
            // Переход на AuthActivity

            val userName = editName.text.toString()
            val userPassword = editPassword.text.toString()

            val status = getServerStatus()

            if (status["Code"]=="200" && status["Message"]=="Server is running"){
                Log.d("AuthTgBot","hi = $200")

            }
//            else{
//
//            }
//







        }



    }
}
