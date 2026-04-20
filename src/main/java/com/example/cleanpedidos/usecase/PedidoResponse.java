package com.example.cleanpedidos.usecase;

import java.math.BigDecimal;
import java.util.List;

public record PedidoResponse(
        String pedidoId,
        String clienteNombre,
        String estado,
        List<LineaResponse> lineas,
        BigDecimal total
) {
    public record LineaResponse(String productoNombre, int cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {}
}
