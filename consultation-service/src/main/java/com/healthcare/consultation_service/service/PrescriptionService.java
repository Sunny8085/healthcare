package com.healthcare.consultation_service.service;

import com.healthcare.consultation_service.dto.PrescriptionDto;
import com.healthcare.consultation_service.model.Prescription;

public interface PrescriptionService {

	Prescription getDetails(Long prescriptionId);

	Prescription addDetails(Long consultationId, PrescriptionDto prescription);

	Prescription updateDetails(Long prescriptionId, PrescriptionDto prescription);

	String deleteDetails(Long prescriptionId);


}
