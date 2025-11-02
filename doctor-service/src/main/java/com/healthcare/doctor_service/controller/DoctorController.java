package com.healthcare.doctor_service.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.doctor_service.dto.ApiResponse;
import com.healthcare.doctor_service.dto.DoctorDTO;
import com.healthcare.doctor_service.model.Doctor;
import com.healthcare.doctor_service.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {
	
	private static final Logger logger = LogManager.getLogger(DoctorController.class);
	@Autowired private DoctorService doctorService;
	
	@GetMapping("/{doctorId}")
	public ResponseEntity<ApiResponse<Doctor>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId){
		logger.info("Controller - Received request to fetch Doctor : {}", doctorId);
		
		Optional<Doctor> doctor = doctorService.getDoctor(doctorId);
		String message = doctor.isPresent() ? "Doctor found successfully" : "Doctor not found";
		
		logger.info("Controller - Received doctor record : {} correlationId : {}", doctor.get(), correlationId);
		return new ResponseEntity<>(new ApiResponse<>(doctor.get(), message, true),HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Doctor>> addDoctor(@RequestHeader("healthcare-correlation-id") String correlationId,
			@Valid @RequestBody DoctorDTO doctordto){
		logger.info("Controller - Received request to add Doctor : {} correlationId : {}", doctordto, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.addDoctorDetails(doctordto), "Doctor Added successfully", true),HttpStatus.CREATED);
	}
	
	@PutMapping
	public ResponseEntity<ApiResponse<Doctor>> editDoctor(@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestBody Doctor doctor){
		logger.info("Controller - Received request to update Doctor : {} correlationId : {}", doctor, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.editDoctor(doctor), "Doctor Edit Sucessfully", true), HttpStatus.OK);
	}
	
	@DeleteMapping("/{doctorId}")
	public ResponseEntity<ApiResponse<String>> deleteDoctor(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId){
		logger.info("Controller - Received request to delete Doctor : {} correlationId : {}", doctorId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.deleteDocotr(doctorId), "Doctor Delete Sucessfully", true), HttpStatus.OK);
	}
	
	@GetMapping("/filter-doctor")
	public ResponseEntity<ApiResponse<List<Doctor>>> filterDoctor(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam(name = "specialization", required = false) String specialization,
			@RequestParam(name = "location", required = false) String location,
			@RequestParam(name = "available", required = false) Boolean available){
		
		logger.info("Controller - Received request to filter Doctors with specialization: {}, location: {}, available: {} correlationId : {}", specialization, location, available, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.getAllDoctors(specialization, location, available), 
				"Doctor Featch sucessfull", true), HttpStatus.OK);
	}
	
	@PatchMapping("/{doctorId}")
	public ResponseEntity<ApiResponse<Doctor>> partialUpdate(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId, 
			@RequestBody Map<String, Object> updates){
		logger.info("Controller - Received request to partial update doctorId: {}, updates: {} correlationId : {}", doctorId, updates, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.partialUpdate(doctorId, updates), "Doctor recored update sucessfully",true), HttpStatus.OK); 
	}
	
	@GetMapping("/check-doctor/{doctorId}")
	public ResponseEntity<ApiResponse<Boolean>> checkDoctor(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId){
		logger.info("Controller - Received request to check Doctor : {} correlationId : {}", doctorId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				doctorService.checkdoctor(doctorId), "Doctor check completed", true), HttpStatus.OK);
	}
	
}








