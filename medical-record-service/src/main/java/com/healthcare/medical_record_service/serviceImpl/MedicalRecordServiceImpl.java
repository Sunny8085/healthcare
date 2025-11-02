package com.healthcare.medical_record_service.serviceImpl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.medical_record_service.client.PatientClient;
import com.healthcare.medical_record_service.dto.ConsultationDto;
import com.healthcare.medical_record_service.dto.MedicalRecordDto;
import com.healthcare.medical_record_service.enums.FieldName;
import com.healthcare.medical_record_service.enums.RecordType;
import com.healthcare.medical_record_service.exceptionhandler.ConflictException;
import com.healthcare.medical_record_service.model.MedicalRecord;
import com.healthcare.medical_record_service.model.MedicalRecordDetail;
import com.healthcare.medical_record_service.repository.MedicalRecordRepo;
import com.healthcare.medical_record_service.service.MedicalRecordService;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {
	
	@Autowired private MedicalRecordRepo medicalRecordrepo;
	@Autowired private PatientClient patientClient;
	private final static Logger logger = LogManager.getLogger(MedicalRecordServiceImpl.class);
	
	@Override
	public MedicalRecord addMediacalRecord(MedicalRecordDto medicalRecord) {
		logger.info("Service - Checking patient details by Id {}", medicalRecord.getPatientId());
		
		if(patientClient.checkPatientByPatientId(medicalRecord.getPatientId()).getData()) {
			MedicalRecord newRecord = dtoToMedicalRecord(medicalRecord);
			logger.info("Service - Save medical details {}", medicalRecord);
			return medicalRecordrepo.save(newRecord);
		}else
			throw new NotFoundException("Pataient not found by id:" + medicalRecord.getPatientId());
	}
	
	@Override
	public MedicalRecord getMediacalRecord(Long recordId) {
		logger.info("Service - Getting medical details by Id {}", recordId);
		return medicalRecordrepo.findById(recordId)
				.orElseThrow(() -> new NotFoundException("Medical record not found by Id: " + recordId));
	}


	@Override
	public MedicalRecord updateMediacalRecord(Long recordId, MedicalRecordDto medicalRecord) {
		logger.info("Service - Checking medical record by Id: {}", recordId);
		
		MedicalRecord medical = medicalRecordrepo.findById(recordId)
				.orElseThrow(() -> new NotFoundException("Medical record not found by Id: " + recordId));
		if(medical.getRecordType().toString().equals("CONSULT"))
			throw new ConflictException("Consultation record not modified ID:" + recordId);
		
		medical.setFileURL(medicalRecord.getFileURL());
		medical.setRecordType(RecordType.valueOf(medicalRecord.getRecordType().toUpperCase()));
		
		logger.info("Service - Updating medical details {}", medicalRecord);
		return medicalRecordrepo.save(medical);
	}


	@Override
	public String deleteMediacalRecord(Long recordId) {
		logger.info("Service - Checking medical record by Id: {}", recordId);
		MedicalRecord medical = medicalRecordrepo.findById(recordId)
				.orElseThrow(() -> new NotFoundException("Medical record not found by Id: " + recordId));
		
		if(medical.getRecordType().toString().equals("CONSULT"))
			throw new ConflictException("Consultation record not modified ID:" + recordId);
		logger.info("Service - Delete medical details by Id: {}", recordId);
		medicalRecordrepo.deleteById(recordId);
		return "Record Deleted";
	}
	
	
	@Override
	@Transactional(rollbackOn = Exception.class)
	public void generateAndStoreSlots(ConsultationDto consult) {
		MedicalRecord medicalRecord = new MedicalRecord();
		
		medicalRecord.setPatientId(consult.getPatientId());
		medicalRecord.setDoctorId(consult.getDoctorId());
		medicalRecord.setRecordType(RecordType.CONSULT);
		
		List<MedicalRecordDetail> m = new ArrayList<>();
		try {
			ObjectMapper mapper = new ObjectMapper();
			String notesJson;
			String prescriptionsJson;
			String diagnosesJson;
			String ordersJson;
			
			logger.info("Service - Creating JSON Object using mapper object : {} " ,consult);
	        notesJson = mapper.writeValueAsString(consult.getNotes() != null ? consult.getNotes() : Collections.emptyList());
	        prescriptionsJson = mapper.writeValueAsString(consult.getPrescriptions() != null ? consult.getPrescriptions() : Collections.emptyList());
	        diagnosesJson = mapper.writeValueAsString(consult.getDiagnoses() != null ? consult.getDiagnoses() : Collections.emptyList());
	        ordersJson = mapper.writeValueAsString(consult.getOrders() != null ? consult.getOrders() : Collections.emptyList());
			
	        if(notesJson != null) {
		        MedicalRecordDetail noteDetail = new MedicalRecordDetail();
		        noteDetail.setFieldName(FieldName.NOTE);
		        noteDetail.setFieldValue("Doctor Note");
		        noteDetail.setNotes(notesJson);
		        noteDetail.setMedicalRecord(medicalRecord);
		        m.add(noteDetail);
	        }
	        if(prescriptionsJson != null) {
		        MedicalRecordDetail prescriptionDetail = new MedicalRecordDetail();
		        prescriptionDetail.setFieldName(FieldName.MEDICINENAME);
		        prescriptionDetail.setFieldValue("Prescriptions");
		        prescriptionDetail.setNotes(prescriptionsJson);
		        prescriptionDetail.setMedicalRecord(medicalRecord);
		        m.add(prescriptionDetail);
	        }
	        if(diagnosesJson != null) {
		        MedicalRecordDetail diagnosisDetail = new MedicalRecordDetail();
		        diagnosisDetail.setFieldName(FieldName.DIAGNOSES);
		        diagnosisDetail.setFieldValue("Diagnosis");
		        diagnosisDetail.setNotes(diagnosesJson);
		        diagnosisDetail.setMedicalRecord(medicalRecord);
		        m.add(diagnosisDetail);
	        }
	        if(ordersJson != null) {
		        MedicalRecordDetail ordersDetail = new MedicalRecordDetail();
		        ordersDetail.setFieldName(FieldName.ORDERS);
		        ordersDetail.setFieldValue("Orders");
		        ordersDetail.setNotes(ordersJson);
		        ordersDetail.setMedicalRecord(medicalRecord);
		        m.add(ordersDetail);
	        }
			
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		medicalRecord.setMedicalRecordDetail(m);
		logger.info("Service - Save JSON Object to medial table: {} " ,consult.getConsultationId());
		medicalRecordrepo.save(medicalRecord);
	}
	
	//mapper
	private MedicalRecord dtoToMedicalRecord(MedicalRecordDto medicalRecord) {
		MedicalRecord record = MedicalRecord.builder()
	            .patientId(medicalRecord.getPatientId())
	            .recordType(RecordType.valueOf(medicalRecord.getRecordType().toUpperCase()))
	            .fileURL(medicalRecord.getFileURL())
	            .build();
		
		List<MedicalRecordDetail> medicalRecordDetail = medicalRecord.getMedicalRecordDetails().stream()
				.map(e -> {
						MedicalRecordDetail detail = new MedicalRecordDetail();
				        detail.setFieldName(FieldName.valueOf(e.getFieldName()));
				        detail.setFieldValue(e.getFieldValue());
				        detail.setNotes(e.getNotes());
				        detail.setMedicalRecord(record);
				        return detail; 
					}).collect(Collectors.toList());
		record.setMedicalRecordDetail(medicalRecordDetail);
		return record;
	}

	
}








