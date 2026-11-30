package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsDetallePedidoModelo {

    private val api = RetrofitCliente.apiService

    suspend fun obtenerDetallePedido(idPedido: Int): DetallePedidoResponse {

        val respuesta = api.obtenerDetallePedido(idPedido)

        if (respuesta.isSuccessful) {
            return respuesta.body()
                ?: throw Exception("No se recibió información del pedido")
        } else {
            throw Exception("Error al obtener el detalle del pedido")
        }
    }
}