package net.javaguides.springboot;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "Spring Boot Rest API Documentation",
		description = "Spring Boot Rest API Documentation Demo",
		version = "1.0.0",
		contact = @Contact(
				name = "Mohammad Ghouse",
				email = "MdGhouse@gmail.com",
				url = "https://www.google.co.in"
		),
		license = @License(
				name = "Apache 2.0",
				url = "https://www.google.co.in"
		)

),
		externalDocs = @ExternalDocumentation(
				description = "Spring Boot User Management Documentation",
				url = "https://www.javaguides.net/"
		)
)
public class SpringbootRestfulWebservicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootRestfulWebservicesApplication.class, args);
	}

}
