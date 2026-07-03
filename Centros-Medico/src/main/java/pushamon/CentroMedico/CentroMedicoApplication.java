package pushamon.CentroMedico;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@OpenAPIDefinition(
		info = @Info(
				title = "centro medico",
				description = "Description: centro medico orientado a administrar y cuidar pokemones",
				version = "1.0.1",
				contact = @Contact(
						name = "centro poketines",
						email = "poketines@gmail.com"
				)
		)
)

@EnableDiscoveryClient
@SpringBootApplication
public class CentroMedicoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CentroMedicoApplication.class, args);
	}

}
