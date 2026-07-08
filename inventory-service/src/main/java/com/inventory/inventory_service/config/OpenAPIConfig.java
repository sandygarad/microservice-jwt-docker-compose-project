package com.inventory.inventory_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
	
	@Bean
	public OpenAPI inventoryServiceAPI() {
		
		return new OpenAPI()
				.info(new Info().title("Inventory Service API")
						.description("REST API to manage Inventory service ")
						.version("v0.0.1"))
				.externalDocs(new ExternalDocumentation()
						.description("Find additional resources and documentaion for Inventory Service API"));
	}

}
