package com.example.freelist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Vincular los componentes del XML con el código
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)

        btnEntrar.setOnClickListener {
            // Obtener el texto ingresado y quitar espacios
            val correo = etCorreo.text.toString().trim().lowercase()
            val password = etPassword.text.toString().trim()

            if (correo.isEmpty() || password.isEmpty()) {
                // Validar que no estén vacíos
                if (correo.isEmpty()) {
                    etCorreo.error = "Ingresa tu correo"
                }
                if (password.isEmpty()) {
                    etPassword.error = "Ingresa tu contraseña"
                }
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()

            } else if (!correo.endsWith("@uv.mx") && !correo.endsWith("@estudiantes.uv.mx")) {
                // Validar que sea correo institucional UV
                etCorreo.error = "Debe terminar en @uv.mx o @estudiantes.uv.mx"
                Toast.makeText(this, "Usa un correo válido de la UV", Toast.LENGTH_SHORT).show()

            } else {
                // Si todo es correcto, abrir el menú principal
                Toast.makeText(this, "Bienvenido a FacuFree", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}