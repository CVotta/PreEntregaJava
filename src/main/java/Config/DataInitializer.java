package Config;

import Productos.ProductoEstandar;
import Repositorios.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarCatalogoInicial(ProductoRepository productoRepository) {
        return args -> {
            // Solo carga el catálogo si la base de datos no tiene productos aún
            if (productoRepository.count() == 0) {
                List<ProductoEstandar> catalogo = List.of(
                    new ProductoEstandar("Actron 600mg", 8.50, 25, "Antiinflamatorio"),
                    new ProductoEstandar("Tafirol 500mg", 5.99, 40, "Analgésico"),
                    new ProductoEstandar("Redoxon 1000mg", 12.99, 30, "Vitaminas"),
                    new ProductoEstandar("Bisolvon Jarabe", 7.25, 20, "Respiratorio"),
                    new ProductoEstandar("Bialcohol Gel", 4.50, 50, "Higiene"),
                    new ProductoEstandar("Termómetro Digital", 15.99, 15, "Accesorios"),
                    new ProductoEstandar("Rango", 6.75, 35, "Primeros Auxilios"),
                    new ProductoEstandar("Betafar Solución Salina", 3.99, 30, "Cuidado Nasal"),
                    new ProductoEstandar("Hepatalgina", 9.99, 25, "Digestivo"),
                    new ProductoEstandar("Adermicina", 5.49, 30, "Dermatología"),
                    new ProductoEstandar("Nasalmer Spray", 6.89, 20, "Cuidado Nasal"),
                    new ProductoEstandar("Supradyn Energía", 14.99, 25, "Vitaminas"),
                    new ProductoEstandar("Dolex Forte", 7.49, 35, "Analgésico"),
                    new ProductoEstandar("Curitas Antibacterial", 4.25, 60, "Primeros Auxilios"),
                    new ProductoEstandar("Vick Vaporub", 5.75, 30, "Respiratorio")
                );

                productoRepository.saveAll(catalogo);
                System.out.println("✅ Catálogo inicial de 15 productos cargado en MySQL.");
            }
        };
    }
}