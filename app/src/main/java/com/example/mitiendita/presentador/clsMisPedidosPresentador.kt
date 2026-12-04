package com.example.mitiendita.presentador

import com.example.mitiendita.modelo.DetallePedidoData
import com.example.mitiendita.modelo.Pedido
import com.example.mitiendita.modelo.clsMisPedidosModelo
import com.example.mitiendita.vista.VistaMisPedidos
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class clsMisPedidosPresentador(
    private val vista: VistaMisPedidos
) {

    private val modelo = clsMisPedidosModelo()
    private var todosLosPedidos: List<Pair<Pedido, DetallePedidoData?>> = emptyList()
    private var filtroActual: String = "PENDIENTE"

    fun cargarPedidos(idUsuario: Int) {

        if (idUsuario <= 0) {
            vista.mostrarError("No se encontró el usuario de la sesión")
            return
        }

        CoroutineScope(Dispatchers.Main).launch {
            try {

                val respuesta = withContext(Dispatchers.IO) {
                    modelo.obtenerPedidos(idUsuario)
                }

                if (respuesta.exito) {

                    val pedidosConDetalle = withContext(Dispatchers.IO) {
                        respuesta.pedidos.map { pedido ->

                            val detalle = modelo.obtenerDetallePedido(
                                pedido.id_pedido,
                                idUsuario
                            )

                            pedido to detalle
                        }
                    }

                    todosLosPedidos = pedidosConDetalle
                    aplicarFiltroInterno()

                } else {
                    vista.mostrarError("No se pudieron cargar los pedidos")
                }

            } catch (e: Exception) {

                vista.mostrarError(
                    "Error al cargar los pedidos: ${e.localizedMessage ?: "Error desconocido"}"
                )
            }
        }
    }

    fun filtrarPedidos(estadoFiltro: String) {
        filtroActual = estadoFiltro.trim().uppercase()
        aplicarFiltroInterno()
    }

    private fun aplicarFiltroInterno() {
        val filtrados = todosLosPedidos.filter { (pedido, _) ->
            val estadoPedido = pedido.estado.trim().uppercase()
            when (filtroActual) {
                "PENDIENTE" -> estadoPedido.contains("PENDIENT")
                "LISTO" -> estadoPedido.contains("LISTO")
                "ENTREGADO" -> estadoPedido.contains("ENTREGAD")
                else -> true
            }
        }

        vista.mostrarPedidos(filtrados)
    }
}