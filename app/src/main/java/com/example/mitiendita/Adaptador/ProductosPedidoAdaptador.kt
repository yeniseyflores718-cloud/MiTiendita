package com.example.mitiendita.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mitiendita.R
import com.example.mitiendita.modelo.ProductoPedido

class ProductosPedidoAdaptador(
    private val listaProductos: List<ProductoPedido>
) : RecyclerView.Adapter<ProductosPedidoAdaptador.ProductoViewHolder>() {

    class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtCantidad: TextView = itemView.findViewById(R.id.txtCantidad)
        val txtNombreProducto: TextView = itemView.findViewById(R.id.txtNombreProducto)
        val txtExistencia: TextView = itemView.findViewById(R.id.txtExistencia)
        val txtSubtotal: TextView = itemView.findViewById(R.id.txtSubtotal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto_pedido, parent, false)

        return ProductoViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = listaProductos[position]

        holder.txtCantidad.text = "${producto.cantidad}x"
        holder.txtNombreProducto.text = producto.nombre_producto
        holder.txtExistencia.text = "Existencia: ${producto.stock_act}"
        holder.txtSubtotal.text = "$${String.format("%.2f", producto.subtotal)}"
    }

    override fun getItemCount(): Int {
        return listaProductos.size
    }
}