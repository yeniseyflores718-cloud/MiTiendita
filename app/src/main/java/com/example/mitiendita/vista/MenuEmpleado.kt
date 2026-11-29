package com.example.mitiendita.vista

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import com.example.mitiendita.R
import com.example.mitiendita.modelo.RetrofitCliente

class MenuEmpleado : AppCompatActivity() {

    private lateinit var btnCerrarSesion: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_empleado)
        val cardPedidos = findViewById<LinearLayout>(R.id.cardPedidos)
        val cardInventario = findViewById<LinearLayout>(R.id.cardInventario)

        btnCerrarSesion = findViewById(R.id.btnCerrarSesion)

        btnCerrarSesion.setOnClickListener {
            RetrofitCliente.tokenManager.cerrarSesion()

            val intent = Intent(this, Busqueda_de_producto::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        cardPedidos.setOnClickListener {
            val intent = Intent(this, PedidosPendientes::class.java)
            startActivity(intent)
        }

        cardInventario.setOnClickListener {
            val intent = Intent(this, inventario::class.java)
            startActivity(intent)
        }


    }
}
