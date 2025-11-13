package com.ddd.tictactoe.game.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class TracingConfig implements WebMvcConfigurer, HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TracingConfig.class);

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        log.info("=== GAME SERVICE REQUEST ===");
        log.info("Method: {}, URI: {}", request.getMethod(), request.getRequestURI());
        
        request.getHeaderNames().asIterator().forEachRemaining(headerName -> {
            if (headerName.toLowerCase().contains("trace") || 
                headerName.toLowerCase().contains("span") ||
                headerName.toLowerCase().contains("b3")) {
                log.info("Header {}: {}", headerName, request.getHeader(headerName));
            }
        });
        
        return true;
    }
}
