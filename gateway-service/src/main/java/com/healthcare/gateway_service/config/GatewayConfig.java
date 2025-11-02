package com.healthcare.gateway_service.config;

import java.time.LocalDateTime;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class GatewayConfig {
	
	@Bean
	@Profile("dev")
	public RouteLocator eazyBankRoutes(RouteLocatorBuilder builder) {
		
		return builder.routes()

        .route("user-service", r -> r
            .path("/api/v1/user/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("userServiceCB")
                    .setFallbackUri("forward:/fallback/user-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://user-service"))

        .route("patient-service", r -> r
            .path("/api/v1/patient/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("patientServiceCB")
                    .setFallbackUri("forward:/fallback/patient-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://patient-service"))

        .route("doctor-service", r -> r
            .path("/api/v1/doctor/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("doctorServiceCB")
                    .setFallbackUri("forward:/fallback/doctor-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://doctor-service"))

        .route("appointment-service", r -> r
            .path("/api/v1/appointment/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("appointmentServiceCB")
                    .setFallbackUri("forward:/fallback/appointment-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://appointment-service"))

        .route("medical-record-service", r -> r
            .path("/api/v1/medical/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("medicalRecordServiceCB")
                    .setFallbackUri("forward:/fallback/medical-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://medical-record-service"))

        .route("consultation-service", r -> r
            .path("/api/v1/consultation/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("consultationServiceCB")
                    .setFallbackUri("forward:/fallback/consultation-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://consultation-service"))

        .route("pharmacy-service", r -> r
            .path("/api/v1/pharmacy/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("pharmacyServiceCB")
                    .setFallbackUri("forward:/fallback/pharmacy-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://pharmacy-service"))

        .route("billing-service", r -> r
            .path("/api/v1/billing/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("billingServiceCB")
                    .setFallbackUri("forward:/fallback/billing-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://billing-service"))

        .route("notification-service", r -> r
            .path("/api/v1/notification/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("notificationServiceCB")
                    .setFallbackUri("forward:/fallback/notification-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://notification-service"))

        .route("insurance-claim-service", r -> r
            .path("/api/v1/insurance/**")
            .filters(f -> f
                .circuitBreaker(cb -> cb
                    .setName("insuranceClaimServiceCB")
                    .setFallbackUri("forward:/fallback/insurance-service"))
                .addResponseHeader("Api-Gateway-Time", LocalDateTime.now().toString()))
            .uri("lb://insurance-claim-service"))

        .build();
		
	}
	
}
