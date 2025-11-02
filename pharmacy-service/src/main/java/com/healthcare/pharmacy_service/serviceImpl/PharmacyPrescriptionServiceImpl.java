package com.healthcare.pharmacy_service.serviceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.pharmacy_service.client.ConsultClient;
import com.healthcare.pharmacy_service.dto.ApiResponse;
import com.healthcare.pharmacy_service.dto.PharmacyPrescriptionDto;
import com.healthcare.pharmacy_service.enums.ItemType;
import com.healthcare.pharmacy_service.enums.PrescriptionStatus;
import com.healthcare.pharmacy_service.exceptionhandler.ConflictException;
import com.healthcare.pharmacy_service.exceptionhandler.FeignExceptionError;
import com.healthcare.pharmacy_service.model.PharmacyDispenseItem;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;
import com.healthcare.pharmacy_service.repository.PharmaPrescriptionRepo;
import com.healthcare.pharmacy_service.service.PharmacyPrescriptionService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@Service
public class PharmacyPrescriptionServiceImpl implements PharmacyPrescriptionService {
	
	@Autowired private PharmaPrescriptionRepo pharmaRepo;
	@Autowired private ConsultClient consultClient;
	private static final Logger logger = LogManager.getLogger(PharmacyPrescriptionServiceImpl.class);
	
	@Override
	public PharmacyPrescription getPrescription(Long prescriptionId) {
		
		return pharmaRepo.findById(prescriptionId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Prescription not found"));
	}

	@Override
	public PharmacyPrescription getPatient(Long patientId) {
		
		return pharmaRepo.findByPatientId(patientId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Prescription not found by ID: " + patientId));
	}

	@Override
	public PharmacyPrescription getDoctor(Long doctorId) {
		
		return pharmaRepo.findByDoctorId(doctorId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Prescription not found by ID: " + doctorId));
	}

	@Override
	public String deletePrescription(Long prescriptionId) {
		pharmaRepo.findById(prescriptionId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Prescription not found"));
		pharmaRepo.deleteById(prescriptionId);
		return "Pharmacy Prescription deleted";
	}

	@Override
	@Transactional
	@CircuitBreaker(name = "consultService", fallbackMethod = "consultServiceFallback")
	public PharmacyPrescription addPrescription(PharmacyPrescriptionDto pharma) {
		
		ApiResponse<Boolean> status = consultClient.checkConsult(
				pharma.getConsultationId(), pharma.getPatientId(), pharma.getPatientId());
		
		if(status.getData() == false)
			throw new NotFoundException("Consultent record not found");
		
		PharmacyPrescription newPharma = new PharmacyPrescription();
		newPharma.setPatientId(pharma.getPatientId());
		newPharma.setDoctorId(pharma.getDoctorId());
		newPharma.setConsultationId(pharma.getConsultationId());
		newPharma.setStatus(PrescriptionStatus.valueOf(pharma.getStatus()));
		
		List<PharmacyDispenseItem> items = pharma.getItems().stream()
				.map(l -> {
					PharmacyDispenseItem item = new PharmacyDispenseItem();
					item.setItemCode(l.getItemCode());
					item.setItemName(l.getItemName());
					item.setItemType(ItemType.valueOf(l.getItemType()));
					item.setDose(l.getDose());
					item.setQuantity(l.getQuantity());
					item.setUnitPrice(l.getUnitPrice());
					item.setTotalPrice(l.getQuantity().multiply(l.getUnitPrice()));
					return item;
				}).collect(Collectors.toList());
		
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (PharmacyDispenseItem e :items) {
		    totalAmount = totalAmount.add(e.getTotalPrice());
		}

		newPharma.setTotalPrice(totalAmount);
		newPharma.setDispenseItems(items);
		return pharmaRepo.save(newPharma);
	}

	@Override
	public PharmacyPrescription updatePrescription(Long prescriptionId, PharmacyPrescriptionDto pharma) {
		PharmacyPrescription ph = pharmaRepo.findById(prescriptionId)
					.orElseThrow(() -> new ConflictException("Pharmacy Prescription not found"));
		
		ph.setStatus(PrescriptionStatus.valueOf(pharma.getStatus()));
		return pharmaRepo.save(ph);
	}
	
	//fallback service
	private PharmacyPrescription consultServiceFallback(PharmacyPrescriptionDto pharma, Throwable t) {
		logger.warn("Fallback triggered for Appointmnt due to: {}", t.getMessage());
		throw new FeignExceptionError("Appointmnt Service is unavailable. Please try again later.");
	}
}





