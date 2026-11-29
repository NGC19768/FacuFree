package com.example.freelist

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class ChatActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val toolbar = findViewById<Toolbar>(R.id.toolbarChat)
        toolbar.setNavigationOnClickListener { finish() }

        val tituloProducto = intent.getStringExtra("tituloProducto")
        toolbar.title = if (!tituloProducto.isNullOrEmpty()) {
            "$tituloProducto - Vendedor UV"
        } else {
            "Mensajes - FacuFree"
        }

        val etMensaje = findViewById<EditText>(R.id.etMensaje)
        val tvEnviado = findViewById<TextView>(R.id.tvMensajeEnviado)
        val btnEnviar = findViewById<ImageButton>(R.id.btnEnviar)
        val btnEntregado = findViewById<Button>(R.id.btnEntregado)

        findViewById<Button>(R.id.btnRapido1).setOnClickListener {
            etMensaje.setText("¿Sigue disponible?")
        }

        findViewById<Button>(R.id.btnRapido2).setOnClickListener {
            etMensaje.setText("¿Dónde entregas dentro de la facultad?")
        }

        btnEnviar.setOnClickListener {
            val texto = etMensaje.text.toString()
            if (texto.isNotBlank()) {
                tvEnviado.text = texto
                etMensaje.text.clear()
            }
        }

        btnEntregado.setOnClickListener {
            Toast.makeText(this, "Intercambio marcado como completado", Toast.LENGTH_SHORT).show()
        }
    }
}