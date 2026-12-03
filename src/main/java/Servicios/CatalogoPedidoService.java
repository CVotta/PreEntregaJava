package Servicios;

import Excepciones.StockInsuficienteException;
import Pedidos.LineaPedido;
import Pedidos.Pedido;
import Productos.Producto;
import Productos.ProductoEstandar;
import Repositorios.PedidoRepository;
import Repositorios.ProductoRepository;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CatalogoPedidoService {

    private static final Set<String> ESTADOS_VALIDOS = Set.of(
            "pendiente", "confirmado", "enviado", "entregado", "cancelado"
    );

    private final ProductoRepository productoRepository;
    private final PedidoRepository pedidoRepository;

    public CatalogoPedidoService(ProductoRepository productoRepository, PedidoRepository pedidoRepository) {
        this.productoRepository = productoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarProductosConStockBajo(int minimo) {
        return productoRepository.findAll().stream()
                .filter(p -> p.getStock() <= minimo)
                .toList();
    }

    public Producto obtenerProducto(int id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con ID: " + id));
    }

    public ProductoEstandar crearProducto(ProductoEstandar producto) {
        validarDatosProducto(producto);
        producto.setId(0);
        if (producto.getCategoria() == null || producto.getCategoria().isBlank()) {
            producto.setCategoria("General");
        }
        return productoRepository.save(producto);
    }

    public Producto actualizarProducto(int id, ProductoEstandar datos) {
        validarDatosProducto(datos);
        Producto existente = obtenerProducto(id);
        existente.setNombre(datos.getNombre().trim());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        existente.setImagenUrl(datos.getImagenUrl());

        if (existente instanceof ProductoEstandar estandar && datos.getCategoria() != null && !datos.getCategoria().isBlank()) {
            estandar.setCategoria(datos.getCategoria().trim());
        }
        return productoRepository.save(existente);
    }

    public void eliminarProducto(int id) {
        Producto existente = obtenerProducto(id);
        boolean enPedidos = pedidoRepository.findAll().stream()
                .flatMap(p -> p.getLineas().stream())
                .anyMatch(l -> l.getProducto() != null && l.getProducto().getId() == id);
        if (enPedidos) {
            throw new IllegalArgumentException("No se puede eliminar el producto porque figura en pedidos registrados. Podés poner su stock en 0.");
        }
        productoRepository.delete(existente);
    }

    public List<Pedido> listarPedidos(String cliente) {
        List<Pedido> todos = pedidoRepository.findAll();
        if (cliente == null || cliente.isBlank()) {
            return todos;
        }
        String filtro = cliente.trim().toLowerCase();
        return todos.stream()
                .filter(p -> p.getCliente() != null && p.getCliente().toLowerCase().contains(filtro))
                .toList();
    }

    @Transactional
    public Pedido actualizarEstadoPedido(int id, String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un estado válido.");
        }
        String estadoNormalizado = nuevoEstado.trim().toLowerCase();
        if (!ESTADOS_VALIDOS.contains(estadoNormalizado)) {
            throw new IllegalArgumentException("Estado inválido. Valores permitidos: " + ESTADOS_VALIDOS);
        }

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado con ID: " + id));

        // Si se cancela un pedido que no estaba cancelado, devolvemos el stock
        if ("cancelado".equals(estadoNormalizado) && !"cancelado".equalsIgnoreCase(pedido.getEstado())) {
            for (LineaPedido linea : pedido.getLineas()) {
                Producto prod = linea.getProducto();
                prod.setStock(prod.getStock() + linea.getCantidad());
                productoRepository.save(prod);
            }
        }

        pedido.setEstado(estadoNormalizado);
        return pedidoRepository.save(pedido);
    }

    @Transactional
    public Pedido crearPedido(Pedido pedidoRequest) {
        if (pedidoRequest.getCliente() == null || pedidoRequest.getCliente().isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (pedidoRequest.getLineas() == null || pedidoRequest.getLineas().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener al menos un producto.");
        }

        Pedido nuevoPedido = new Pedido();
        nuevoPedido.setCliente(pedidoRequest.getCliente().trim());
        nuevoPedido.setEstado("pendiente");

        for (LineaPedido item : pedidoRequest.getLineas()) {
            if (item.getProducto() == null) {
                throw new IllegalArgumentException("Falta el producto en una línea del pedido.");
            }
            int productoId = item.getProducto().getId();
            Producto productoDb = obtenerProducto(productoId);

            if (item.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
            }
            if (productoDb.getStock() < item.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para " + productoDb.getNombre() +
                        " (disponible: " + productoDb.getStock() + ", solicitado: " + item.getCantidad() + ")"
                );
            }

            productoDb.setStock(productoDb.getStock() - item.getCantidad());
            productoRepository.save(productoDb);

            LineaPedido linea = new LineaPedido(productoDb, item.getCantidad());
            nuevoPedido.agregarLinea(linea);
        }

        nuevoPedido.calcularTotal();
        return pedidoRepository.save(nuevoPedido);
    }

    private void validarDatosProducto(Producto datos) {
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (datos.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (datos.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
}