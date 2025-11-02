package com.healthcare.doctor_service.controller;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.doctor_service.dto.ApiResponse;
import com.healthcare.doctor_service.model.DoctorSchedule;
import com.healthcare.doctor_service.service.DoctorScheduleService;

@RestController
@RequestMapping("/api/v1/doctor-schedule")
public class DoctorScheduleController {
	
	private static final Logger logger = LogManager.getLogger(DoctorScheduleController.class);
	@Autowired private DoctorScheduleService doctorSchedule;
	
	@DeleteMapping("/{scheduleId}")
	public ResponseEntity<ApiResponse<String>> deleteSchedule(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("scheduleId") Long scheduleId){
		logger.info("Controller - Received request to delete DoctorSchedule : {} correlationId : {}", scheduleId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorSchedule.deleteSechdule(scheduleId), "Delete Sucessfully", true), HttpStatus.OK);
	}
	
	@PatchMapping("/{scheduleId}")
	public ResponseEntity<ApiResponse<DoctorSchedule>> updateSchedule(
		@RequestHeader("healthcare-correlation-id") String correlationId,
		@PathVariable("scheduleId") Long scheduleId, @RequestBody Map<String,Object> updated){
		logger.info("Controller - Received request to update DoctorSchedule scheduleId : {}, record : {} correlationId : {}", scheduleId, updated, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorSchedule.updateSchedule(scheduleId, updated), "Scheduled Update Sucessfully", true), HttpStatus.OK);
	}
	
}








