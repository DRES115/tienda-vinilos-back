package com.Tienda.TiendaVinilos.model;

public enum EstadoPedido {
    PENDIENTE,     // carrito
    PAGADO,        // pago aprobado
    ENVIADO,       // admin envía
    ENTREGADO,     // final
    CANCELADO
}
