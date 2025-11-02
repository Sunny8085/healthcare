package com.healthcare.medical_record_service.kafka;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.medical_record_service.dto.ConsultationDto;
import com.healthcare.medical_record_service.exceptionhandler.ConflictException;
import com.healthcare.medical_record_service.service.MedicalRecordService;

@Service
public class KafkaConsumerService {
	
	@Autowired private ObjectMapper objectMapper;
	@Autowired private MedicalRecordService medicalService;
	private static final Logger logger = LogManager.getLogger(KafkaConsumerService.class);
	
	@KafkaListener(topics = "doctor-consult-conplete", groupId = "consult-group")
	public void handleNewAppointment(String message) {
		try {
			ConsultationDto consult = objectMapper.readValue(message, ConsultationDto.class);
        	medicalService.generateAndStoreSlots(consult);
        } catch (JsonProcessingException e) {
        	logger.error("Exception while deserializing data", e);
        	throw new ConflictException("Invalid jason format");
        }catch (Exception e) {
            logger.error("Unexpected error while handling appointment", e);
        }
	}
	
}
