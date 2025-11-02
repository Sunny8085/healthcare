package com.healthcare.pharmacy_service.controller;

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

import com.healthcare.pharmacy_service.dto.ApiResponse;
import com.healthcare.pharmacy_service.dto.PharmacyPrescriptionDto;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;
import com.healthcare.pharmacy_service.service.PharmacyPrescriptionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/pharmacy/prescription")
public class PharmacyPrescriptionController {
	
	@Autowired private PharmacyPrescriptionService prescService;
	
	@GetMapping("/{prescriptionId}")
	public ResponseEntity<ApiResponse<PharmacyPrescription>> getByPrescription(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.getPrescription(prescriptionId), 
				"Successfully fetched the prescription", true), HttpStatus.OK);
	}
	
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<ApiResponse<PharmacyPrescription>> getByPatient(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("patientId") Long patientId){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.getPatient(patientId), 
				"Successfully fetched the prescription", true), HttpStatus.OK);
	}
	
	@GetMapping("/doctor/{doctorId}")
	public ResponseEntity<ApiResponse<PharmacyPrescription>> getByDoctor(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.getDoctor(doctorId), 
				"Successfully fetched the prescription", true), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<PharmacyPrescription>> addPrescription(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@Valid @RequestBody PharmacyPrescriptionDto pharma){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.addPrescription(pharma), 
				"Successfully add the prescription", true), HttpStatus.CREATED);
	}
	
	@PutMapping("/{prescriptionId}")
	public ResponseEntity<ApiResponse<PharmacyPrescription>> updatePrescription(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId,
			@Valid @RequestBody PharmacyPrescriptionDto pharma){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.updatePrescription(prescriptionId, pharma), 
				"Successfully update the prescription", true), HttpStatus.OK);
	}
	
	@DeleteMapping("/{prescriptionId}")
	public ResponseEntity<ApiResponse<String>> deletePrescription(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId){
		
		return new ResponseEntity<>(new ApiResponse<>(prescService.deletePrescription(prescriptionId), 
				"Successfully delete the prescription", true), HttpStatus.OK);
	}
	
	
}









