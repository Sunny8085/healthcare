package com.healthcare.gateway_service.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.healthcare.gateway_service.service.RedisRateLimiterService;

import reactor.core.publisher.Mono;

@Component
public class RedisRateLimiterFilter implements GlobalFilter, Ordered {
	
	private static final Logger logger = LogManager.getLogger(RedisRateLimiterFilter.class);
    private final RedisRateLimiterService rateLimiterService;

    public RedisRateLimiterFilter(RedisRateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Determine service from request path
        String path = exchange.getRequest().getURI().getPath();
        String serviceName = getServiceNameFromPath(path);
        
        logger.info("get service name: {}", serviceName);
        
        if (!rateLimiterService.isAllowed(serviceName)) {
            exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
            return exchange.getResponse().setComplete();
        }

        return chain.filter(exchange);
    }

    private String getServiceNameFromPath(String path) {
        if (path.startsWith("/api/v1/user")) 
        	return "user-service";
        return "default-service";
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
