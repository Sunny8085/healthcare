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
import com.healthcare.consultation_service.dto.PrescriptionDto;
import com.healthcare.consultation_service.model.Prescription;
import com.healthcare.consultation_service.service.PrescriptionService;

@RestController
@RequestMapping("/api/v1/consultation/prescription")
public class PrescriptionController {
	
	@Autowired  private PrescriptionService prescriptionService;
	private static final Logger logger = LogManager.getLogger(PrescriptionController.class);
	
	@GetMapping("{prescriptionId}")
	public ResponseEntity<ApiResponse<Prescription>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId){
		
		logger.info("Controller - Received request to add Prescription prescriptionId: {} correlationId : {}", prescriptionId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(prescriptionService.getDetails(prescriptionId),
				"Successfully fetched prescription Details", true), HttpStatus.OK);
	}
	
	@PostMapping("{consultationId}")
	public ResponseEntity<ApiResponse<Prescription>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId,
			@RequestBody PrescriptionDto prescription){
		
		logger.info("Controller - Received request to add Prescription consultationId: {} JSON: {} correlationId : {}", consultationId, prescription, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(prescriptionService.addDetails(consultationId, prescription),
				"Successfully fetched prescription Details", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{prescriptionId}")
	public ResponseEntity<ApiResponse<Prescription>> updateDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId,
			@RequestBody PrescriptionDto prescription){
		
		logger.info("Controller - Received request to add Prescription prescriptionId: {} JSON: {} correlationId : {}", prescriptionId, prescription, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(prescriptionService.updateDetails(prescriptionId, prescription),
				"Successfully fetched prescription Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("{prescriptionId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId){
		
		logger.info("Controller - Received request to delete Prescription prescriptionId: {} correlationId : {}", prescriptionId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(prescriptionService.deleteDetails(prescriptionId),
				"Successfully deleted prescription Details", true), HttpStatus.OK);
	}
	
}







