package Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import Productos.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}