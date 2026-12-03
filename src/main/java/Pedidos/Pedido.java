package Pedidos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String cliente;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private String estado = "pendiente";

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<LineaPedido> lineas = new ArrayList<>();

    @Column(nullable = false)
    private Double total = 0.0;

    public Pedido() {
        this.fecha = LocalDateTime.now();
        this.estado = "pendiente";
        this.total = 0.0;
    }

    public Pedido(Integer id, String cliente, List<LineaPedido> lineas, Double total) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = LocalDateTime.now();
        this.estado = "pendiente";
        this.total = total != null ? total : 0.0;
        if (lineas != null) {
            for (LineaPedido linea : lineas) {
                agregarLinea(linea);
            }
        }
    }

    @PrePersist
    public void prePersist() {
        if (this.fecha == null) {
            this.fecha = LocalDateTime.now();
        }
        if (this.estado == null || this.estado.isBlank()) {
            this.estado = "pendiente";
        }
        if (this.total == null) {
            this.total = 0.0;
        }
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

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

    public Double getTotal() { return total != null ? total : 0.0; }
    public void setTotal(Double total) { this.total = total != null ? total : 0.0; }

    public void calcularTotal() {
        this.total = lineas.stream()
                .mapToDouble(LineaPedido::getSubtotal)
                .sum();
    }
}