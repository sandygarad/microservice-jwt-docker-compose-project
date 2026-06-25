package com.order.oreder_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
	
	@Bean
	public OpenAPI orederServiceAPI() {
		
		return new OpenAPI()
				.info(new Info().title("Order service API")
						.description("REST APIs to manage Order Service API")
						.version("v0.0.1"))
				.externalDocs(new ExternalDocumentation()
						.description("Find additional resources and documentaion for Order Service API"));
	}
	
}
