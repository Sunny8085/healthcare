package com.healthcare.patient_service.service;

import java.util.Optional;

import com.healthcare.patient_service.dto.PatientDTO;
import com.healthcare.patient_service.model.Patient;

public interface PatientService {

	Optional<Patient> getDetails(Long patientId);

	Patient addPatient(PatientDTO patient);

	Patient editPatient(Patient patient);

	Boolean checkPatient(Long patientId);

}
