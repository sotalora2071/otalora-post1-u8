package com.example.cleanpedidos.usecase.impl;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.ConsultarPedidoUseCase;
import com.example.cleanpedidos.usecase.PedidoResponse;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import java.util.List;
import java.util.stream.Collectors;

public class ConsultarPedidoService implements ConsultarPedidoUseCase {

    private final PedidoRepositoryPort repo;

    public ConsultarPedidoService(PedidoRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public PedidoResponse buscarPorId(PedidoId id) {
        Pedido pedido = repo.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
        return toResponse(pedido);
    }

    @Override
    public List<PedidoResponse> listarTodos() {
        return repo.buscarTodos().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private PedidoResponse toResponse(Pedido p) {
        List<PedidoResponse.LineaResponse> lineas = p.getLineas().stream()
                .map(l -> new PedidoResponse.LineaResponse(
                        l.productoNombre(),
                        l.cantidad(),
                        l.precioUnitario().cantidad(),
                        l.subtotal().cantidad()
                )).collect(Collectors.toList());

        return new PedidoResponse(
                p.getId().toString(),
                p.getClienteNombre(),
                p.getEstado().name(),
                lineas,
                p.calcularTotal().cantidad()
        );
    }
}
