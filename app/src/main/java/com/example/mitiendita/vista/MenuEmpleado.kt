package com.example.mitiendita.vista

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import com.example.mitiendita.R

class MenuEmpleado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_empleado)
        val cardPedidos = findViewById<LinearLayout>(R.id.cardPedidos)
        val cardInventario = findViewById<LinearLayout>(R.id.cardInventario)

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
