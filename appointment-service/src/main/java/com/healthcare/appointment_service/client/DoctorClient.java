package com.healthcare.appointment_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.appointment_service.dto.ApiResponse;
import com.healthcare.appointment_service.dto.DoctorDto;

@FeignClient("doctor-service")
public interface DoctorClient {
	
	@GetMapping("/api/v1/doctor/check-doctor/{doctorId}")
	ApiResponse<Boolean> checkDoctorByDoctorId(@PathVariable("doctorId") Long doctorId);
	
	@GetMapping("/api/v1/doctor/{doctorId}")
	ApiResponse<DoctorDto> getDoctorByDoctorId(@PathVariable("doctorId") Long doctorId);
	
}
