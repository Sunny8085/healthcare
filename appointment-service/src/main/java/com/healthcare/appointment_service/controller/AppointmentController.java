package com.healthcare.appointment_service.controller;

import java.time.LocalDate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.appointment_service.dto.ApiResponse;
import com.healthcare.appointment_service.model.Appointment;
import com.healthcare.appointment_service.service.AppointmentService;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {
	
	@Autowired private AppointmentService appService;
	private static final Logger logger = LogManager.getLogger(AppointmentController.class);
	
	@GetMapping("/slot-booked/{doctorId}")
	public ResponseEntity<ApiResponse<Boolean>> checkDoctorByDoctorId(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("doctorId") Long doctorId){
		logger.info("Controller - Received request to check Doctor Appoitment : {} correlationId : {}", doctorId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				appService.checkAppointmentByDoctorId(doctorId),"Successfully fetched the doctor",true), HttpStatus.OK);
	}
	
	@GetMapping("/{slotId}")
	public ResponseEntity<ApiResponse<Appointment>> getAppointment(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("slotId") Long slotId){
		logger.info("Controller - Received request to get Appoitment id : {} correlationId : {}", slotId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				appService.getAppointment(slotId),
				"Successfully fetched appointment details", true), HttpStatus.OK);
	}
	
	@GetMapping("/search-appointment")
	public ResponseEntity<ApiResponse<Page<Appointment>>> searchAppointment(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam(value = "patientId", required = false) Long patientId, 
			@RequestParam(value = "doctorId", required = false) Long doctorId,
			@RequestParam(value = "day", required = false) String day, 
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@RequestParam(value = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
			@RequestParam(defaultValue = "0", value = "page") Integer page,
			@RequestParam(defaultValue = "10", value = "size") Integer size,
			@RequestParam(defaultValue = "desc", value = "sortDir") String sortDir
			){
		
		logger.info("Controller - Received request to filter Appoitment by : "
				+ "{} | {} | {} | {} | {} | {} correlationId : {}", patientId, doctorId, day, status, startDate, endDate, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				appService.filterAppointment(patientId, doctorId, day, status, startDate, endDate, page, size, sortDir)
				, "Successfully search appointment", true), HttpStatus.OK);
	}
	
	@PatchMapping("/book-slot")
	public ResponseEntity<ApiResponse<Appointment>> bookSlot(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam(value = "slotId", required = true) Long slotId,
			@RequestParam(value = "doctorId", required = true) Long doctorId,
			@RequestParam(value = "patientId", required = true) Long patientId
			){
		logger.info("Controller - Received request to book slot : {} | {} | {} correlationId : {}", slotId, doctorId, patientId, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				appService.bookSlot(slotId, doctorId, patientId), "Successfully book slot", true), HttpStatus.OK);
	}
	
	@PatchMapping("/update-status")
	public ResponseEntity<ApiResponse<Appointment>> updateSlot(
			@RequestHeader("healthcare-correlation-id") String correlationId,
			@RequestParam(value = "slotId", required = true) Long slotId,
			@RequestParam(value = "status", required = true) String status
			){
		logger.info("Controller - Received request to update slot : {} | {} correlationId : {}", slotId, status, correlationId);
		return new ResponseEntity<>(new ApiResponse<>(
				appService.updateSlot(slotId, status), "Slot update successfully", true), HttpStatus.OK);
	}
	
}






