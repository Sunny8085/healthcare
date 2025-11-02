package com.healthcare.patient_service.controller;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.patient_service.dto.ApiResponse;
import com.healthcare.patient_service.dto.PatientDTO;
import com.healthcare.patient_service.model.Patient;
import com.healthcare.patient_service.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/patient")
public class PatientController {
	
	@Autowired private PatientService patientService;
	private static final Logger logger = LogManager.getLogger(PatientController.class);
	
	@GetMapping("/{patientId}")
	public ResponseEntity<ApiResponse<Patient>> getPatientDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("patientId") Long patientId){
		logger.info("Controller - Received request to fetch patient : {} correlationId : {}", patientId, correlationId);
		Optional<Patient> patient = patientService.getDetails(patientId);
		String message = patient.isPresent() ? "Patient found successfully" : "Patient not found";
		return new ResponseEntity<>(new ApiResponse<>(patient.get(), message, true),HttpStatus.CREATED);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Patient>> addPatientDatils(@RequestHeader("healthcare-correlation-id") String correlationId,
			@Valid @RequestBody PatientDTO patient){
		logger.info("Controller - Received request to add patient : {} correlationId : {}", patient, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
					patientService.addPatient(patient), "Patient Save Successfully", true), HttpStatus.CREATED);
	}
	
	@PutMapping
	public ResponseEntity<ApiResponse<Patient>> editPatientDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestBody Patient patient){
		logger.info("Controller - Received request to edit patient : {} correlationId : {}", patient, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
					patientService.editPatient(patient),"Patient update Successfully" , true), HttpStatus.OK);
	}
	
	@GetMapping("/check-patient/{patientId}")
	public ResponseEntity<ApiResponse<Boolean>> checkPatient(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("patientId") Long patientId){
		logger.info("Controller - Received request to check patient by ID: {} correlationId : {}", patientId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				patientService.checkPatient(patientId), "Patient Check Succesfully", true), HttpStatus.OK);
	}
	
	
}














