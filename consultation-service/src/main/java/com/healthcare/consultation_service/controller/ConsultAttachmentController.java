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
import com.healthcare.consultation_service.dto.ConsultAttachmentDto;
import com.healthcare.consultation_service.model.ConsultAttachment;
import com.healthcare.consultation_service.service.ConsultAttachmentService;

@RestController
@RequestMapping("/api/v1/consultation/attachment")
public class ConsultAttachmentController {
	
	@Autowired private ConsultAttachmentService attachService;
	private static final Logger logger = LogManager.getLogger(ConsultAttachmentController.class);
	
	@GetMapping("{attachmentId}")
	public ResponseEntity<ApiResponse<ConsultAttachment>> getDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("attachmentId") Long attachmentId){
		
		logger.info("Controller - Received request to get ConsultAttachment attachmentId: {} correlationId : {}", attachmentId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(attachService.getDetails(attachmentId),
				"Successfully fetched the Attachment Details", true), HttpStatus.OK);
	}
	
	@PostMapping("{consultationId}")
	public ResponseEntity<ApiResponse<ConsultAttachment>> addDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId, 
			@RequestBody ConsultAttachmentDto attachment){
		
		logger.info("Controller - Received request to add ConsultAttachment consultationId: {} JSON: {} correlationId : {}", consultationId, attachment, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(attachService.addDetails(consultationId, attachment),
				"Successfully added the Attachment Details", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{attachmentId}")
	public ResponseEntity<ApiResponse<ConsultAttachment>> updateDetails(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("attachmentId") Long attachmentId,
			@RequestBody ConsultAttachmentDto attachment){
		
		logger.info("Controller - Received request to update ConsultAttachment attachmentId: {} JSON: {} correlationId : {}", attachmentId, attachment, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(attachService.updateDetails(attachmentId, attachment),
				"Successfully updated the Attachment Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("{attachmentId}")
	public ResponseEntity<ApiResponse<String>> deleteDetails(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("attachmentId") Long attachmentId){
		
		logger.info("Controller - Received request to delete ConsultAttachment attachmentId: {} correlationId : {}", attachmentId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(attachService.deleteDetails(attachmentId),
				"Successfully deleted Attachment Details", true), HttpStatus.OK);
	}
	
}














