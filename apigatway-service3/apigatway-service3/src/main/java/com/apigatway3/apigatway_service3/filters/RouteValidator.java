package com.apigatway3.apigatway_service3.filters;

import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class RouteValidator {
	
	public static final List<String> openAPIEndPoints = List.of("/ecomapi/auth/register",
            "/ecomapi/auth/token",
            "/ecomapi/auth/validate",
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/api-docs/**",
            "/aggregate/**"
            );
	public Predicate<HttpServletRequest> isSecured =
		request -> openAPIEndPoints
					.stream()
					.noneMatch(uri -> request.getRequestURI().startsWith(uri)
							);
	
}
