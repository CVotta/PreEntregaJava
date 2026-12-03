package Config;

import Productos.Producto;
import Productos.ProductoEstandar;
import Repositorios.ProductoRepository;
import java.util.List;
import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    private record MetaProducto(String descripcion, String imagenUrl) {}

    @Bean
    CommandLineRunner cargarCatalogoInicial(ProductoRepository productoRepository) {
        return args -> {
            Map<String, MetaProducto> metadata = Map.ofEntries(
                Map.entry("Actron 600mg", new MetaProducto("Analgésico y antiinflamatorio de rápida acción en cápsulas blandas.", "Img/actron.mp4")),
                Map.entry("Tafirol 500mg", new MetaProducto("Paracetamol 500mg para el alivio efectivo del dolor y la fiebre.", "Img/tafirol.jpg")),
                Map.entry("Redoxon 1000mg", new MetaProducto("Vitamina C efervescente para reforzar las defensas del organismo.", "Img/redoxon.jpg")),
                Map.entry("Bisolvon Jarabe", new MetaProducto("Expectorante mucolítico para aliviar la tos con flema.", "Img/bisolvon.jpg")),
                Map.entry("Bialcohol Gel", new MetaProducto("Alcohol en gel antibacterial de secado rápido para higiene de manos.", "Img/bialcohol.jpg")),
                Map.entry("Termómetro Digital", new MetaProducto("Medición precisa y rápida de temperatura corporal con pantalla LCD.", "Img/termometro.jpg")),
                Map.entry("Rango", new MetaProducto("Antiséptico tópico para desinfección y cuidado de heridas leves.", "Img/rango.jpg")),
                Map.entry("Betafar Solución Salina", new MetaProducto("Solución fisiológica estéril para higiene nasal y ocular.", "Img/betafar.jpg")),
                Map.entry("Hepatalgina", new MetaProducto("Digestivo natural a base de extractos vegetales para pesadez estomacal.", "Img/hepatalgina.jpg")),
                Map.entry("Adermicina", new MetaProducto("Crema protectora y regeneradora para irritaciones y paspaduras.", "Img/adermicina.jpg")),
                Map.entry("Nasalmer Spray", new MetaProducto("Agua de mar isotónica en spray para descongestión nasal diaria.", "Img/nasalmer.jpg")),
                Map.entry("Supradyn Energía", new MetaProducto("Complejo multivitamínico con minerales y coenzima Q10.", "Img/supradyn.jpg")),
                Map.entry("Dolex Forte", new MetaProducto("Alivio potente contra dolores musculares, de cabeza y fiebre.", "Img/dolex.jpg")),
                Map.entry("Curitas Antibacterial", new MetaProducto("Apósitos adhesivos flexibles con protección antibacterial.", "Img/curitas.jpg")),
                Map.entry("Vick Vaporub", new MetaProducto("Ungüento mentolado descongestivo para aliviar síntomas del resfrío.", "Img/vick.jpg"))
            );

            if (productoRepository.count() == 0) {
                List<ProductoEstandar> catalogo = List.of(
                    new ProductoEstandar("Actron 600mg", metadata.get("Actron 600mg").descripcion(), 8.50, 25, "Antiinflamatorio", metadata.get("Actron 600mg").imagenUrl()),
                    new ProductoEstandar("Tafirol 500mg", metadata.get("Tafirol 500mg").descripcion(), 5.99, 40, "Analgésico", metadata.get("Tafirol 500mg").imagenUrl()),
                    new ProductoEstandar("Redoxon 1000mg", metadata.get("Redoxon 1000mg").descripcion(), 12.99, 30, "Vitaminas", metadata.get("Redoxon 1000mg").imagenUrl()),
                    new ProductoEstandar("Bisolvon Jarabe", metadata.get("Bisolvon Jarabe").descripcion(), 7.25, 20, "Respiratorio", metadata.get("Bisolvon Jarabe").imagenUrl()),
                    new ProductoEstandar("Bialcohol Gel", metadata.get("Bialcohol Gel").descripcion(), 4.50, 50, "Higiene", metadata.get("Bialcohol Gel").imagenUrl()),
                    new ProductoEstandar("Termómetro Digital", metadata.get("Termómetro Digital").descripcion(), 15.99, 15, "Accesorios", metadata.get("Termómetro Digital").imagenUrl()),
                    new ProductoEstandar("Rango", metadata.get("Rango").descripcion(), 6.75, 35, "Primeros Auxilios", metadata.get("Rango").imagenUrl()),
                    new ProductoEstandar("Betafar Solución Salina", metadata.get("Betafar Solución Salina").descripcion(), 3.99, 30, "Cuidado Nasal", metadata.get("Betafar Solución Salina").imagenUrl()),
                    new ProductoEstandar("Hepatalgina", metadata.get("Hepatalgina").descripcion(), 9.99, 25, "Digestivo", metadata.get("Hepatalgina").imagenUrl()),
                    new ProductoEstandar("Adermicina", metadata.get("Adermicina").descripcion(), 5.49, 30, "Dermatología", metadata.get("Adermicina").imagenUrl()),
                    new ProductoEstandar("Nasalmer Spray", metadata.get("Nasalmer Spray").descripcion(), 6.89, 20, "Cuidado Nasal", metadata.get("Nasalmer Spray").imagenUrl()),
                    new ProductoEstandar("Supradyn Energía", metadata.get("Supradyn Energía").descripcion(), 14.99, 25, "Vitaminas", metadata.get("Supradyn Energía").imagenUrl()),
                    new ProductoEstandar("Dolex Forte", metadata.get("Dolex Forte").descripcion(), 7.49, 35, "Analgésico", metadata.get("Dolex Forte").imagenUrl()),
                    new ProductoEstandar("Curitas Antibacterial", metadata.get("Curitas Antibacterial").descripcion(), 4.25, 60, "Primeros Auxilios", metadata.get("Curitas Antibacterial").imagenUrl()),
                    new ProductoEstandar("Vick Vaporub", metadata.get("Vick Vaporub").descripcion(), 5.75, 30, "Respiratorio", metadata.get("Vick Vaporub").imagenUrl())
                );
                productoRepository.saveAll(catalogo);
                System.out.println("✅ Catálogo inicial de 15 productos cargado en MySQL.");
            } else {
                List<Producto> existentes = productoRepository.findAll();
                for (Producto p : existentes) {
                    MetaProducto meta = metadata.get(p.getNombre());
                    if (meta != null) {
                        boolean modificado = false;
                        if (p.getDescripcion() == null || p.getDescripcion().isBlank()) {
                            p.setDescripcion(meta.descripcion());
                            modificado = true;
                        }
                        if (p.getImagenUrl() == null || p.getImagenUrl().isBlank()) {
                            p.setImagenUrl(meta.imagenUrl());
                            modificado = true;
                        }
                        if (modificado) {
                            productoRepository.save(p);
                        }
                    }
                }
            }
        };
    }
}