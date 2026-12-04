package com.example.mitiendita.vista

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mitiendita.Adaptador.MisPedidosAdaptador
import com.example.mitiendita.R
import com.example.mitiendita.modelo.DetallePedidoData
import com.example.mitiendita.modelo.Pedido
import com.example.mitiendita.presentador.clsMisPedidosPresentador
import com.example.mitiendita.utilidades.RetrofitCliente
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class VistaMisPedidos : AppCompatActivity() {

    private lateinit var rvPedidos: RecyclerView
    private lateinit var bottomNavCliente: BottomNavigationView
    private lateinit var btnPendientes: MaterialButton
    private lateinit var btnListos: MaterialButton
    private lateinit var btnEntregados: MaterialButton

    private lateinit var presentador: clsMisPedidosPresentador
    private lateinit var adaptador: MisPedidosAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_vista_mis_pedidos)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        rvPedidos = findViewById(R.id.rvPedidos)
        bottomNavCliente = findViewById(R.id.bottomNavCliente)
        btnPendientes = findViewById(R.id.btnPendientes)
        btnListos = findViewById(R.id.btnListos)
        btnEntregados = findViewById(R.id.btnEntregados)

        rvPedidos.layoutManager = LinearLayoutManager(this)

        adaptador = MisPedidosAdaptador(emptyList())
        rvPedidos.adapter = adaptador

        presentador = clsMisPedidosPresentador(this)

        configurarNavegacion()
        configurarFiltros()

        val idUsuario = RetrofitCliente.tokenManager.obtenerIdUsuario()
        presentador.cargarPedidos(idUsuario)
    }

    fun mostrarPedidos(lista: List<Pair<Pedido, DetallePedidoData?>>) {
        adaptador.actualizarPedidos(lista)
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }

    private fun configurarFiltros() {
        val todosLosBotones = listOf(btnPendientes, btnListos, btnEntregados)

        // Deja "Pendientes" marcado por defecto al entrar
        marcarFiltroActivo(btnPendientes, todosLosBotones)

        btnPendientes.setOnClickListener {
            marcarFiltroActivo(btnPendientes, todosLosBotones)
            presentador.filtrarPedidos("PENDIENTE")
        }

        btnListos.setOnClickListener {
            marcarFiltroActivo(btnListos, todosLosBotones)
            presentador.filtrarPedidos("LISTO")
        }

        btnEntregados.setOnClickListener {
            marcarFiltroActivo(btnEntregados, todosLosBotones)
            presentador.filtrarPedidos("ENTREGADO")
        }
    }

    private fun marcarFiltroActivo(activo: MaterialButton, todosLosBotones: List<MaterialButton>) {
        val bordeAncho = (1 * resources.displayMetrics.density).toInt()

        for (boton in todosLosBotones) {
            if (boton == activo) {
                boton.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E3F2FD"))
                boton.setTextColor(Color.parseColor("#1976D2"))
                boton.strokeWidth = 0
            } else {
                boton.backgroundTintList = ColorStateList.valueOf(Color.WHITE)
                boton.setTextColor(Color.parseColor("#333333"))
                boton.strokeColor = ColorStateList.valueOf(Color.parseColor("#E0E0E0"))
                boton.strokeWidth = bordeAncho
            }
        }
    }

    private fun configurarNavegacion() {
        bottomNavCliente.selectedItemId = R.id.nav_pedidos

        bottomNavCliente.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_catalogo -> {
                    abrir(Busqueda_de_producto::class.java)
                    true
                }

                R.id.nav_carrito -> {
                    abrir(carrito::class.java)
                    true
                }

                R.id.nav_pedidos -> true

                R.id.nav_cuenta -> {
                    abrir(CuentaCliente::class.java)
                    true
                }

                else -> false
            }
        }
    }

    private fun abrir(destino: Class<*>) {
        startActivity(Intent(this, destino))
        overridePendingTransition(0, 0)
        finish()
    }
}