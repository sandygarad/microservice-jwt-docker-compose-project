package com.auth.authService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
	
	@Bean
	public OpenAPI orderServiceAPI() {
		return new OpenAPI()
				.info(new Info().title("Order User API")
						.description("REST API for managing users in system")
						.version("v0.0.1"))
				.externalDocs(new ExternalDocumentation()
						.description("Find additional resources and documentaion for the Order User API"));
				
	}

}
