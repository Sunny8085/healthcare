package com.healthcare.appointment_service.serviceImpl;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.appointment_service.dto.DoctorDto;
import com.healthcare.appointment_service.dto.DoctorUpdatedEvent;
import com.healthcare.appointment_service.exception.ConflictException;
import com.healthcare.appointment_service.service.AppointmentService;

@Service
public class KafkaConsumerService {
	
	@Autowired private ObjectMapper objectMapper;
    @Autowired private AppointmentService appointmentService;
	private static final Logger logger = LogManager.getLogger(KafkaConsumerService.class);
    
    @KafkaListener(topics = "doctor-appointment", groupId = "appointment-group")
    public void handleNewAppointment(String message) {
        try {
        	DoctorDto appointment = objectMapper.readValue(message, DoctorDto.class);
        	appointmentService.generateAndStoreSlots(appointment);
        } catch (JsonProcessingException e) {
        	logger.error("Exception while deserializing data", e);
        	throw new ConflictException("Invalid jason format");
        }catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
    }

    @KafkaListener(topics = "doctor-delete-appointment", groupId = "appointment-group")
    public void handleDeleteAppointment(String message) {
    	try {
    	    Map<String, String> deleteEvent = objectMapper.readValue(message, new TypeReference<Map<String, String>>() {});
    	    String eventId = deleteEvent.get("doctorId");
    	    appointmentService.deleteStoredSlots(eventId);
    	} catch (JsonProcessingException e) {
    	    logger.error("Failed to deserialize delete event message: {}", message, e);
    	    throw new ConflictException("Invalid jason format");
    	}catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
            
    }
    
    @KafkaListener(topics = "doctor-updated-appointment", groupId = "appointment-group")
    public void handleUpdateAppointment(String message) {
    	try {
    	    DoctorUpdatedEvent doctor = objectMapper.readValue(message, DoctorUpdatedEvent.class);
    	    appointmentService.editStoredSlots(doctor);
    	} catch (JsonProcessingException e) {
    	    logger.error("Failed to deserialize delete event message: {}", message, e);
    	    throw new ConflictException("Invalid jason format");
    	}catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
            
    }
    
    @KafkaListener(topics = "schedule-deleted-appointment", groupId = "appointment-group")
    public void handleDeleteSchedule(String message) {
    	try {
    		Map<String, String> deleteEvent = objectMapper.readValue(message, new TypeReference<Map<String, String>>() {});
    	    String scheduleId = deleteEvent.get("scheduleId");
    	    appointmentService.deleteStoredSchedulSlots(Long.parseLong(scheduleId));
    	} catch (JsonProcessingException e) {
    	    logger.error("Failed to deserialize delete event message: {}", message, e);
    	    throw new ConflictException("Invalid jason format");
    	}catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
            
    }
    
    @KafkaListener(topics = "schedule-changed-appointment", groupId = "appointment-group")
    public void handleUpdateSchedule(String message) {
    	try {
    	    DoctorUpdatedEvent doctor = objectMapper.readValue(message, DoctorUpdatedEvent.class);
    	    appointmentService.editStoredSchedulSlots(doctor);
    	} catch (JsonProcessingException e) {
    	    logger.error("Failed to deserialize delete event message: {}", message, e);
    	    throw new ConflictException("Invalid jason format");
    	}catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
            
    }
    
}







