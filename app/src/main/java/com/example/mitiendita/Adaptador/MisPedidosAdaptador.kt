package com.example.mitiendita.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mitiendita.R
import com.example.mitiendita.modelo.DetallePedidoData
import com.example.mitiendita.modelo.Pedido
import java.util.Locale

class MisPedidosAdaptador(
    private var listaPedidos: List<Pair<Pedido, DetallePedidoData?>>
) : RecyclerView.Adapter<MisPedidosAdaptador.PedidoViewHolder>() {

    class PedidoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNumero: TextView = itemView.findViewById(R.id.tvNumero)
        val tvEstado: TextView = itemView.findViewById(R.id.tvEstado)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tvDescripcion)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
        val tvTotal: TextView = itemView.findViewById(R.id.tvTotal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PedidoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mipedido2, parent, false)

        return PedidoViewHolder(vista)
    }

    override fun onBindViewHolder(holder: PedidoViewHolder, position: Int) {
        val (pedido, detalle) = listaPedidos[position]

        holder.tvNumero.text = "Pedido #${pedido.id_pedido.toString().padStart(4, '0')}"

        holder.tvEstado.text = pedido.estado.replaceFirstChar {
            it.uppercase()
        }

        holder.tvFecha.text = pedido.fecha_pedido

        holder.tvTotal.text = String.format(
            Locale.getDefault(),
            "$%.2f",
            pedido.total
        )

        val descripcion = detalle?.productos?.joinToString(", ") { producto ->
            if (producto.cantidad > 1) {
                "${producto.nombre_producto} (${producto.cantidad})"
            } else {
                producto.nombre_producto
            }
        }

        holder.tvDescripcion.text = descripcion
            ?.takeIf { it.isNotBlank() }
            ?: "${pedido.total_articulos} artículos"
    }

    override fun getItemCount(): Int = listaPedidos.size

    fun actualizarPedidos(nuevaLista: List<Pair<Pedido, DetallePedidoData?>>) {
        listaPedidos = nuevaLista
        notifyDataSetChanged()
    }
}