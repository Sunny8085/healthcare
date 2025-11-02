package com.healthcare.consultation_service.controller;

import java.util.Map;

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

import com.healthcare.consultation_service.dto.ApiResponse;
import com.healthcare.consultation_service.dto.ConsultationDto;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.service.ConsultationService;

@RestController
@RequestMapping("/api/v1/consultation")
public class ConsultationController {
	
	@Autowired private ConsultationService consultationService;
	private static final Logger logger = LogManager.getLogger(ConsultationController.class);
	
	@PostMapping("/approve-consult")
	public ResponseEntity<ApiResponse<Consultation>> approveConsultation(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam("slotId") Long slotId, @RequestParam("roomId") Long roomId){
		logger.info("Controller - Received request to add approve-consult slotId: {} roomId: {} correlationId : {}", slotId, roomId, correlationId);
		
		return new ResponseEntity<>(new ApiResponse<>(consultationService.approveConsult(slotId, roomId), 
				"Successfully approve Consultation", true), HttpStatus.CREATED);
	}
	
	@GetMapping("/{consultationId}")
	public ResponseEntity<ApiResponse<Consultation>> getConsultation(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId){
		
		logger.info("Controller - Received request to get Consultation ID: {} correlationId : {}", consultationId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				consultationService.getConsultationDetails(consultationId), 
				"Successfully fetched the Consultation Details", true), HttpStatus.OK);
	}
	
	@PutMapping("/{consultationId}")
	public ResponseEntity<ApiResponse<Consultation>> updateConsultation(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId, 
			@RequestBody ConsultationDto consultation){
		
		logger.info("Controller - Received request to update Consultation consult ID: {} Consult JSON: {} correlationId {}", consultationId, consultation, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				consultationService.updateConsultationDetails(consultationId, consultation),
				"Successfully update the Consultation Details", true), HttpStatus.CREATED);
	}
	
	@PatchMapping("/{consultationId}")
	public ResponseEntity<ApiResponse<Consultation>> partialUpdateConsultation(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId, 
			@RequestBody Map<String, Object> updates){
		
		logger.info("Controller - Received request to partial update consultationId: {} JSON: {} correlationId : {}", consultationId, updates, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				consultationService.partialUpdaet(consultationId, updates), 
				"Successfully update the Consultation Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("/{consultationId}")
	public ResponseEntity<ApiResponse<String>> deleteConsultation(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId){
		
		logger.info("Controller - Received request to delete Consultation consultationId {} correlationId : {}", consultationId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				consultationService.deleteConsultation(consultationId),
				"Successfully delete the Consultation Details", true), HttpStatus.OK);
	}
	
	
	@PutMapping("/{consultationId}/end")
	public ResponseEntity<ApiResponse<Consultation>> endConsultation(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId){
		
		logger.info("Controller - Received request to end Consultation ID: {} correlationId : {}", consultationId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				consultationService.endConsultationDetails(consultationId), 
				"Successfully fetched the Consultation Details", true), HttpStatus.OK);
	}
	
	@GetMapping("/check-consult")
	public ResponseEntity<ApiResponse<Boolean>> checkConsult(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam("consultationId") Long consultationId,
			@RequestParam("patientId") Long patientId,
			@RequestParam("doctorId") Long doctorId){
		
		logger.info("Controller - Received request to check Consult ID: {} patientId: {} doctorID: {} correlationId : {}", consultationId, patientId, doctorId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(consultationService.checkConsult(consultationId, patientId, doctorId),
				"Successfully check Consultation status", true), HttpStatus.OK);
	}
	
}














