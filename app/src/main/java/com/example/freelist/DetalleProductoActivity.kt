package com.example.freelist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class DetalleProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_producto)

        val toolbar = findViewById<Toolbar>(R.id.toolbarDetalle)
        toolbar.setNavigationOnClickListener { finish() }

        findViewById<Button>(R.id.btnMeInteresa).setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }
    }
}