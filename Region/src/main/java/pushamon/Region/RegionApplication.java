package pushamon.Region;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(
		info = @Info(
				title = "Region",
				description = "Description: muestra las regiones ",
				version = "1.0.1",
				contact = @Contact(
						name = "region religiosa",
						email = "region@gmail.com"
				)
		)
)
@SpringBootApplication
public class RegionApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegionApplication.class, args);
	}

}
