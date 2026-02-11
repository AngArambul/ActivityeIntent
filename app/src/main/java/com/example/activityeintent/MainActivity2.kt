package com.example.activityeintent

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val textView2 = findViewById<TextView>(R.id.textView2)

        val datoRecibido = intent.getStringExtra("dato")

        textView2.text = datoRecibido
    }
}

