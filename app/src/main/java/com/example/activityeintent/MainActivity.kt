package com.example.activityeintent

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextDato = findViewById<EditText>(R.id.editTextDato)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {

            val dato = editTextDato.text.toString()

            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("dato", dato)

            startActivity(intent)
        }
    }
}

