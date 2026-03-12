package com.example.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.DetalleActivity
import com.example.myapplication.R


class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val btnReceta = findViewById<Button>(R.id.btnReceta)

        btnReceta.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            startActivity(intent)
        }
    }
}
