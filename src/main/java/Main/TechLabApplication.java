package Main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"Productos", "Pedidos"})
@EnableJpaRepositories(basePackages = {"Productos", "Pedidos", "Repositorios"})
public class TechLabApplication {
    public static void main(String[] args) {
        SpringApplication.run(TechLabApplication.class, args);
    }
}