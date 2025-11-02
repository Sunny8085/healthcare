package com.healthcare.medical_record_service.serviceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.medical_record_service.dto.MedicalRecordDetailsDto;
import com.healthcare.medical_record_service.enums.FieldName;
import com.healthcare.medical_record_service.exceptionhandler.ConflictException;
import com.healthcare.medical_record_service.model.MedicalRecord;
import com.healthcare.medical_record_service.model.MedicalRecordDetail;
import com.healthcare.medical_record_service.repository.MedicalRecordDetailsRepo;
import com.healthcare.medical_record_service.repository.MedicalRecordRepo;
import com.healthcare.medical_record_service.service.MedicalRecordDetailsService;

import jakarta.ws.rs.NotFoundException;

@Service
public class MedicalRecordDetailsServiceImpl implements MedicalRecordDetailsService{
	
	@Autowired private MedicalRecordDetailsRepo mrdRepo;
	@Autowired private MedicalRecordRepo mrRepo;
	private static final Logger logger = LogManager.getLogger(MedicalRecordDetailsServiceImpl.class);

	@Override
	public MedicalRecordDetail getDetails(Long detailId) {
		logger.info("Service - Featch medical details by Id {}", detailId);
		return mrdRepo.findById(detailId)
				.orElseThrow(() -> new NotFoundException("Details not found by Id: " + detailId));
	}

	@Override
	public MedicalRecordDetail addDetails(Long recordId, MedicalRecordDetailsDto details) {
		logger.info("Service - Checking medical details by Id {}", recordId);
		
		MedicalRecord record = mrRepo.findById(recordId)
			  .orElseThrow(() -> new NotFoundException("Patient Record not found by Id: " + recordId));
		if(record.getRecordType().toString().equals("CONSULT"))
			throw new ConflictException("Consultation record not modified ID:" + recordId);

		MedicalRecordDetail newDetails = new MedicalRecordDetail();
		newDetails.setMedicalRecord(record);
		newDetails.setFieldName(FieldName.valueOf(details.getFieldName().toUpperCase()));
		newDetails.setFieldValue(details.getFieldValue());
		newDetails.setNotes(details.getNotes());
		
		logger.info("Service - Save medical details {}", details);
		return mrdRepo.save(newDetails);
	}

	@Override
	public MedicalRecordDetail updateDetails(Long detailId, MedicalRecordDetailsDto details) {
		logger.info("Service - Updating medical details by Id {}", detailId);
		MedicalRecordDetail medicalDetails = mrdRepo.findById(detailId)
							.orElseThrow(() -> new NotFoundException("Details not Found by ID: " + detailId));
		
		MedicalRecord record = mrRepo.findById(medicalDetails.getMedicalRecord().getRecordId()).orElse(null);
		if(record.getRecordType().toString().equals("CONSULT"))
			throw new ConflictException("Consultation record not modified ID:" + record.getRecordId());
		
		medicalDetails.setFieldName(FieldName.valueOf(details.getFieldName().toUpperCase()));
		medicalDetails.setFieldValue(details.getFieldValue());
		medicalDetails.setNotes(details.getNotes());
		
		logger.info("Service - Save medical details {}", details);
		return mrdRepo.save(medicalDetails);
	}

	@Override
	public String deleteDetails(Long detailId) {
		logger.info("Service - Checking medical details by Id {}", detailId);
		MedicalRecordDetail medical = mrdRepo.findById(detailId)
				.orElseThrow(() -> new NotFoundException("Details not found by Id: " + detailId));
		
		MedicalRecord record = mrRepo.findById(medical.getMedicalRecord().getRecordId()).orElse(null);
		if(record.getRecordType().toString().equals("CONSULT"))
			throw new ConflictException("Consultation record not modified ID:" + record.getRecordId());
		
		logger.info("Service - Delete medical details {}", detailId);
		mrdRepo.deleteById(detailId);
		return "Recored Deleted";
	}
	
	
}







