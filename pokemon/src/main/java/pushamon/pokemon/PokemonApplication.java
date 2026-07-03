package pushamon.pokemon;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
@OpenAPIDefinition(
		info = @Info(
				title = "Titulo: EL POKERUS",
				description = "Description: pokemones y sus atributos ",
				version = "1.0.1",
				contact = @Contact(
						name = "nombre: pokerus",
						email = "Email: pokerus@gmail.com"
				)
		)
)

@SpringBootApplication

public class PokemonApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokemonApplication.class, args);
	}

}
