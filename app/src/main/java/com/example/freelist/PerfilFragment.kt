package com.example.freelist

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class PerfilFragment : Fragment(R.layout.fragment_perfil) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rbCalificacion = view.findViewById<RatingBar>(R.id.rbCalificacionApp)
        val btnCorreo = view.findViewById<Button>(R.id.btnContactarCorreo)
        val btnSugerencias = view.findViewById<Button>(R.id.btnSugerencias)

        rbCalificacion.setOnRatingBarChangeListener { _, rating, fromUser ->
            if (fromUser) {
                Toast.makeText(
                    requireContext(),
                    "¡Gracias por calificar free(List) con ${rating.toInt()} estrellas!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnCorreo.setOnClickListener {
            val estrellas = rbCalificacion.rating.toInt()
            val textoCalificacion = if (estrellas > 0) "Calificación de la app: $estrellas/5 estrellas\n\n" else ""

            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:soporte@freelist.edu.mx")
                putExtra(Intent.EXTRA_SUBJECT, "Soporte / Consulta - App free(List)")
                putExtra(Intent.EXTRA_TEXT, "${textoCalificacion}Escribe aquí tu consulta o reporte:")
            }
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Correo: soporte@freelist.edu.mx", Toast.LENGTH_LONG).show()
            }
        }

        btnSugerencias.setOnClickListener {
            mostrarDialogoSugerencias()
        }
    }

    private fun mostrarDialogoSugerencias() {
        val input = EditText(requireContext()).apply {
            hint = "Escribe aquí tu sugerencia o reporte de la facultad..."
            minLines = 3
            setPadding(40, 30, 40, 30)
        }

        val contenedor = LinearLayout(requireContext()).apply {
            setPadding(32, 16, 32, 0)
            addView(input)
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Buzón free(List)")
            .setMessage("Cuéntanos qué podemos mejorar o si hubo algún problema en un punto de entrega.")
            .setView(contenedor)
            .setPositiveButton("Enviar") { _, _ ->
                val texto = input.text.toString().trim()
                if (texto.isNotEmpty()) {
                    Toast.makeText(requireContext(), "¡Gracias! Tu mensaje fue enviado a free(List)", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "El mensaje está vacío", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}