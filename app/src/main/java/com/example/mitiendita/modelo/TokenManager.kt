package com.example.mitiendita.modelo

import android.content.Context

class TokenManager(context: Context) {

    // SharedPreferences = una libretita privada de la app para datos chiquitos
    private val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)

    fun guardarSesion(token: String, usuario: UsuarioData) {
        prefs.edit()
            .putString("token", token)
            .putInt("id_usuario", usuario.idUsuario)
            .putString("nombre", usuario.nombreUsuario ?: usuario.usuario)
            .putString("correo", usuario.correo)
            .putString("telefono", usuario.telefono)
            .putString("rol", usuario.rol)
            .apply()
    }

    fun obtenerToken(): String? = prefs.getString("token", null)   // null = no hay sesión

    fun obtenerIdUsuario(): Int = prefs.getInt("id_usuario", 0)

    fun obtenerNombre(): String = prefs.getString("nombre", "") ?: ""
    fun obtenerRol(): String = prefs.getString("rol", "") ?: ""

    fun obtenerIdUsuario(): Int = prefs.getInt("id_usuario", -1)

    fun cerrarSesion() {
        prefs.edit().clear().apply()
    }
}