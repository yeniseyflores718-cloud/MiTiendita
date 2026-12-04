package com.example.mitiendita.Adaptador

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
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

        pintarEstado(holder.tvEstado, pedido.estado)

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

    private fun pintarEstado(tvEstado: TextView, estadoRaw: String) {
        val textoFormateado = estadoRaw.trim().replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
        }
        val estadoUpper = estadoRaw.trim().uppercase(Locale.getDefault())

        tvEstado.text = textoFormateado
        tvEstado.setTypeface(tvEstado.typeface, Typeface.BOLD)

        val (colorTexto, colorFondo) = when {
            estadoUpper.contains("PENDIENT") -> {
                Color.parseColor("#1565C0") to Color.parseColor("#DBEAFE") // Azul
            }
            estadoUpper.contains("LISTO") -> {
                Color.parseColor("#1B5E20") to Color.parseColor("#DCFCE7") // Verde
            }
            estadoUpper.contains("ENTREGAD") -> {
                Color.parseColor("#374151") to Color.parseColor("#E5E7EB") // Gris fuerte
            }
            else -> {
                Color.parseColor("#1F2937") to Color.parseColor("#F3F4F6")
            }
        }

        val padH = (10 * tvEstado.resources.displayMetrics.density).toInt()
        val padV = (4 * tvEstado.resources.displayMetrics.density).toInt()
        tvEstado.setPadding(padH, padV, padH, padV)

        tvEstado.setTextColor(colorTexto)
        tvEstado.background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f * tvEstado.resources.displayMetrics.density
            setColor(colorFondo)
        }
    }

    override fun getItemCount(): Int = listaPedidos.size

    fun actualizarPedidos(nuevaLista: List<Pair<Pedido, DetallePedidoData?>>) {
        listaPedidos = nuevaLista
        notifyDataSetChanged()
    }
}