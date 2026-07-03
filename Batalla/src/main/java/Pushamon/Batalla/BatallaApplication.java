package Pushamon.Batalla;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@OpenAPIDefinition(
		info = @Info(
				title = "batallas",
				description = "Description: muestra las batallas ",
				version = "1.0.1",
				contact = @Contact(
						name = "batallas",
						email = "batallas@gmail.com"
				)
		)
)

@SpringBootApplication
@EnableDiscoveryClient
public class BatallaApplication {
	public static void main(String[] args) {
		SpringApplication.run(BatallaApplication.class, args);
	}
}
