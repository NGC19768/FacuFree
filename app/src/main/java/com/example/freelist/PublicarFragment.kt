package com.example.freelist

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.materialswitch.MaterialSwitch

class PublicarFragment : Fragment(R.layout.fragment_publicar) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val switchDonar = view.findViewById<MaterialSwitch>(R.id.switchTipoPublicacion)
        val etPrecio = view.findViewById<EditText>(R.id.etPrecioPub)
        val btnPublicar = view.findViewById<Button>(R.id.btnPublicar)

        switchDonar.setOnCheckedChangeListener { _, isDonacion ->
            if (isDonacion) {
                etPrecio.setText("0")
                etPrecio.isEnabled = false
            } else {
                etPrecio.setText("")
                etPrecio.isEnabled = true
            }
        }

        btnPublicar.setOnClickListener {
            Toast.makeText(requireContext(), "Artículo publicado en free(List)", Toast.LENGTH_SHORT).show()
        }
    }
}