package com.apigatway3.apigatway_service3.utils;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.apigatway3.apigatway_service3.exception.APIError;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class APIErrorWriter {
	
	private final ObjectMapper mapper;
	
	public APIErrorWriter(ObjectMapper mapper) {
		this.mapper = mapper;
	}
	
	public void writeError(HttpServletRequest request,
			HttpServletResponse response, HttpStatus status, String message) throws StreamWriteException, DatabindException, IOException {
		
		APIError error = new APIError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI());
		response.setStatus(status.value());
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		mapper.writeValue(response.getWriter(), error);
	}

}
