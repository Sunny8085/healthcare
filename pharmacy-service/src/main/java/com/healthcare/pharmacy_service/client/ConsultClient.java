package com.healthcare.pharmacy_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.healthcare.pharmacy_service.dto.ApiResponse;

@FeignClient("pharmacy-service")
public interface ConsultClient {
	
	@GetMapping("/api/v1/pharmacy/prescription/check-consult")
	ApiResponse<Boolean> checkConsult(
			@RequestParam("consultationId") Long consultationId,
			@RequestParam("patientId") Long patientId,
			@RequestParam("doctorId") Long doctorId);
	
}
