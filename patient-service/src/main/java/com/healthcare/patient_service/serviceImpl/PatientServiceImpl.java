package com.healthcare.patient_service.serviceImpl;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.patient_service.client.UserClient;
import com.healthcare.patient_service.dto.PatientDTO;
import com.healthcare.patient_service.exceptionhandler.FeignExceptionError;
import com.healthcare.patient_service.model.Patient;
import com.healthcare.patient_service.repository.PatientRepo;
import com.healthcare.patient_service.service.PatientService;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.ws.rs.NotFoundException;

@Service
public class PatientServiceImpl implements PatientService {
	
	private static final Logger logger = LogManager.getLogger(PatientServiceImpl.class);
	@Autowired private PatientRepo patientRepo;
	@Autowired private UserClient userClient;
	
	@Override
	public Optional<Patient> getDetails(Long patientId) {
		logger.info("Service - Fetching details for patient ID: {}", patientId);
		return patientRepo.findById(patientId);
	}

	@Override
	@CircuitBreaker(name = "userService", fallbackMethod = "userServiceFallback")
	public Patient addPatient(PatientDTO patient) {
		try{
			logger.info("Service - Checking user by patient ID: {}", patient);
			if(userClient.checkUserByUserId(patient.getUserId()).getData()) {
				logger.info("Service - Save Patient details: {}", patient);
				return patientRepo.save(dtoToModel(patient));
			}	
		}catch(FeignException e) {
			logger.error("Service - exception raise while calling userservce: {}", e);
			throw new FeignExceptionError("Failed to connect to User Service while verifying user ID: " + e.getMessage());
		}
		return new Patient();
	}

	@Override
	public Patient editPatient(Patient patient) {
		logger.info("Service - Checking Patient exist or not By ID: {}", patient);
		patientRepo.findById(patient.getPatientId())
				   .orElseThrow(()-> new NotFoundException("Patient Not Found"));
		logger.info("Service - Save Patient Edited JSON; {}", patient);
		return patientRepo.save(patient);
	}
	
	@Override
	public Boolean checkPatient(Long patientId) {
		logger.info("Service - Checking Patient exist or not By ID: {}", patientId);
		return patientRepo.existsById(patientId);
	}
	
	//mapper
	private Patient dtoToModel(PatientDTO patient) {
		Patient newpatient = new Patient();
		newpatient.setUserId(patient.getUserId());
		newpatient.setName(patient.getName());
		newpatient.setGender(patient.getGender());
		newpatient.setDob(patient.getDob());
		newpatient.setMobileNo(patient.getMobileNo());
		newpatient.setAddress(patient.getAddress());
		newpatient.setNhId(patient.getNhId());
		newpatient.setInsuranceNo(patient.getInsuranceNo());
		newpatient.setAadharNo(patient.getAadharNo());
		return newpatient;
	}
	
	////fall back methods
	public Patient userServiceFallback(PatientDTO patient, Throwable t){
		 logger.warn("Fallback triggered for addPatient due to: {}", t.getMessage());
		 throw new FeignExceptionError("User Service is unavailable. Please try again later.");
	}
}







