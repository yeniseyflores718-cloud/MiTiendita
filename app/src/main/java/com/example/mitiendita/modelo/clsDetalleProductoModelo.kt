package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsDetalleProductoModelo {

    private val api = RetrofitCliente.apiService

    suspend fun obtenerProducto(idProducto: Int): ProductosResponse {
        return api.obtenerProducto(idProducto)
    }
}