package com.healthcare.consultation_service.service.Impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.consultation_service.dto.PrescriptionDto;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.model.Prescription;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.repository.PrescriptionRepo;
import com.healthcare.consultation_service.service.PrescriptionService;

import jakarta.ws.rs.NotFoundException;

@Service
public class PrescriptionServiceImpl implements PrescriptionService{
	
	@Autowired private PrescriptionRepo presRepo;
	@Autowired private ConsultationRepo consultRepo;
	private static final Logger logger = LogManager.getLogger(PrescriptionServiceImpl.class);
	
	@Override
	public Prescription getDetails(Long prescriptionId) {
		logger.info("Service - Checking Prescription details prescriptionId: {}", prescriptionId);
		return presRepo.findById(prescriptionId)
				.orElseThrow(() -> new NotFoundException("Prescription not found by ID: "+ prescriptionId));
	}

	@Override
	public Prescription addDetails(Long consultationId, PrescriptionDto prescription) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation consult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("consultation not found by ID: "+ consultationId));
		Prescription pre = new Prescription();
		pre.setMedicationCode(prescription.getMedicationCode());
		pre.setMedicationName(prescription.getMedicationName());
		pre.setDose(prescription.getDose());
		pre.setRoute(prescription.getRoute());
		pre.setFrequency(prescription.getFrequency());
		pre.setDurationDays(prescription.getDurationDays());
		pre.setQuantity(prescription.getQuantity());
		pre.setRefills(prescription.getRefills());
		pre.setInstructions(prescription.getInstructions());
		pre.setConsultation(consult);
		
		logger.info("Service - Add new Prescription details prescription: {}", prescription);
		return presRepo.save(pre);
	}

	@Override
	public Prescription updateDetails(Long prescriptionId, PrescriptionDto prescription) {
		logger.info("Service - Checking Prescription details prescriptionId: {}", prescriptionId);
		
		Prescription pre = presRepo.findById(prescriptionId)
				.orElseThrow(() -> new NotFoundException("Prescription not found by ID: "+ prescriptionId));
		
		pre.setMedicationCode(prescription.getMedicationCode());
		pre.setMedicationName(prescription.getMedicationName());
		pre.setDose(prescription.getDose());
		pre.setRoute(prescription.getRoute());
		pre.setFrequency(prescription.getFrequency());
		pre.setDurationDays(prescription.getDurationDays());
		pre.setQuantity(prescription.getQuantity());
		pre.setRefills(prescription.getRefills());
		pre.setInstructions(prescription.getInstructions());
		pre.setStatus(prescription.getStatus());
		
		logger.info("Service - Update Prescription details pre: {}", pre);
		return presRepo.save(pre);
	}

	@Override
	public String deleteDetails(Long prescriptionId) {
		logger.info("Service - Checking Prescription details prescriptionId: {}", prescriptionId);
		
		presRepo.findById(prescriptionId)
				.orElseThrow(() -> new NotFoundException("Prescription not found by ID: "+ prescriptionId));
		
		logger.info("Service - Delete Prescription details prescriptionId: {}", prescriptionId);
		presRepo.deleteById(prescriptionId);
		return "Prescription deleted";
	}

}
