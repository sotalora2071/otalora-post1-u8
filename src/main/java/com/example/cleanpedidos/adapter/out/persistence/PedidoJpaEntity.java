package com.example.cleanpedidos.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class PedidoJpaEntity {

    @Id
    private String id;

    private String clienteNombre;
    private String estado;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LineaJpaEntity> lineas = new ArrayList<>();

    public PedidoJpaEntity() {}

    public PedidoJpaEntity(String id, String clienteNombre, String estado) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.estado = estado;
    }

    public String getId() { return id; }
    public String getClienteNombre() { return clienteNombre; }
    public String getEstado() { return estado; }
    public List<LineaJpaEntity> getLineas() { return lineas; }
    public void setLineas(List<LineaJpaEntity> lineas) { this.lineas = lineas; }

    @Entity
    @Table(name = "lineas_pedido")
    public static class LineaJpaEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long lineaId;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "pedido_id")
        private PedidoJpaEntity pedido;

        private String productoNombre;
        private int cantidad;
        private BigDecimal precioUnitario;

        public LineaJpaEntity() {}

        public LineaJpaEntity(PedidoJpaEntity pedido, String productoNombre,
                               int cantidad, BigDecimal precioUnitario) {
            this.pedido = pedido;
            this.productoNombre = productoNombre;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }

        public String getProductoNombre() { return productoNombre; }
        public int getCantidad() { return cantidad; }
        public BigDecimal getPrecioUnitario() { return precioUnitario; }
    }
}
