package Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import Pedidos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}