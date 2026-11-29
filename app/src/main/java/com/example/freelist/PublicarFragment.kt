package com.example.freelist

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.materialswitch.MaterialSwitch

class PublicarFragment : Fragment(R.layout.fragment_publicar) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etTitulo = view.findViewById<EditText>(R.id.etTituloPub)
        val switchDonar = view.findViewById<MaterialSwitch>(R.id.switchTipoPublicacion)
        val etPrecio = view.findViewById<EditText>(R.id.etPrecioPub)
        val etDescripcion = view.findViewById<EditText>(R.id.etDescripcionPub)
        val spCategoria = view.findViewById<Spinner>(R.id.spCategoriaPub)
        val spPunto = view.findViewById<Spinner>(R.id.spPuntoEncuentro)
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
            val titulo = etTitulo.text.toString().trim()
            val precioTexto = etPrecio.text.toString().trim()
            val descripcion = etDescripcion.text.toString().trim()
            val esDonacion = switchDonar.isChecked
            val lugarSeleccionado = spPunto.selectedItem?.toString()
                ?.replace("Punto de encuentro: ", "") ?: "Facultad"

            val categoriaSeleccionada = when (spCategoria.selectedItemPosition) {
                1 -> "Libros"
                2 -> "Electrónica"
                else -> "General"
            }

            if (titulo.isEmpty()) {
                etTitulo.error = "Ingresa el título del artículo"
                return@setOnClickListener
            }
            if (!esDonacion && precioTexto.isEmpty()) {
                etPrecio.error = "Ingresa un precio o activa Donación"
                return@setOnClickListener
            }

            val etiqueta = if (esDonacion) "Donación" else "Venta - $$precioTexto"
            val nuevoProducto = Producto(
                titulo = titulo,
                etiqueta = etiqueta,
                esDonacion = esDonacion,
                lugar = "📍 $lugarSeleccionado",
                categoria = categoriaSeleccionada,
                descripcion = descripcion.ifEmpty { "Disponible para entrega en $lugarSeleccionado" }
            )

            DatosApp.listaProductos.add(0, nuevoProducto)
            Toast.makeText(requireContext(), "¡Artículo publicado en FacuFree!", Toast.LENGTH_SHORT).show()

            requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)?.selectedItemId = R.id.nav_inicio
        }
    }
}