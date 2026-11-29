package com.example.mitiendita.vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mitiendita.R
import com.example.mitiendita.modelo.DetallePedidoData
import com.example.mitiendita.presentador.clsDetallePedidoPresentador

class DetallePedido : AppCompatActivity() {

    private lateinit var txtNumeroPedido: TextView
    private lateinit var txtFechaPedido: TextView
    private lateinit var txtEstadoPedido: TextView
    private lateinit var txtCliente: TextView
    private lateinit var txtTelefono: TextView
    private lateinit var txtEntrega: TextView
    private lateinit var txtPago: TextView
    private lateinit var txtTotalPedido: TextView

    private lateinit var rvProductosPedido: RecyclerView
    private lateinit var btnRegresar: TextView
    private lateinit var btnMarcarListo: Button
    private lateinit var btnCancelarPedido: TextView

    private lateinit var presentador: clsDetallePedidoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_pedido)

        txtNumeroPedido = findViewById(R.id.txtNumeroPedido)
        txtFechaPedido = findViewById(R.id.txtFechaPedido)
        txtEstadoPedido = findViewById(R.id.txtEstadoPedido)
        txtCliente = findViewById(R.id.txtCliente)
        txtTelefono = findViewById(R.id.txtTelefono)
        txtEntrega = findViewById(R.id.txtEntrega)
        txtPago = findViewById(R.id.txtPago)
        txtTotalPedido = findViewById(R.id.txtTotalPedido)

        rvProductosPedido = findViewById(R.id.rvProductosPedido)
        btnRegresar = findViewById(R.id.btnRegresar)
        btnMarcarListo = findViewById(R.id.btnMarcarListo)
        btnCancelarPedido = findViewById(R.id.btnCancelarPedido)

        rvProductosPedido.layoutManager = LinearLayoutManager(this)

        btnRegresar.setOnClickListener {
            finish()
        }

        presentador = clsDetallePedidoPresentador(this)

        val idPedido = intent.getIntExtra("id_pedido", 0)

        if (idPedido > 0) {
            presentador.obtenerDetallePedido(idPedido)
        } else {
            mostrarError("No se recibió el número del pedido")
        }
    }

    fun mostrarDetallePedido(pedido: DetallePedidoData) {
        txtNumeroPedido.text = "Pedido #${pedido.id_pedido}"
        txtFechaPedido.text = pedido.fecha_pedido
        txtEstadoPedido.text = pedido.estado.replaceFirstChar { it.uppercase() }
        txtCliente.text = pedido.cliente
        txtTelefono.text = pedido.telefono ?: "No disponible"
        txtEntrega.text = pedido.tipo_entrega
        txtPago.text = "No especificado"
        txtTotalPedido.text = "$${String.format("%.2f", pedido.total)}"

        val adaptador = com.example.mitiendita.Adaptador.ProductosPedidoAdaptador(
            pedido.productos
        )

        rvProductosPedido.adapter = adaptador
    }

    fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }
}