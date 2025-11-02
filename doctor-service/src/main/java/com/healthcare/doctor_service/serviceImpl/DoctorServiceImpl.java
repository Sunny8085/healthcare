package com.healthcare.doctor_service.serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.doctor_service.client.AppointmntClient;
import com.healthcare.doctor_service.client.UserClient;
import com.healthcare.doctor_service.dto.DoctorDTO;
import com.healthcare.doctor_service.dto.DoctorUpdatedEvent;
import com.healthcare.doctor_service.enums.Location;
import com.healthcare.doctor_service.enums.Speciality;
import com.healthcare.doctor_service.exception.ConflictException;
import com.healthcare.doctor_service.exception.FeignExceptionError;
import com.healthcare.doctor_service.exception.NotFoundException;
import com.healthcare.doctor_service.kafka.KafkaProducerService;
import com.healthcare.doctor_service.model.Doctor;
import com.healthcare.doctor_service.model.DoctorSchedule;
import com.healthcare.doctor_service.repository.DoctorRepository;
import com.healthcare.doctor_service.repository.spec.DoctorSpecification;
import com.healthcare.doctor_service.service.DoctorService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;


@Service
public class DoctorServiceImpl implements DoctorService{
	
	@Autowired private UserClient userClient;
	@Autowired private AppointmntClient appointmentclient;
	@Autowired private ObjectMapper objectMapper;
	@Autowired private DoctorRepository doctorRepository;
	@Autowired private KafkaProducerService producerService;
	private static final Logger logger = LogManager.getLogger(DoctorServiceImpl.class);
	
	@Override
	public Optional<Doctor> getDoctor(Long doctorId) {
		return doctorRepository.findById(doctorId);
	}

	@Override
	@Transactional
	@CircuitBreaker(name = "userService", fallbackMethod = "userServiceFallback")
	public Doctor addDoctorDetails(DoctorDTO doctordto) {
		logger.info("Service - Checking details for docotr ID: {}", doctordto);
		
		if(doctorRepository.findByUserId(doctordto.getUserId()).isPresent())
			throw new ConflictException("Doctor with userId " + doctordto.getUserId() + " already exists.");
		
		logger.info("Service - Checking details for userId ID: {}", doctordto);
		if(userClient.checkUserByUserId(doctordto.getUserId()).getData()) {
			logger.info("Service - Calling save method: {}", doctordto);
			Doctor newDoctor = doctorRepository.save(dtoToDoctor(doctordto));
			
			produceDoctorTopic("doctor-appointment", newDoctor);
			return newDoctor;
		}else
			throw new NotFoundException("User not Found ID - "+ doctordto.getUserId());
	}
	
	@Override
	public Doctor editDoctor(Doctor doctor) {
		logger.info("Service - Checking details for docotr: {}", doctor);
		Doctor existDoctor = doctorRepository.findById(doctor.getDoctorId())
					.orElseThrow(()-> new NotFoundException("Doctor Not Found ID - "+doctor.getDoctorId()));
		
		logger.info("Service - JSON parser called for Doctor: {} | {}", doctor, existDoctor);
		String event = produceDoctorUpdateTopic(doctor, existDoctor);
		
		existDoctor.setName(doctor.getName());
		existDoctor.setUserId(doctor.getUserId());
		existDoctor.setSpeciality(doctor.getSpeciality());
		existDoctor.setContact(doctor.getContact());
		existDoctor.setLocation(doctor.getLocation());
		existDoctor.setAvailable(doctor.getAvailable());
	    existDoctor.setExperience(doctor.getExperience());
	    existDoctor.setDuration(doctor.getDuration());
	    
	    if (doctor.getSchedule() != null && !doctor.getSchedule().isEmpty()) {
	    	//clear the existing schedules
	    	logger.info("Service - Clear Doctor Schedule record: {}", existDoctor.getSchedule());
	    	existDoctor.getSchedule().clear();
	    	
	        List<DoctorSchedule> newSchedules = doctor.getSchedule().stream()
	            .map(dto -> {
	                DoctorSchedule schedule = new DoctorSchedule();
	                schedule.setDay(dto.getDay());
	                schedule.setStartTime(dto.getStartTime());
	                schedule.setEndTime(dto.getEndTime());
	                schedule.setDoctor(existDoctor);
	                return schedule;
	            }).collect(Collectors.toList());
	        logger.info("Service - Add new Schedule records: {}", newSchedules);
	        existDoctor.getSchedule().addAll(newSchedules);
	    }
	    logger.info("Service - Update doctor details: {}", existDoctor);
	    
	    Doctor updatedDoctor = doctorRepository.save(existDoctor);
	    
	    logger.info("Service - Calling kafka producer: {}", event);
	    producerService.sendMessage("doctor-updated-appointment", event);
		return updatedDoctor;
	}
	
	@Override
	@CircuitBreaker(name = "appointmntService", fallbackMethod = "appointmntServiceFallback")
	public String deleteDocotr(Long doctorId) {
		String message = "";
		logger.info("Service - Checking details for docotr before deletion: {}", doctorId);
		checkDoctor(doctorId);
		logger.info("Service - Deleting Doctor record with Id: {}", doctorId);
		
		if(appointmentclient.checkAppointmentByDoctorId(doctorId).getData()) {
			doctorRepository.deleteById(doctorId);
			
		    try {
		    	Map<String, String> deleteEvent = new HashMap<>();
		    	deleteEvent.put("doctorId", doctorId.toString());
		    	deleteEvent.put("timestamp", LocalDateTime.now().toString());
				String feedbackJson = null;
				logger.info("Prepraing JSON object for Kafka");
				feedbackJson = objectMapper.writeValueAsString(deleteEvent);
				
				logger.info("Calling Kafka Producer Service: {}", feedbackJson);
				producerService.sendMessage("doctor-delete-appointment", feedbackJson);
			} catch(JsonProcessingException e) {
				logger.error("Exception while Call Kafka Service: {}", e);
			}
		    message = "Doctor Deleted Id:- "+doctorId;
		}else {
			message = "Slot alredy booked in current day Id:- "+doctorId;
		}   
		return message;
	}
	
	@Override
	public List<Doctor> getAllDoctors(String specialization, String location, Boolean available) {
		logger.info("Service - Calling jpa specification for genrating dynamic query specialization: {}, location: {}, available: {}",
					specialization, location, available);
		Specification<Doctor> spec = DoctorSpecification.hasSpecialization(specialization)
										.and(DoctorSpecification.hasLocation(location))
										.and(DoctorSpecification.isAvailable(available));
		logger.info("Service - calling find function: {}", spec);
		return doctorRepository.findAll(spec);
	}
	
	@Override
	public Doctor partialUpdate(Long doctorId, Map<String, Object> updates) {
		logger.info("Service - Checking doctor exist or not By ID: {}", doctorId);
		Doctor existDoctor = doctorRepository.findById(doctorId)
								.orElseThrow(() -> new NotFoundException("Doctor Not Found ID - " + doctorId));
		
		Map<String, Object> changes = new HashMap<>();
		logger.info("Service - Serialize doctor record by ID: {}, Updates: {}", doctorId, updates);
		updates.forEach((k, v) -> {
			switch(k) {
				case "name":
					existDoctor.setName((String)v);
					break;
				case "speciality":
					existDoctor.setSpeciality(Speciality.valueOf((String)v));
					break;
				case "contact":
					existDoctor.setContact((String)v);
					break;
				case "location":
					existDoctor.setLocation(Location.valueOf((String)v));
					break;
				case "available":
					existDoctor.setAvailable((Boolean)v);
					changes.put("available", existDoctor.getAvailable());
					break;
				case "experience":
					existDoctor.setExperience((String)v);
					break;
				case "duration":
					existDoctor.setDuration((Integer)v);
					changes.put("duration", existDoctor.getDuration());
					break;
				default:
					throw new NotFoundException("Doctor Details not matched");
			}
		});
		
		logger.info("Service - Calling Save method for partial update new record: {}", existDoctor);
		Doctor updatedDoctor = doctorRepository.save(existDoctor);
		
		DoctorUpdatedEvent event = new DoctorUpdatedEvent();
		event.setDoctorId(doctorId);
		event.setUpdatedFields(changes);
		
		try {
			String feedbackJson = null;
			logger.info("Prepraion Jsaon object for kafka: {}", event);
			feedbackJson = objectMapper.writeValueAsString(event);
			
			logger.info("Service - Calling kafka producer: {}", event);
			producerService.sendMessage("doctor-updated-appointment", feedbackJson);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
		return updatedDoctor;
	}
	
	@Override
	public Boolean checkdoctor(Long doctorId) {
		logger.info("Service - Checking doctor exist or not By ID: {}", doctorId);
		return doctorRepository.existsById(doctorId);
	}
	
	//mapper
	private Doctor dtoToDoctor(DoctorDTO doctordto) {
		Doctor newDoctor = new Doctor();
		List<DoctorSchedule> schedule = new ArrayList<>();
		
		newDoctor.setUserId(doctordto.getUserId());
		newDoctor.setName(doctordto.getName());
		newDoctor.setExperience(doctordto.getExperience());
		newDoctor.setContact(doctordto.getContact());
		newDoctor.setSpeciality(doctordto.getSpeciality());
		newDoctor.setLocation(doctordto.getLocation());
		newDoctor.setAvailable(doctordto.getAvailable());
		newDoctor.setDuration(doctordto.getDuration());
		
		schedule = doctordto.getSchedule().stream().map(dto -> {
			DoctorSchedule s = new DoctorSchedule();
			s.setDay(dto.getDay());
			s.setStartTime(dto.getStartTime());
			s.setEndTime(dto.getEndTime());
			s.setDoctor(newDoctor);
			return s;
		}).collect(Collectors.toList());
		
		newDoctor.setSchedule(schedule);
		return newDoctor;
	}
	
	private void checkDoctor(Long doctorId) {
		doctorRepository.findById(doctorId)
						.orElseThrow(() -> new NotFoundException("doctor Not Found."));
	}
	
	//produce kafka topic first time
	private void produceDoctorTopic(String topic, Doctor newDoctor) {
		try {
			String feedbackJson = null;
			logger.info("Prepraing JSON object for Kafka");
			feedbackJson = objectMapper.writeValueAsString(newDoctor);
			
			logger.info("Calling Kafka Producer Service: {}", feedbackJson);
			producerService.sendMessage(topic, feedbackJson);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
	}
	//produce kafka topic edit operation
	private String produceDoctorUpdateTopic(Doctor doctor, Doctor existDoctor) {
		DoctorUpdatedEvent event = new DoctorUpdatedEvent();
		String feedbackJson = null;
		try {
			event.setDoctorId(doctor.getDoctorId());
			
			Map<String, Object> changes = new HashMap<>();
			if(doctor.getDuration() != existDoctor.getDuration())
				changes.put("duration", doctor.getDuration());
			else if(doctor.getAvailable() == existDoctor.getAvailable())
				changes.put("available", doctor.getAvailable());
			event.setUpdatedFields(changes);
			
			logger.info("Prepraion Jsaon object for kafka: {}", event);
			feedbackJson = objectMapper.writeValueAsString(event);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
		return feedbackJson;
	}
	
	
	///fall back method
	public Doctor userServiceFallback(DoctorDTO doctordto, Throwable t) {
	    logger.warn("Fallback triggered for addPatient due to: {}", t.getMessage());
	    throw new FeignExceptionError("User Service is unavailable. Please try again later.");
	}
	
	public Doctor appointmntServiceFallback(String doctorId, Throwable t) {
		logger.warn("Fallback triggered for Appointmnt due to: {}", t.getMessage());
		throw new FeignExceptionError("Appointmnt Service is unavailable. Please try again later.");
	}
}







