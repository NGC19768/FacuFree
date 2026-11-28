package com.example.freelist

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Producto(val titulo: String, val etiqueta: String, val esDonacion: Boolean, val lugar: String)

class InicioFragment : Fragment(R.layout.fragment_inicio) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listaProductos = listOf(
            Producto("Bata de Laboratorio", "Donación", true, "📍 FCI"),
            Producto("Calculadora científica", "Venta - $120", false, "📍 Biblioteca"),
            Producto("Libro de Cálculo", "Venta - $150", false, "📍 Biblioteca"),
            Producto("Kit de Dibujo", "Donación", true, "📍 Edificio B")
        )

        val rv = view.findViewById<RecyclerView>(R.id.rvProductos)
        rv.layoutManager = GridLayoutManager(requireContext(), 2)
        rv.adapter = ProductoAdapter(listaProductos) {
            startActivity(Intent(requireContext(), DetalleProductoActivity::class.java))
        }
    }
}

class ProductoAdapter(
    private val items: List<Producto>,
    private val onClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val badge: TextView = v.findViewById(R.id.tvBadgeTipo)
        val titulo: TextView = v.findViewById(R.id.tvTituloProducto)
        val lugar: TextView = v.findViewById(R.id.tvUbicacion)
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