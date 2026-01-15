package com.example.device;

import com.example.device.config.JpaAuditingConfig;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
//@EnableJpaAuditing
@OpenAPIDefinition (
		info = @Info(
				title = "Device microservice REST API Documentation",
				description = "Device CRUD operation microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Saurabh Singh",
						email = "saurabhsingh9705@gmail.com",
						url = "/"
				),
				license = @License(
						name = "Apache 2.0",
						url = "/"
				)
		),
		externalDocs = @ExternalDocumentation(
				description =  "Device microservice REST API Documentation",
				url = "/"
		)
)
public class DeviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeviceApplication.class, args);
	}

}
