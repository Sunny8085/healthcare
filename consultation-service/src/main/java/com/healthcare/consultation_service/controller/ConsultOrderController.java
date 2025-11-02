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
import com.healthcare.consultation_service.dto.ConsultOrderDto;
import com.healthcare.consultation_service.model.ConsultOrder;
import com.healthcare.consultation_service.service.ConsultOrderService;

@RestController
@RequestMapping("/api/v1/consultation/order")
public class ConsultOrderController {
	
	@Autowired private ConsultOrderService orderService;
	private static final Logger logger = LogManager.getLogger(ConsultOrderController.class);
	
	@GetMapping("{orderId}")
	public ResponseEntity<ApiResponse<ConsultOrder>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("orderId") Long orderId){
		
		logger.info("Controller - Received request to add ConsultOrder orderId: {} correlationId : {}", orderId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(orderService.getDetail(orderId),
				"Successfully fetched ConsultOrder Details", true), HttpStatus.OK);
	}
	
	@PostMapping("{consultationId}")
	public ResponseEntity<ApiResponse<ConsultOrder>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId,
			@RequestBody ConsultOrderDto order){
		
		logger.info("Controller - Received request to add ConsultOrder consultationId: {} JSON: {} correlationId : {}", consultationId, order, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(orderService.addDetail(consultationId ,order),
				"Successfully added ConsultOrder Details", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{orderId}")
	public ResponseEntity<ApiResponse<ConsultOrder>> updateDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("orderId") Long orderId,
			@RequestBody ConsultOrderDto order){
		
		logger.info("Controller - Received request to Update ConsultOrder orderId: {} JSON: {} correlationId : {}", orderId, order, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(orderService.updateDetail(orderId, order),
				"Successfully update ConsultOrder Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("{orderId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("orderId") Long orderId){
		
		logger.info("Controller - Received request to delete ConsultOrder orderId: {} correlationId : {}", orderId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(orderService.deleteDetail(orderId),
				"Successfully deleted ConsultOrder Details", true), HttpStatus.OK);
	}
	
	
}












