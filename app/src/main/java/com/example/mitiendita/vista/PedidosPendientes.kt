package com.example.mitiendita.vista

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.graphics.Color
import com.example.mitiendita.Adaptador.PedidosAdaptador
import com.example.mitiendita.R
import com.example.mitiendita.modelo.Pedido
import com.example.mitiendita.presentador.clsPedidosPresentador

class PedidosPendientes : AppCompatActivity() {

    private lateinit var rvPedidos: RecyclerView
    private lateinit var adaptador: PedidosAdaptador
    private lateinit var presentador: clsPedidosPresentador

    private lateinit var tvPendientes: TextView
    private lateinit var tvListos: TextView
    private lateinit var tvEntregados: TextView

    private lateinit var btnCerrarSesion: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pedidos_pendientes)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rvPedidos = findViewById(R.id.rvPedidos)
        tvPendientes = findViewById(R.id.tvPendientes)
        tvListos = findViewById(R.id.tvListos)
        tvEntregados = findViewById(R.id.tvEntregados)
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion)

        btnCerrarSesion.setOnClickListener {
            val intent = Intent(this, MenuEmpleado::class.java)
            startActivity(intent)
            finish()
        }

        rvPedidos.layoutManager = LinearLayoutManager(this)

        adaptador = PedidosAdaptador(emptyList()) { pedido ->

            val intent = Intent(this, DetallePedido::class.java)
            intent.putExtra("id_pedido", pedido.id_pedido)
            startActivity(intent)

        }

        rvPedidos.adapter = adaptador

        presentador = clsPedidosPresentador(this)

        tvPendientes.setOnClickListener {
            seleccionarPestana(tvPendientes)
            presentador.obtenerPedidos("pendiente")
        }

        tvListos.setOnClickListener {
            seleccionarPestana(tvListos)
            presentador.obtenerPedidos("listo")
        }

        tvEntregados.setOnClickListener {
            seleccionarPestana(tvEntregados)
            presentador.obtenerPedidos("entregado")
        }

        presentador.iniciar()
    }

    private fun seleccionarPestana(seleccionada: TextView) {

        val pestanas = listOf(
            tvPendientes,
            tvListos,
            tvEntregados
        )

        for (pestana in pestanas) {
            pestana.setBackgroundColor(Color.WHITE)
            pestana.setTextColor(Color.parseColor("#263238"))
        }

        seleccionada.setBackgroundColor(Color.parseColor("#DCEFFA"))
        seleccionada.setTextColor(Color.parseColor("#1685E5"))
    }

    fun mostrarPedidos(lista: List<Pedido>) {
        adaptador.actualizarLista(lista)
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }
}