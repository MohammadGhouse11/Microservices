package net.javaguides.ems;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(info = @Info(
		title = "Employee Management RESTFUL API",
		description = "Employee Management RESTFUL Backend API Documentation",
		version = "2.0.0",
		contact = @Contact(
				name = "Mohammad Ghouse",
				email = "MdGhouse@gmail.com",
				url = "https://www.google.co.in"
		),
		license = @License(
				name = "Maven 2.0.8",
				url = "https://mvnrepository.com"
		)),
		externalDocs = @ExternalDocumentation(
		description = "Employee Management Backend Documentation",
		url = "https://www.google.co.in"
		)
)
@SpringBootApplication
public class EmsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmsBackendApplication.class, args);
	}

}
