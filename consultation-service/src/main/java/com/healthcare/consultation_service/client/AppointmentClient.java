package com.healthcare.consultation_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.consultation_service.dto.ApiResponse;
import com.healthcare.consultation_service.dto.AppointmentDto;

@FeignClient("appointment-service")
public interface AppointmentClient {
	
	@GetMapping("api/v1/appointment/{slotId}")
	ApiResponse<AppointmentDto> getAppointment(@PathVariable("slotId") Long slotId);
	
}



