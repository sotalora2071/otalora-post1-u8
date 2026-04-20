# otalora-post1-u8 — Sistema de Pedidos con Clean Architecture

**Asignatura:** Patrones de Diseño de Software  
**Unidad:** 8 — Patrones Arquitectónicos II  
**Actividad:** Post-Contenido 1

---

## Objetivo

Implementar un módulo de gestión de pedidos aplicando **Clean Architecture** con sus cuatro círculos concéntricos:

| Círculo | Paquete | Contenido |
|---|---|---|
| Entities | `domain/` | Value Objects (`PedidoId`, `Dinero`, `LineaPedido`) y Aggregate Root (`Pedido`) |
| Use Cases | `usecase/` | Interfaces de casos de uso + puertos (`PedidoRepositoryPort`) |
| Interface Adapters | `adapter/` | `PedidoController`, `PedidoRepositoryAdapter` |
| Frameworks & Drivers | `config/`, `resources/` | Spring Boot, JPA, H2 |

---

## Diagrama de Círculos

```
┌─────────────────────────────────────────────┐
│  Frameworks & Drivers (Spring Boot + JPA)   │
│  ┌───────────────────────────────────────┐  │
│  │     Interface Adapters                │  │
│  │  ┌─────────────────────────────────┐  │  │
│  │  │        Use Cases                │  │  │
│  │  │  ┌───────────────────────────┐  │  │  │
│  │  │  │       Entities            │  │  │  │
│  │  │  │  Pedido, PedidoId,        │  │  │  │
│  │  │  │  Dinero, LineaPedido      │  │  │  │
│  │  │  └───────────────────────────┘  │  │  │
│  │  │  CrearPedidoUseCase             │  │  │
│  │  │  ConsultarPedidoUseCase         │  │  │
│  │  │  PedidoRepositoryPort           │  │  │
│  │  └─────────────────────────────────┘  │  │
│  │  PedidoController                     │  │
│  │  PedidoRepositoryAdapter              │  │
│  └───────────────────────────────────────┘  │
│  PedidoConfiguration, application.props     │
└─────────────────────────────────────────────┘

Regla: las dependencias apuntan SOLO hacia adentro (hacia domain).
```

---

## Prerrequisitos

- Java JDK 17+
- Maven 3.8+
- curl o Postman para pruebas

---

## Cómo ejecutar

```bash
mvn clean compile        # verificar que compila sin errores
mvn test                 # ejecutar pruebas unitarias (sin Spring)
mvn spring-boot:run      # levantar la aplicación en localhost:8080
```

---

## Endpoints disponibles

| Método | URL | Descripción |
|---|---|---|
| POST | `/api/pedidos` | Crear un pedido nuevo |
| GET | `/api/pedidos/{id}` | Consultar pedido por UUID |
| GET | `/api/pedidos` | Listar todos los pedidos |

---

## Pruebas con curl

### Crear un pedido (retorna 201 Created)
```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "clienteNombre": "Ana García",
    "lineas": [
      {"productoNombre": "Laptop", "cantidad": 1, "precioUnitario": 1500.00},
      {"productoNombre": "Mouse", "cantidad": 2, "precioUnitario": 25.00}
    ]
  }'
```

### Consultar un pedido (reemplazar UUID)
```bash
curl http://localhost:8080/api/pedidos/{UUID}
```

### Listar todos los pedidos
```bash
curl http://localhost:8080/api/pedidos
```

### Error 400 — clienteNombre vacío
```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{"clienteNombre": "", "lineas": [{"productoNombre": "Laptop", "cantidad": 1, "precioUnitario": 1500.00}]}'
```

### Error 400 — cantidad <= 0
```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{"clienteNombre": "Ana García", "lineas": [{"productoNombre": "Laptop", "cantidad": 0, "precioUnitario": 1500.00}]}'
```

---

## Checkpoints verificados

- ✅ `mvn clean compile` sin errores
- ✅ El paquete `domain/` no contiene imports de `org.springframework` ni `javax.persistence`
- ✅ El paquete `usecase/` no contiene imports de `org.springframework`
- ✅ POST `/api/pedidos` retorna 201 Created con `pedidoId` en formato UUID
- ✅ GET `/api/pedidos/{id}` retorna el pedido con todas sus líneas y el total calculado
- ✅ POST con `clienteNombre` vacío retorna 400 con mensaje de error de dominio
- ✅ POST con cantidad de línea <= 0 retorna 400 con mensaje de error de dominio
- ✅ La clase `Pedido` puede instanciarse en JUnit sin `@SpringBootTest`
- ✅ `CrearPedidoService` puede probarse con un mock de `PedidoRepositoryPort` sin Spring
- ✅ El paquete `domain/` no contiene imports de ningún framework externo
