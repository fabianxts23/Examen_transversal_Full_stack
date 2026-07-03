package Pushamon.Perfil;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@OpenAPIDefinition(
		info = @Info(
				title = "Perfil",
				description = "Description: muestra los perfiles",
				version = "1.0.1",
				contact = @Contact(
						name = "Perfil",
						email = "Perfiles@gmai.com"
				)
		)
)

@EnableDiscoveryClient
@SpringBootApplication
public class PerfilApplication {

	public static void main(String[] args) {
		SpringApplication.run(PerfilApplication.class, args);
	}

}
