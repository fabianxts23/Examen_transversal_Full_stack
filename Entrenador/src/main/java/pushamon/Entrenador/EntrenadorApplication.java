package pushamon.Entrenador;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
@OpenAPIDefinition(
		info = @Info(
				title = "entrenador",
				description = "Description: entrenadores pokemones  ",
				version = "1.0.1",
				contact = @Contact(
						name = "nombre: entrenador world",
						email = "Email: world@gmail.com"
				)
		)
)
@SpringBootApplication
@EnableDiscoveryClient
public class EntrenadorApplication {

	public static void main(String[] args) {
		SpringApplication.run(EntrenadorApplication.class, args);
	}

}
