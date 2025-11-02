package com.healthcare.gateway_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import reactor.core.publisher.Mono;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
	
	String roles[] = {"USER","PATIENT","DOCTOR","APPOINTMENT","MEDICAL","CONSULTATION","PHARMACY","BILLING","INSURANCE"};
	
	@Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity serverHttpSecurity) {
        serverHttpSecurity.authorizeExchange(exchanges -> exchanges.pathMatchers(HttpMethod.GET).permitAll()
                .pathMatchers("/api/v1/user/**").hasAnyRole(roles)
                .pathMatchers("/api/v1/patient/**").hasRole(roles[1])
                .pathMatchers("/api/v1/doctor/**").hasRole(roles[2])
        		.pathMatchers("/api/v1/appointment/**").hasRole(roles[3])
				.pathMatchers("/api/v1/medical/**").hasRole(roles[4])
				.pathMatchers("/api/v1/consultation/**").hasRole(roles[5])
				.pathMatchers("/api/v1/pharmacy/**").hasRole(roles[6])
				.pathMatchers("/api/v1/billing/**").hasRole(roles[7])
				.pathMatchers("/apii/v1/insurance/**").hasRole(roles[8]))
				
                .oauth2ResourceServer(oAuth2ResourceServerSpec -> oAuth2ResourceServerSpec
                        .jwt(jwtSpec -> jwtSpec.jwtAuthenticationConverter(grantedAuthoritiesExtractor())));
        serverHttpSecurity.csrf(csrfSpec -> csrfSpec.disable());
        return serverHttpSecurity.build();
    }
	
    private Converter<Jwt, Mono<AbstractAuthenticationToken>> grantedAuthoritiesExtractor() {
        JwtAuthenticationConverter jwtAuthenticationConverter =
                new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter
                (new KeycloakRoleConverter());
        return new ReactiveJwtAuthenticationConverterAdapter(jwtAuthenticationConverter);
    }
	
}





