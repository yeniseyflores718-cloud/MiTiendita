package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsInicioAdminModelo {
    suspend fun obtenerInicioAdmin(idUsuario: Int): InicioAdminResponse {
        return RetrofitCliente.apiService.obtenerInicioAdmin(idUsuario)
    }
}