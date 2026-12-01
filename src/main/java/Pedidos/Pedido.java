package Pedidos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<LineaPedido> lineas = new ArrayList<>();

    @Column(nullable = false)
    private double total;

    public Pedido() {
    }

    public Pedido(int id, String cliente, List<LineaPedido> lineas, double total) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        if (lineas != null) {
            for (LineaPedido linea : lineas) {
                agregarLinea(linea);
            }
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public List<LineaPedido> getLineas() { return lineas; }
    public void setLineas(List<LineaPedido> lineas) {
        this.lineas.clear();
        if (lineas != null) {
            for (LineaPedido linea : lineas) {
                agregarLinea(linea);
            }
        }
    }

    public void agregarLinea(LineaPedido linea) {
        linea.setPedido(this);
        this.lineas.add(linea);
    }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public void calcularTotal() {
        this.total = lineas.stream()
                .mapToDouble(LineaPedido::getSubtotal)
                .sum();
    }
}