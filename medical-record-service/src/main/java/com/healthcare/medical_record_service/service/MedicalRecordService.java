package com.healthcare.medical_record_service.service;

import com.healthcare.medical_record_service.dto.ConsultationDto;
import com.healthcare.medical_record_service.dto.MedicalRecordDto;
import com.healthcare.medical_record_service.model.MedicalRecord;

public interface MedicalRecordService {

	MedicalRecord addMediacalRecord(MedicalRecordDto medicalRecord);

	MedicalRecord getMediacalRecord(Long recordId);

	MedicalRecord updateMediacalRecord(Long recodId, MedicalRecordDto medicalRecord);

	String deleteMediacalRecord(Long recordId);

	void generateAndStoreSlots(ConsultationDto consult);

}
