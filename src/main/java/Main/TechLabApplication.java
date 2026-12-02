package Main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "Main",
    "Controladores",
    "Config",
    "Servicios",
    "Excepciones",
    "Productos",
    "Pedidos"
})
@EntityScan(basePackages = {"Productos", "Pedidos"})
@EnableJpaRepositories(basePackages = {"Repositorios"})
public class TechLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechLabApplication.class, args);
    }
}