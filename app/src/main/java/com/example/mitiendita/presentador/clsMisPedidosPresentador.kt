package com.example.mitiendita.presentador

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

                    vista.mostrarPedidos(pedidosConDetalle)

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
}