package festivos.presentacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
		"festivos.presentacion.controladores",  
		"festivos.presentacion",
		"festivos.aplicacion.servicios",
		"festivos.core",
		"festivos.dominio"
})
@EntityScan(basePackages = "festivos.dominio.entidades")
@EnableJpaRepositories(basePackages = "festivos.repositorios.repositorios")
public class ApiApplication {
	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}
}