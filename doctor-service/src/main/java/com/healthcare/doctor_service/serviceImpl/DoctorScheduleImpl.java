package com.healthcare.doctor_service.serviceImpl;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.doctor_service.dto.DoctorUpdatedEvent;
import com.healthcare.doctor_service.enums.Day;
import com.healthcare.doctor_service.exception.NotFoundException;
import com.healthcare.doctor_service.kafka.KafkaProducerService;
import com.healthcare.doctor_service.model.DoctorSchedule;
import com.healthcare.doctor_service.repository.DoctorScheduleRepository;
import com.healthcare.doctor_service.service.DoctorScheduleService;

@Service
public class DoctorScheduleImpl implements DoctorScheduleService{
	
	private static final Logger logger = LogManager.getLogger(DoctorScheduleImpl.class);
	@Autowired private DoctorScheduleRepository scheduleRepo;
	@Autowired private KafkaProducerService producerService;
	@Autowired private ObjectMapper objectMapper;
	
	@Override
	public String deleteSechdule(Long scheduleId) {
		logger.info("Service - Checking details for docotr Sechdule ID: {}", scheduleId);
		
		scheduleRepo.findById(scheduleId)
					.orElseThrow(() -> new NotFoundException("Schedule not found"));
		logger.info("Service - Calling delete method for docotr Sechdule ID: {}", scheduleId);
		scheduleRepo.deleteById(scheduleId);
		
		try {
			Map<String, String> deleteEvent = new HashMap<>();
	    	deleteEvent.put("doctorId", scheduleId.toString());
	    	deleteEvent.put("timestamp", LocalDateTime.now().toString());
	    	String feedbackJson = null;
			logger.info("Prepraing JSON object for Kafka");
			feedbackJson = objectMapper.writeValueAsString(deleteEvent);
			
			logger.info("Calling Kafka Producer Service: {}", feedbackJson);
			producerService.sendMessage("schedule-deleted-appointment", feedbackJson);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
		return "Doctor schedule with ID " + scheduleId + " has been successfully deleted";
	}

	@Override
	public DoctorSchedule updateSchedule(Long scheduleId, Map<String, Object> update) {
		logger.info("Service - Checking details for docotr Sechdule ID: {}", scheduleId);
		DoctorSchedule schedule = scheduleRepo.findById(scheduleId)
					.orElseThrow(() -> new NotFoundException("Scheduled Not found Id - " + scheduleId));
		
		Map<String, Object> changes = new HashMap<>();
		logger.info("Service - Serializing Schedule: {}", schedule);
		update.forEach((k, v)->{
			switch (k) {
				case "day": 
					schedule.setDay(Day.valueOf((String)v));
					changes.put("day", schedule.getDay());
					break;
				case "startTime":
					schedule.setStartTime(LocalTime.parse((String)v));
					changes.put("startTime", schedule.getStartTime());
					break;
				case "endTime":
					schedule.setEndTime(LocalTime.parse((String)v));
					changes.put("endTime", schedule.getEndTime());
					break;
				default:
					throw new NotFoundException("Unexpected value");
			}
		});
		
		
		logger.info("Service - Calling save repository for docotr Sechdule: {}", schedule);
		DoctorSchedule newSchedule = scheduleRepo.save(schedule);
		
		try {
			DoctorUpdatedEvent event = new DoctorUpdatedEvent();
			event.setDoctorId(schedule.getDoctor().getDoctorId());
			event.setUpdatedFields(changes);
	    	String feedbackJson = null;
			logger.info("Prepraing JSON object for Kafka");
			feedbackJson = objectMapper.writeValueAsString(event);
			
			logger.info("Calling Kafka Producer Service: {}", feedbackJson);
			producerService.sendMessage("schedule-changed-appointment", feedbackJson);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
		return newSchedule;
	}
	
	
	
}




