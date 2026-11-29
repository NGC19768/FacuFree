package com.example.freelist

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.ChipGroup

data class Producto(
    val titulo: String,
    val etiqueta: String,
    val esDonacion: Boolean,
    val lugar: String,
    val categoria: String = "General",
    val descripcion: String = "En buen estado, entrega dentro de la facultad."
)

object DatosApp {
    val listaProductos = mutableListOf(
        Producto("Bata de Laboratorio", "Donación", true, "📍 FCI", "General", "Bata blanca talla M, limpia y sin detalles."),
        Producto("Calculadora científica", "Venta - $120", false, "📍 Biblioteca", "Electrónica", "Casio fx-82MS funcionando al 100%."),
        Producto("Libro de Cálculo", "Venta - $150", false, "📍 Biblioteca", "Libros", "Cálculo de una variable, sin rayones."),
        Producto("Kit de Dibujo", "Donación", true, "📍 Edificio B", "Libros", "Escuadras, compás y lápices de dibujo técnico."),
        Producto("Protoboard y Jumpers", "Venta - $85", false, "📍 FIEE", "Electrónica", "Protoboard de 830 puntos con cables dupont.")
    )
}

class InicioFragment : Fragment(R.layout.fragment_inicio) {

    private lateinit var adapter: ProductoAdapter
    private var filtroActual = "Todo"
    private var textoBusqueda = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById<RecyclerView>(R.id.rvProductos)
        val etBuscar = view.findViewById<EditText>(R.id.etBuscar)
        val chipGroup = view.findViewById<ChipGroup>(R.id.chipGroupFiltros)

        rv.layoutManager = GridLayoutManager(requireContext(), 2)
        adapter = ProductoAdapter(DatosApp.listaProductos) { producto ->
            val intent = Intent(requireContext(), DetalleProductoActivity::class.java).apply {
                putExtra("titulo", producto.titulo)
                putExtra("etiqueta", producto.etiqueta)
                putExtra("esDonacion", producto.esDonacion)
                putExtra("lugar", producto.lugar)
                putExtra("descripcion", producto.descripcion)
            }
            startActivity(intent)
        }
        rv.adapter = adapter

        chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            filtroActual = when (checkedIds.firstOrNull()) {
                R.id.chipDonaciones -> "Donaciones"
                R.id.chipVentas -> "Ventas"
                R.id.chipLibros -> "Libros"
                R.id.chipElectronica -> "Electrónica"
                else -> "Todo"
            }
            aplicarFiltros()
        }

        etBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                textoBusqueda = s.toString().trim().lowercase()
                aplicarFiltros()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onResume() {
        super.onResume()
        aplicarFiltros()
    }

    private fun aplicarFiltros() {
        val filtrados = DatosApp.listaProductos.filter { p ->
            val cumpleChip = when (filtroActual) {
                "Donaciones" -> p.esDonacion
                "Ventas" -> !p.esDonacion
                "Libros" -> p.categoria == "Libros" || p.titulo.contains("libro", ignoreCase = true)
                "Electrónica" -> p.categoria == "Electrónica" || p.titulo.contains("calculadora", ignoreCase = true)
                else -> true
            }
            val cumpleTexto = textoBusqueda.isEmpty() || p.titulo.lowercase().contains(textoBusqueda)
            cumpleChip && cumpleTexto
        }
        adapter.actualizarLista(filtrados)
    }
}

class ProductoAdapter(
    private var items: List<Producto>,
    private val onClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val badge: TextView = v.findViewById(R.id.tvBadgeTipo)
        val titulo: TextView = v.findViewById(R.id.tvTituloProducto)
        val lugar: TextView = v.findViewById(R.id.tvUbicacion)
    }

    fun actualizarLista(nuevaLista: List<Producto>) {
        items = nuevaLista
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_producto, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.titulo.text = item.titulo
        holder.badge.text = item.etiqueta
        holder.lugar.text = item.lugar

        val color = if (item.esDonacion) R.color.verde_esmeralda else R.color.azul_institucional
        holder.badge.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, color))

        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}