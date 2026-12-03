package Controladores;

import Pedidos.Pedido;
import Productos.Producto;
import Productos.ProductoEstandar;
import Servicios.CatalogoPedidoService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FarmaciaController {

    private final CatalogoPedidoService service;

    public FarmaciaController(CatalogoPedidoService service) {
        this.service = service;
    }

    @GetMapping("/productos")
    public List<Producto> listarProductos() {
        return service.listarProductos();
    }

    @GetMapping("/productos/stock-bajo")
    public List<Producto> listarProductosStockBajo(@RequestParam(defaultValue = "5") int minimo) {
        return service.listarProductosConStockBajo(minimo);
    }

    @GetMapping("/productos/{id}")
    public Producto obtenerProducto(@PathVariable int id) {
        return service.obtenerProducto(id);
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductoEstandar> crearProducto(@RequestBody ProductoEstandar producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearProducto(producto));
    }

    @PutMapping("/productos/{id}")
    public Producto actualizarProducto(@PathVariable int id, @RequestBody ProductoEstandar producto) {
        return service.actualizarProducto(id, producto);
    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable int id) {
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pedidos")
    public List<Pedido> listarPedidos(@RequestParam(required = false) String cliente) {
        return service.listarPedidos(cliente);
    }

    @PostMapping("/pedidos")
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido pedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearPedido(pedido));
    }

    @PutMapping("/pedidos/{id}/estado")
    public Pedido actualizarEstadoPedido(@PathVariable int id, @RequestBody Map<String, String> body) {
        return service.actualizarEstadoPedido(id, body.get("estado"));
    }
}