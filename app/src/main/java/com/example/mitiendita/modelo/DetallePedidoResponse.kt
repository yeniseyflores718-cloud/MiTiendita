package com.example.mitiendita.modelo

import kotlinx.serialization.Serializable

@Serializable
data class DetallePedidoResponse(
    val exito: Boolean,
    val mensaje: String? = null,
    val pedido: DetallePedidoData? = null
)

@Serializable
data class DetallePedidoData(
    val id_pedido: Int,
    val id_usuario: Int,
    val cliente: String,
    val telefono: String? = null,
    val estado: String,
    val tipo_entrega: String,
    val total: Double,
    val fecha_pedido: String,
    val fecha_actualizacion: String? = null,
    val motivo_cancelacion: String? = null,
    val productos: List<ProductoPedido>
)

@Serializable
data class ProductoPedido(
    val id_Producto: Int,
    val nombre_producto: String,
    val cantidad: Int,
    val precio_u: Double,
    val subtotal: Double,
    val stock_act: Int
)