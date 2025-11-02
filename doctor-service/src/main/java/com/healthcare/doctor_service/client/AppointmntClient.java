package com.healthcare.doctor_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.doctor_service.dto.ApiResponse;

@FeignClient(name = "appointment-service")
public interface AppointmntClient {
	
	@GetMapping("api/v1/appointment/slot-booked/{doctorId}")
	ApiResponse<Boolean> checkAppointmentByDoctorId(@PathVariable("doctorId") Long doctorId);
	
}
