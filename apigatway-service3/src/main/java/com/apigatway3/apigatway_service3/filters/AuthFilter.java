package com.apigatway3.apigatway_service3.filters;

import java.io.IOException;
import java.security.SignatureException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import com.apigatway3.apigatway_service3.utils.APIErrorWriter;
import com.apigatway3.apigatway_service3.utils.ErrorResponse;
import com.apigatway3.apigatway_service3.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthFilter implements Filter{

    private RouteValidator validator;
    private JwtUtil jwtUtil;
    private APIErrorWriter errorWriter;
    
    public AuthFilter(RouteValidator validator, JwtUtil jwtUtil, APIErrorWriter errorWriter) {
    	this.validator = validator;
    	this.jwtUtil = jwtUtil;
    	this.errorWriter = errorWriter;
    }

    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI();
        log.debug("Processing request for path {}", path);

        if (validator.isSecured.test(httpRequest)) {
            log.debug("Request to path '{}' is secured, checking Authorization Header", path);

            String authHeader = httpRequest.getHeader("Authorization");
            if (authHeader == null) {
                log.warn("Missing Authorization Header for path {}", path);
                errorWriter.writeError(httpRequest, httpResponse, HttpStatus.BAD_REQUEST, 
                						"Missing Authorization Header");
                return;
            }

            if (authHeader.startsWith("Bearer ")) {
                authHeader = authHeader.substring(7);
                log.debug("Extracted token for path {}", path);
            } else {
                log.warn("Invalid Authorization Header format for path {}", path);
                //unauthorized(httpResponse, "Invalid Authorization Header format");
                errorWriter.writeError(httpRequest, httpResponse, HttpStatus.BAD_REQUEST, "Invalid Authorization Header format");
                return;
            }

            try {
                jwtUtil.validateToken(authHeader);
                log.debug("Token validation successful for path {}", path);

                // Add custom headers for downstream services
                httpResponse.addHeader("loggedInUserName", jwtUtil.extractUserName(authHeader));
                httpResponse.addHeader("loggedInEmail", jwtUtil.extractEmail(authHeader));

            } catch (ExpiredJwtException e) {
                log.error("Token has expired for path {}: {}", path, e.getMessage(), e);
                //unauthorized(httpResponse, "Unauthorized access");
                errorWriter.writeError(httpRequest, httpResponse, HttpStatus.UNAUTHORIZED, "Token has expired");
                return;
            }catch(MalformedJwtException e) {
            	log.error("Not valid token for path {}: {}", path, e.getMessage(), e);
            	errorWriter.writeError(httpRequest, httpResponse, HttpStatus.UNAUTHORIZED, "Not valid token");
            	return;
            }catch(Exception e) {
            	log.error("Unaccepted authentication error for path {}: {}", path, e.getMessage(), e);
            	errorWriter.writeError(httpRequest, httpResponse, HttpStatus.INTERNAL_SERVER_ERROR, "Unaccepted authentication error");
            	return;
            }
        } else {
            log.debug("Request to path {} is not secured, skipping authorization check", path);
        }

        chain.doFilter(httpRequest, httpResponse);
    }

}
