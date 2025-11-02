package com.healthcare.patient_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.patient_service.dto.ApiResponse;

@FeignClient(name = "user-service")
public interface UserClient {
	
	@GetMapping("/api/v1/user/check-user/{userId}")
	ApiResponse<Boolean> checkUserByUserId(@PathVariable("userId") Long userId);
	
}
