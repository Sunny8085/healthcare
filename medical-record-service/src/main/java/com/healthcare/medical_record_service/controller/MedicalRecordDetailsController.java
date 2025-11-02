package com.healthcare.medical_record_service.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.medical_record_service.dto.ApiResponse;
import com.healthcare.medical_record_service.dto.MedicalRecordDetailsDto;
import com.healthcare.medical_record_service.model.MedicalRecordDetail;
import com.healthcare.medical_record_service.service.MedicalRecordDetailsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/medical/details")
public class MedicalRecordDetailsController {
	
	@Autowired private MedicalRecordDetailsService medicalDetailsService;
	private static final Logger logger = LogManager.getLogger(MedicalRecordDetailsController.class);
	
	@GetMapping("/{detailId}")
	public ResponseEntity<ApiResponse<MedicalRecordDetail>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("detailId") Long detailId){
		logger.info("Controller - Received request to get details : {} correlationId : {}", detailId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalDetailsService.getDetails(detailId), "Successfully featch record", true), HttpStatus.OK);
	}
	
	@PostMapping("/{recordId}")
	public ResponseEntity<ApiResponse<MedicalRecordDetail>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("recordId") Long recordId,
			@Valid @RequestBody MedicalRecordDetailsDto details){
		logger.info("Controller - Received request to add recordId : {} details : {} correlationId : {}", recordId, details, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalDetailsService.addDetails(recordId, details),
				"Successfully added record", true), HttpStatus.CREATED);
	}
	
	@PutMapping("/{detailId}")
	public ResponseEntity<ApiResponse<MedicalRecordDetail>> updateDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("detailId") Long detailId,
			@Valid @RequestBody MedicalRecordDetailsDto details){
		logger.info("Controller - Received request to add detailId : {} details : {} correlationId : {}", detailId, details, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalDetailsService.updateDetails(detailId, details),
				"Successfully update record", true), HttpStatus.OK);
	}
	
	@DeleteMapping("/{detailId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("detailId") Long detailId){
		logger.info("Controller - Received request to add detailId : {} correlationId : {}", detailId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalDetailsService.deleteDetails(detailId),
				"Successfully delete record", true), HttpStatus.OK);
	}
	
}
