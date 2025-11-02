package com.healthcare.medical_record_service.service;

import com.healthcare.medical_record_service.dto.MedicalRecordDetailsDto;
import com.healthcare.medical_record_service.model.MedicalRecordDetail;

public interface MedicalRecordDetailsService {

	MedicalRecordDetail getDetails(Long detailId);

	MedicalRecordDetail addDetails(Long recordId, MedicalRecordDetailsDto details);

	MedicalRecordDetail updateDetails(Long detailId, MedicalRecordDetailsDto details);

	String deleteDetails(Long detailId);

}
