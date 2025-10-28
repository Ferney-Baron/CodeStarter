package com.example.mediqapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        val tvConfirmacion = findViewById<TextView>(R.id.tvConfirmacion)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val nombre = intent.getStringExtra("NOMBRE")
        val email = intent.getStringExtra("EMAIL")
        val curso = intent.getStringExtra("CURSO")

        tvConfirmacion.text = "¡Inscripción exitosa!\n\nNombre: $nombre\nEmail: $email\nCurso: $curso"

        btnVolver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}