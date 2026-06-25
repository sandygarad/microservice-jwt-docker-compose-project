package com.product.product_service.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
	
	@Bean
	public OpenAPI productServiceAPI() {
		return new OpenAPI()
				.info(new Info().title("Product Service API")
						.description("REST API for Product Service")
						.version("v0.0.1"))
				.externalDocs(new ExternalDocumentation()
						.description("Find additional resources and documentation for Product Service API"));
	}
	
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

}
