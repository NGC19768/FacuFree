package com.example.freelist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat

class DetalleProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_producto)

        val toolbar = findViewById<Toolbar>(R.id.toolbarDetalle)
        toolbar.setNavigationOnClickListener { finish() }

        val titulo = intent.getStringExtra("titulo") ?: "Artículo"
        val etiqueta = intent.getStringExtra("etiqueta") ?: "Disponible"
        val esDonacion = intent.getBooleanExtra("esDonacion", false)

        val tvTitulo = findViewById<TextView>(R.id.tvDetalleTitulo)
        val tvBadge = findViewById<TextView>(R.id.tvDetalleBadge)

        tvTitulo.text = titulo
        tvBadge.text = etiqueta

        val color = if (esDonacion) R.color.verde_esmeralda else R.color.azul_institucional
        tvBadge.setBackgroundColor(ContextCompat.getColor(this, color))

        findViewById<Button>(R.id.btnMeInteresa).setOnClickListener {
            val chatIntent = Intent(this, ChatActivity::class.java).apply {
                putExtra("tituloProducto", titulo)
            }
            startActivity(chatIntent)
        }
    }
}