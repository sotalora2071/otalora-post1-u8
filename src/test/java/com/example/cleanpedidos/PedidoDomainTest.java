package com.example.cleanpedidos;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PedidoDomainTest {

    @Test
    void pedido_se_crea_y_confirma_correctamente() {
        Pedido pedido = new Pedido(PedidoId.nuevo(), "Ana García");
        pedido.agregarLinea("Laptop", 1, new Dinero(new BigDecimal("1500.00")));
        pedido.confirmar();

        assertEquals("CONFIRMADO", pedido.getEstado().name());
        assertEquals(new BigDecimal("1500.00"), pedido.calcularTotal().cantidad());
    }

    @Test
    void pedido_lanza_excepcion_con_cliente_vacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pedido(PedidoId.nuevo(), ""));
    }

    @Test
    void pedido_lanza_excepcion_con_cantidad_cero() {
        Pedido pedido = new Pedido(PedidoId.nuevo(), "Carlos");
        assertThrows(IllegalArgumentException.class,
                () -> pedido.agregarLinea("Mouse", 0, new Dinero(new BigDecimal("25.00"))));
    }
}
