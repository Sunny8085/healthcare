package com.healthcare.pharmacy_service.service;

import com.healthcare.pharmacy_service.dto.PharmacyPrescriptionDto;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;

public interface PharmacyPrescriptionService {

	PharmacyPrescription getPrescription(Long prescriptionId);

	PharmacyPrescription getPatient(Long patientId);

	PharmacyPrescription getDoctor(Long doctorId);

	String deletePrescription(Long prescriptionId);

	PharmacyPrescription addPrescription(PharmacyPrescriptionDto pharma);

	PharmacyPrescription updatePrescription(Long prescriptionId, PharmacyPrescriptionDto pharma);

}
