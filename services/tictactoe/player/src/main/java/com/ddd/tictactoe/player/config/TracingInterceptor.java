package com.ddd.tictactoe.player.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TracingInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TracingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        log.info("=== PLAYER SERVICE REQUEST ===");
        log.info("Method: {}, URI: {}", request.getMethod(), request.getRequestURI());
        
        request.getHeaderNames().asIterator().forEachRemaining(headerName -> {
            if (headerName.toLowerCase().contains("trace") || 
                headerName.toLowerCase().contains("span") ||
                headerName.toLowerCase().contains("b3") ||
                headerName.toLowerCase().contains("x-")) {
                log.info("Header {}: {}", headerName, request.getHeader(headerName));
            }
        });
        
        return true;
    }
}
