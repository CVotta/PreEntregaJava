package Productos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos_estandar")
@PrimaryKeyJoinColumn(name = "producto_id")
public class ProductoEstandar extends Producto {

    @Column(nullable = false)
    private String categoria;

    public ProductoEstandar() {
        super();
    }

    public ProductoEstandar(int id, String nombre, double precio, int stock, String categoria) {
        super(id, nombre, precio, stock);
        this.categoria = categoria;
    }

    public ProductoEstandar(String nombre, double precio, int stock, String categoria) {
        super(nombre, precio, stock);
        this.categoria = categoria;
    }

    public ProductoEstandar(String nombre, String descripcion, double precio, int stock, String categoria, String imagenUrl) {
        super(nombre, descripcion, precio, stock, imagenUrl);
        this.categoria = categoria;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return super.toString() + " | Categoría: " + categoria;
    }
}