package com.healthcare.pharmacy_service.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.pharmacy_service.dto.ApiResponse;
import com.healthcare.pharmacy_service.dto.PharmacyDispenseItemDto;
import com.healthcare.pharmacy_service.model.PharmacyDispenseItem;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;
import com.healthcare.pharmacy_service.service.PharmacyDispenseService;

@RestController
@RequestMapping("/api/v1/pharmacy/dispense")
public class PharmacyDispenseItemController {
	
	@Autowired private PharmacyDispenseService dispenceService;
	
	@GetMapping("/{dispenseItemId}")
	public ResponseEntity<ApiResponse<PharmacyDispenseItem>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("dispenseItemId") Long dispenseItemId){
		
		return new ResponseEntity<>(new ApiResponse<>(dispenceService.getDetails(dispenseItemId),
				"Successfully fetched the prescription dispense", true), HttpStatus.OK);
	}
	
	@PostMapping("/{prescriptionId}")
	public ResponseEntity<ApiResponse<PharmacyPrescription>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("prescriptionId") Long prescriptionId,
			@RequestBody PharmacyDispenseItemDto dispense){
		
		return new ResponseEntity<>(new ApiResponse<>(dispenceService.addDetails(prescriptionId, dispense),
				"Successfully add the prescription dispense", true), HttpStatus.CREATED);
	}
	
	@PatchMapping("/{dispenseItemId}")
	public ResponseEntity<ApiResponse<PharmacyDispenseItem>> partialUpdate(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("dispenseItemId") Long dispenseItemId,
			@RequestBody Map<String, Object> dispense){
		
		return new ResponseEntity<>(new ApiResponse<>(dispenceService.partialUpdate(dispenseItemId, dispense),
				"Successfully update the prescription dispense", true), HttpStatus.OK);
	}
	
	@DeleteMapping("/{dispenseItemId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("dispenseItemId") Long dispenseItemId){
		
		return new ResponseEntity<>(new ApiResponse<>(dispenceService.deleteDetails(dispenseItemId),
				"Successfully deleted the prescription dispense", true), HttpStatus.OK);
	}
}












