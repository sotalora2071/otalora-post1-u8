package com.example.cleanpedidos.adapter.in.web.dto;

import java.math.BigDecimal;
import java.util.List;

public record CrearPedidoRequest(
        String clienteNombre,
        List<LineaDto> lineas
) {
    public record LineaDto(String productoNombre, int cantidad, BigDecimal precioUnitario) {}
}
