package com.healthcare.medical_record_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.medical_record_service.dto.ApiResponse;

@FeignClient("patient-service")
public interface PatientClient {
	
	@GetMapping("/api/v1/patient/check-patient/{patientId}")
	ApiResponse<Boolean> checkPatientByPatientId(@PathVariable("patientId") Long PatientId);
	
}
