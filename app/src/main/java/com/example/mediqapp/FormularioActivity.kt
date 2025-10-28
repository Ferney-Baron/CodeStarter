package com.example.mediqapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class FormularioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spinnerCurso = findViewById<Spinner>(R.id.spinnerCurso)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val email = etEmail.text.toString()
            val curso = spinnerCurso.selectedItem.toString()

            val intent = Intent(this, ConfirmacionActivity::class.java)
            intent.putExtra("NOMBRE", nombre)
            intent.putExtra("EMAIL", email)
            intent.putExtra("CURSO", curso)
            startActivity(intent)
        }
    }
}
