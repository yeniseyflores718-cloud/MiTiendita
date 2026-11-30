package com.example.mitiendita.modelo

import com.example.mitiendita.utilidades.RetrofitCliente

class clsLoginModelo {
    suspend fun autenticarUsuario(correo: String, clave: String): LoginResponse {
        val request = LoginRequest(correo = correo, contrasena = clave)
        return RetrofitCliente.apiService.iniciarSesion(request)
    }
}