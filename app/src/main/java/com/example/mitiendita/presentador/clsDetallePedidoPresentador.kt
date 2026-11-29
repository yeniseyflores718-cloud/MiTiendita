package com.example.mitiendita.presentador

import androidx.lifecycle.lifecycleScope
import com.example.mitiendita.modelo.clsDetallePedidoModelo
import com.example.mitiendita.vista.DetallePedido
import kotlinx.coroutines.launch

class clsDetallePedidoPresentador(val vista: DetallePedido) {

    private val modelo = clsDetallePedidoModelo()

    fun obtenerDetallePedido(idPedido: Int) {
        vista.lifecycleScope.launch {
            try {
                val respuesta = modelo.obtenerDetallePedido(idPedido)

                if (respuesta.exito && respuesta.pedido != null) {
                    vista.mostrarDetallePedido(respuesta.pedido)
                } else {
                    vista.mostrarError(
                        respuesta.mensaje ?: "No se pudo obtener el detalle del pedido"
                    )
                }

            } catch (e: Exception) {
                vista.mostrarError(
                    "Error al cargar el pedido: " + e.localizedMessage
                )
            }
        }
    }
}