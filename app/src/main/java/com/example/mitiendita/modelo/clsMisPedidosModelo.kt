package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsMisPedidosModelo {

    suspend fun obtenerPedidos(idUsuario: Int): PedidosResponse {

        val respuesta = RetrofitCliente.apiService.obtenerPedidos(idUsuario)

        if (!respuesta.isSuccessful) {
            throw Exception("Error al consultar los pedidos: ${respuesta.code()}")
        }

        return respuesta.body()
            ?: throw Exception("La respuesta de pedidos está vacía")
    }

    suspend fun obtenerDetallePedido(
        idPedido: Int,
        idUsuario: Int
    ): DetallePedidoData? {

        val respuesta = RetrofitCliente.apiService.obtenerDetallePedido(
            idPedido,
            idUsuario
        )

        if (!respuesta.isSuccessful) {
            throw Exception("Error al consultar el detalle del pedido: ${respuesta.code()}")
        }

        return respuesta.body()?.pedido
    }
}