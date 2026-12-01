package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsPedidosModelo {

    private val api = RetrofitCliente.apiService

    suspend fun obtenerPedidos(estado: String?): PedidosResponse {
        val respuesta = api.obtenerPedidos(estado = estado)

        if (respuesta.isSuccessful) {
            return respuesta.body()!!
        } else {
            throw Exception("Error al obtener los pedidos")
        }
    }
}