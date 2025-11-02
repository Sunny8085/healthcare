package com.healthcare.consultation_service.controller;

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

import com.healthcare.consultation_service.dto.ApiResponse;
import com.healthcare.consultation_service.dto.ConsultDiagnosisDto;
import com.healthcare.consultation_service.model.ConsultDiagnosis;
import com.healthcare.consultation_service.service.ConsultDiagnosisService;

@RestController
@RequestMapping("/api/v1/consultation/diagnosis")
public class ConsultDiagnosisConroller {
	
	@Autowired private ConsultDiagnosisService diagoService;
	private static final Logger logger = LogManager.getLogger(ConsultDiagnosisConroller.class);
	
	@GetMapping("{diagnosisId}")
	public ResponseEntity<ApiResponse<ConsultDiagnosis>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("diagnosisId") Long diagnosisId){
		logger.info("Controller - Received request to get ConsultDiagnosis diagnosisId: {} correlationId : {}", diagnosisId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(diagoService.getDetails(diagnosisId),
				"Successfully fetched diagnosis Details", true), HttpStatus.OK);
	}
	
	@PostMapping("{consultationId}")
	public ResponseEntity<ApiResponse<ConsultDiagnosis>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId,
			@RequestBody ConsultDiagnosisDto diagnosis){
		logger.info("Controller - Received request to add ConsultDiagnosis consultationId: {} JSON: {} correlationId : {}", consultationId, diagnosis, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(diagoService.addDetails(consultationId, diagnosis),
				"Successfully added diagnosis Details", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{diagnosisId}")
	public ResponseEntity<ApiResponse<ConsultDiagnosis>> updateDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("diagnosisId") Long diagnosisId,
			@RequestBody ConsultDiagnosisDto diagnosis){
		logger.info("Controller - Received request to update ConsultDiagnosis diagnosisId: {} JSON: {} correlationId : {}", diagnosisId, diagnosis, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(diagoService.updateDetails(diagnosisId, diagnosis),
				"Successfully updated diagnosis Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("{diagnosisId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("diagnosisId") Long diagnosisId){
		logger.info("Controller - Received request to delete ConsultDiagnosis diagnosisId: {} correlationId : {}", diagnosisId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(diagoService.deleteDetails(diagnosisId),
				"Successfully deleted diagnosis Details", true), HttpStatus.OK);
	}
	
}













