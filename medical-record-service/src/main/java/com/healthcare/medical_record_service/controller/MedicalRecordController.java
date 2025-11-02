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
import com.healthcare.medical_record_service.dto.MedicalRecordDto;
import com.healthcare.medical_record_service.model.MedicalRecord;
import com.healthcare.medical_record_service.service.MedicalRecordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/medical/record")
public class MedicalRecordController {
	
	@Autowired private MedicalRecordService medicalRecordService;
	private static final Logger logger = LogManager.getLogger(MedicalRecordController.class);
	
	@PostMapping
	public ResponseEntity<ApiResponse<MedicalRecord>> addMedicalRecord(@RequestHeader("healthcare-correlation-id") String correlationId,
			@Valid @RequestBody MedicalRecordDto medicalRecord){
		logger.info("Controller - Received request to add MedicalRecord : {} correlationId : {}", medicalRecord, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalRecordService.addMediacalRecord(medicalRecord)
				, "Successfully Added medical record", true), HttpStatus.CREATED);
	}
	
	@GetMapping("{recordId}")
	public ResponseEntity<ApiResponse<MedicalRecord>> getMedicalRecord(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("recordId") Long recordId){
		logger.info("Controller - Received request to get MedicalRecord by ID: {} correlationId : {}", recordId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalRecordService.getMediacalRecord(recordId),
				"Successfully featch medical record", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{recordId}")
	public ResponseEntity<ApiResponse<MedicalRecord>> updateMedicalRecord(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("recordId") Long recordId,
			@RequestBody MedicalRecordDto medicalRecord){
		logger.info("Controller - Received request to update MedicalRecord by ID: {} record: {} correlationId : {}", recordId, medicalRecord, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalRecordService.updateMediacalRecord(recordId, medicalRecord),
				"Successfully update medical record", true), HttpStatus.CREATED);
	}
	
	@DeleteMapping("{recordId}")
	public ResponseEntity<ApiResponse<String>> deleteMedicalRecord(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("recordId") Long recordId){
		logger.info("Controller - Received request to delete MedicalRecord by ID: {}, correlationId : {} ", recordId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				medicalRecordService.deleteMediacalRecord(recordId), 
				"Medical record delete", true), HttpStatus.CREATED);
	}
	
}





