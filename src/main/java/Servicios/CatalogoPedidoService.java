package Servicios;

import Excepciones.StockInsuficienteException;
import Pedidos.LineaPedido;
import Pedidos.Pedido;
import Productos.Producto;
import Productos.ProductoEstandar;
import Repositorios.PedidoRepository;
import Repositorios.ProductoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CatalogoPedidoService {

    private final ProductoRepository productoRepository;
    private final PedidoRepository pedidoRepository;

    public CatalogoPedidoService(ProductoRepository productoRepository, PedidoRepository pedidoRepository) {
        this.productoRepository = productoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Producto obtenerProducto(int id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con ID: " + id));
    }

    public Producto crearProducto(Producto producto) {
        producto.setId(0);
        return productoRepository.save(producto);
    }

    public ProductoEstandar crearProductoEstandar(ProductoEstandar producto) {
        producto.setId(0);
        return productoRepository.save(producto);
    }

    public Producto actualizarProducto(int id, Producto datos) {
        Producto existente = obtenerProducto(id);
        existente.setNombre(datos.getNombre());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        if (existente instanceof ProductoEstandar estandar && datos instanceof ProductoEstandar datosEstandar) {
            estandar.setCategoria(datosEstandar.getCategoria());
        }
        return productoRepository.save(existente);
    }

    public void eliminarProducto(int id) {
        Producto existente = obtenerProducto(id);
        productoRepository.delete(existente);
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @Transactional
    public Pedido crearPedido(Pedido pedidoRequest) {
        Pedido nuevoPedido = new Pedido();
        nuevoPedido.setCliente(pedidoRequest.getCliente());

        if (pedidoRequest.getLineas() != null) {
            for (LineaPedido item : pedidoRequest.getLineas()) {
                int productoId = item.getProducto().getId();
                Producto productoDb = obtenerProducto(productoId);

                if (item.getCantidad() <= 0) {
                    throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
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
        }

        nuevoPedido.calcularTotal();
        return pedidoRepository.save(nuevoPedido);
    }
}