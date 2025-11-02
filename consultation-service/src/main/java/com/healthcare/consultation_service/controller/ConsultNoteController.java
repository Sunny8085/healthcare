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
import com.healthcare.consultation_service.dto.ConsultNoteDto;
import com.healthcare.consultation_service.model.ConsultNote;
import com.healthcare.consultation_service.service.ConsultNoteService;

@RestController
@RequestMapping("/api/v1/consultation/note")
public class ConsultNoteController {
	
	@Autowired private ConsultNoteService noteService;
	private static final Logger logger = LogManager.getLogger(ConsultNoteController.class);
	
	@GetMapping("{noteId}")
	public ResponseEntity<ApiResponse<ConsultNote>> getNotes(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("noteId") Long noteId){
		
		logger.info("Controller - Received request to add ConsultNote noteId: {} correlationId : {}", noteId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(noteService.getNotes(noteId),
				"Successfully fetched note Details", true), HttpStatus.OK);
	}
	
	@PostMapping("{consultationId}")
	public ResponseEntity<ApiResponse<ConsultNote>> addNotes(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("consultationId") Long consultationId,
			@RequestBody ConsultNoteDto note){
		
		logger.info("Controller - Received request to add ConsultNote consultationId: {} JSON: {} correlationId : {}", consultationId, note, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(noteService.addNotes(consultationId, note),
				"Successfully add note Details", true), HttpStatus.CREATED);
	}
	
	@PutMapping("{noteId}")
	public ResponseEntity<ApiResponse<ConsultNote>> updateNotes(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("noteId") Long noteId,
			@RequestBody ConsultNoteDto note){
		
		logger.info("Controller - Received request to update ConsultNote noteId: {} JSON: {} correlationId : {}", noteId, note, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(noteService.updateNotes(noteId, note),
				"Successfully updated note Details", true), HttpStatus.OK);
	}
	
	@DeleteMapping("{noteId}")
	public ResponseEntity<ApiResponse<String>> deleteNotes(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("noteId") Long noteId){
		
		logger.info("Controller - Received request to delete ConsultNote noteId: {} correlationId : {}", noteId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(noteService.deleteNotes(noteId),
				"Successfully deleted note Details", true), HttpStatus.OK);
	}
	
}















