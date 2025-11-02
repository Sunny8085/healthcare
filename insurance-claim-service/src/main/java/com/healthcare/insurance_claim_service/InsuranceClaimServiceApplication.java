package com.healthcare.insurance_claim_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class InsuranceClaimServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuranceClaimServiceApplication.class, args);
	}

}
