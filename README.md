# Farmacia Semillas Del Ermitaño — API REST Back-End (Java + Spring Boot)

API RESTful desarrollada en **Java con Spring Boot y MySQL** para la gestión integral de una farmacia y sistema de e-commerce, correspondiente a la entrega final del curso de Back-End en Java.

## Tecnologías Utilizadas
* **Java** & **Spring Boot** (Spring Web, Spring Data JPA)
* **MySQL** (persistencia relacional)
* **Maven** (gestión de dependencias y construcción)

## Funcionalidades Principales
* **Gestión de Productos (CRUD):** alta, listado, edición y eliminación de productos con validaciones de datos y manejo de excepciones (`StockInsuficienteException`, recursos no encontrados, etc.).
* **Gestión de Pedidos:** creación de pedidos con cálculo automático de subtotales y total, validación y descuento automático de stock.
* **Historial y Estados de Pedidos:** consulta general o filtrada por cliente y actualización de estado (`pendiente`, `confirmado`, `enviado`, `entregado`, `cancelado`) con reposición automática de stock ante cancelaciones.
* **Configuración CORS:** habilitada para permitir peticiones desde el frontend local (`http://127.0.0.1:5500`, `http://127.0.0.1:5501` y `http://localhost`).

## Endpoints Principales (`/api`)

### Productos
* `GET /api/productos` — Lista todos los productos disponibles.
* `POST /api/productos` — Crea un nuevo producto.
* `PUT /api/productos/{id}` — Actualiza un producto existente.
* `DELETE /api/productos/{id}` — Elimina un producto (si no está asociado a pedidos).

### Pedidos
* `GET /api/pedidos` — Lista todos los pedidos (admite `?cliente=nombre` para filtrar).
* `POST /api/pedidos` — Crea un nuevo pedido y descuenta stock.
* `PUT /api/pedidos/{id}/estado` — Cambia el estado del pedido (`pendiente`, `confirmado`, `enviado`, `entregado`, `cancelado`).

## Cómo Ejecutar el Proyecto
1. Crear la base de datos en MySQL (según el nombre configurado en `src/main/resources/application.properties`).
2. Configurar usuario y contraseña de MySQL en `application.properties`.
3. Ejecutar el proyecto desde la raíz con Maven o desde el IDE:
   ```bash
   mvn spring-boot:run
