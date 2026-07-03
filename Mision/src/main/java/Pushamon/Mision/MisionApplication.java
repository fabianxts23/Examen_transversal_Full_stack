package Pushamon.Mision;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(
		info = @Info(
				title = "Mision",
				description = "Description: muestra las Misiones ",
				version = "1.0.1",
				contact = @Contact(
						name = "Mision misiosa",
						email = "mision@gmail.com"
				)
		)
)
@SpringBootApplication
public class MisionApplication {

	public static void main(String[] args) {
		SpringApplication.run(MisionApplication.class, args);
	}

}
