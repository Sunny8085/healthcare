package com.healthcare.consultation_service.service.Impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.consultation_service.client.AppointmentClient;
import com.healthcare.consultation_service.dto.ApiResponse;
import com.healthcare.consultation_service.dto.AppointmentDto;
import com.healthcare.consultation_service.dto.ConsultationDto;
import com.healthcare.consultation_service.emuns.AppointmentType;
import com.healthcare.consultation_service.emuns.ConsultationStatus;
import com.healthcare.consultation_service.emuns.SlotStatus;
import com.healthcare.consultation_service.exception.ConflictException;
import com.healthcare.consultation_service.exception.FeignExceptionError;
import com.healthcare.consultation_service.kafka.KafkaProducerService;
import com.healthcare.consultation_service.model.ConsultAttachment;
import com.healthcare.consultation_service.model.ConsultDiagnosis;
import com.healthcare.consultation_service.model.ConsultNote;
import com.healthcare.consultation_service.model.ConsultOrder;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.model.Prescription;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.service.ConsultationService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@Service
public class ConsultationServiceImpl implements ConsultationService{
	
	@Autowired private ConsultationRepo consultRepo;
	@Autowired private AppointmentClient appointmentClient;
	@Autowired private KafkaProducerService producerService;
	@Autowired private ObjectMapper objectMapper;
	
	private static final Logger logger = LogManager.getLogger(ConsultationServiceImpl.class);
	
	DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
	
	@Override
	@CircuitBreaker(name = "appointmntService", fallbackMethod = "appointmntServiceFallback")
	public Consultation approveConsult(Long slotId, Long roomId) {
		try {
			ApiResponse<AppointmentDto> appointment = appointmentClient.getAppointment(slotId);
			
			logger.info("Service - Checking appointment details slotId: {}", slotId);
			if(consultRepo.existsByAppointmentSlotId(slotId))
				throw new ConflictException("Appointment already exist by slot ID:" + slotId);
			
			if(appointment.getData() != null && appointment.getData().getStatus().equals(SlotStatus.BOOKED)) {
				Consultation consult = new Consultation();
				consult.setAppointmentSlotId(appointment.getData().getSlotId());
				consult.setDoctorId(appointment.getData().getDoctorId());
				consult.setPatientId(appointment.getData().getPatientId());
				consult.setRoomId(roomId);
				consult.setSignedAt(LocalDateTime.now());
				
				logger.info("Service - Save new Consultation details consult: {}", consult);
				return consultRepo.save(consult);
			}else
				return null;
		}catch (feign.FeignException.NotFound ex) {
			throw new FeignExceptionError("Appointment not found for slotId " + slotId);
		}
	}
	
	@Override
	public Consultation getConsultationDetails(Long consultationId) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		return consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consultation details not found: " +consultationId));
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public Consultation updateConsultationDetails(Long consultationId, ConsultationDto consultation) {
		
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		Consultation existConsult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consultation details not found: " +consultationId));
		
		if(existConsult.getStatus().equals(ConsultationStatus.COMPLETED))
			throw new ConflictException("Consultation is closed by Id: " + consultationId);
		
		List<ConsultNote> notes = new ArrayList<>();
		List<ConsultDiagnosis> dios = new ArrayList<>();
		List<Prescription> presc = new ArrayList<>();
		List<ConsultOrder> orders = new ArrayList<>();
		List<ConsultAttachment> attach = new ArrayList<>();
		
		if(!consultation.getNotes().isEmpty()) {
			notes = consultation.getNotes().stream()
					.map(m -> {
						ConsultNote note = new ConsultNote();
						note.setSubjective(m.getSubjective());
						note.setObjective(m.getObjective());
						note.setAssessment(m.getAssessment());
						note.setPlan(m.getPlan());
						note.setConsultation(existConsult);
						return note;
					}).collect(Collectors.toList());
			logger.info("Service - Mapping new Consultation notes details : {}", notes);
		}
		if(!consultation.getDiagnoses().isEmpty()) {
			dios = consultation.getDiagnoses().stream()
					.map(m -> {
						ConsultDiagnosis dio = new ConsultDiagnosis();
						dio.setCodeSystem(m.getCodeSystem());
						dio.setCode(m.getCode());
						dio.setDisplay(m.getDisplay());
						dio.setPrimaryDiagnosis(m.getPrimaryDiagnosis());
						dio.setRank(m.getRank());
						dio.setConsultation(existConsult);
						return dio;
					})
					.collect(Collectors.toList());
			logger.info("Service - Mapping new Consultation Diagnoses dios : {}", dios);
		}
		if(!consultation.getPrescriptions().isEmpty()) {
			presc = consultation.getPrescriptions().stream()
					.map(m -> {
						Prescription pres = new Prescription();
						pres.setMedicationCode(m.getMedicationCode());
						pres.setMedicationName(m.getMedicationName());
						pres.setDose(m.getDose());
						pres.setRoute(m.getRoute());
						pres.setFrequency(m.getFrequency());
						pres.setDurationDays(m.getDurationDays());
						pres.setQuantity(m.getQuantity());
						pres.setRefills(m.getRefills());
						pres.setInstructions(m.getInstructions());
						pres.setStatus(m.getStatus());
						pres.setConsultation(existConsult);
						return pres;
					})
					.collect(Collectors.toList());
			logger.info("Service - Mapping new Consultation Prescriptions presc : {}", presc);
		}
		if(!consultation.getOrders().isEmpty()) {
			orders = consultation.getOrders().stream()
					.map(m -> {
						ConsultOrder order = new ConsultOrder();
						order.setKind(m.getKind());
						order.setCodeSystem(m.getCodeSystem());
						order.setCode(m.getCode());
						order.setDisplay(m.getDisplay());
						order.setInstructions(m.getInstructions());
						order.setStatus(m.getStatus());
						order.setConsultation(existConsult);
						return order;
					})
					.collect(Collectors.toList());
			logger.info("Service - Mapping new Consultation Orders : {}", orders);
		}
		if(!consultation.getAttachments().isEmpty()) {
			attach = consultation.getAttachments().stream()
					.map(m -> {
						ConsultAttachment att = new ConsultAttachment();
						att.setConsultation(m.getConsultation());
						att.setKind(m.getKind());
						att.setFileUrl(m.getFileUrl());
						att.setFilename(m.getFilename());
						att.setConsultation(existConsult);
						return att;
					})
					.collect(Collectors.toList());
			logger.info("Service - Mapping new Consultation Attachments : {}", attach);
		}
		
		existConsult.getNotes().addAll(notes);
		existConsult.getDiagnoses().addAll(dios);
		existConsult.getPrescriptions().addAll(presc);
		existConsult.getOrders().addAll(orders);
		existConsult.getAttachments().addAll(attach);
		
		logger.info("Service - Save new Consultation : {}", existConsult);
		return consultRepo.save(existConsult);
	}

	@Override
	public Consultation partialUpdaet(Long consultationId, Map<String, Object> updates) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation existconsult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consultation details not found: " +consultationId));
		
		if(existconsult.getStatus().equals(ConsultationStatus.COMPLETED))
			throw new ConflictException("Consultation is closed by Id: " + consultationId);
		
		updates.forEach((k,v) -> {
			switch (k) {
				case  "roomId":
					existconsult.setRoomId(Long.valueOf(v.toString()));
					break;
				case  "status":
					existconsult.setStatus(ConsultationStatus.valueOf(v.toString().toUpperCase()));
					break;
				case  "chiefComplaint":
					existconsult.setChiefComplaint(v.toString());
					break;
				case  "appointmentType":
					existconsult.setAppointmentType(AppointmentType.valueOf(v.toString().toUpperCase()));
					break;
				case  "checkedInAt":
					existconsult.setCheckedInAt(parseLocalDateTime(v, formatter));
					break;
				case  "startedAt":
					existconsult.setStartedAt(parseLocalDateTime(v, formatter));
					break;
				case  "signedAt":
					existconsult.setSignedAt(parseLocalDateTime(v, formatter));
					break;
				default:
					throw new NotFoundException("Unexpected value");
			}
		});
		
		logger.info("Service - Update Consultation : {}", existconsult);
		return consultRepo.save(existconsult);
	}
	
	@Override
	public Consultation endConsultationDetails(Long consultationId) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation consult = consultRepo.findById(consultationId)
					.orElseThrow(() -> new NotFoundException("Consultation details not found: " +consultationId));
		if(consult.getStatus().equals(ConsultationStatus.COMPLETED))
			throw new ConflictException("Consultation with ID " + consultationId + " is already completed.");
		
		consult.setStatus(ConsultationStatus.COMPLETED);
		consult.setEndedAt(LocalDateTime.now());
		
		logger.info("Service - End Consultation : {}", consult);
		consult = consultRepo.save(consult);
		
		try {
			String feedbackJson = null;
			logger.info("Prepraing JSON object for Kafka");
			feedbackJson = objectMapper.writeValueAsString(consult);
			
			logger.info("Calling Kafka Producer Service: {}", feedbackJson);
			producerService.sendMessage("doctor-consult-conplete", feedbackJson);
		} catch(JsonProcessingException e) {
			logger.error("Exception while Call Kafka Service: {}", e);
		}
		
		return consult;
	}

	@Override
	public String deleteConsultation(Long consultationId) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation existconsult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consultation details not found: " +consultationId));
		if(existconsult.getStatus().equals(ConsultationStatus.COMPLETED))
			throw new ConflictException("Consultation is closed by Id: " + consultationId);
		logger.info("Service - Delete Consultation ID: {}", consultationId);
		
		consultRepo.deleteById(consultationId);
		return "Consultation deleted by Id :"+consultationId;
	}
	
	@Override
	public Boolean checkConsult(Long consultationId, Long patientId, Long doctorId) {
		logger.info("Service - Checking Consult status consultationId: {} patientId:{} doctorId: {}", consultationId, patientId, doctorId);
		
		return consultRepo.existsByConsultationIdAndPatientIdAndDoctorId(consultationId, patientId, doctorId);
	}
	
	//object to date formater
	private LocalDateTime parseLocalDateTime(Object value, DateTimeFormatter formatter) {
	    if (value == null) return null;
	    if (value instanceof LocalDateTime) return (LocalDateTime) value;
	    return LocalDateTime.parse(value.toString(), formatter);
	}
	
	//fallback service
	public Consultation appointmntServiceFallback(String doctorId, Throwable t) {
		logger.warn("Fallback triggered for Appointmnt due to: {}", t.getMessage());
		throw new FeignExceptionError("Appointmnt Service is unavailable. Please try again later.");
	}


}






