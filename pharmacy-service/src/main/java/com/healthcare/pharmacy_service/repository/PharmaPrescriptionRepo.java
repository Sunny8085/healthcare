package com.healthcare.pharmacy_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.healthcare.pharmacy_service.model.PharmacyPrescription;

@Repository
public interface PharmaPrescriptionRepo extends JpaRepository<PharmacyPrescription, Long>{

	Optional<PharmacyPrescription> findByPatientId(Long patientId);

	Optional<PharmacyPrescription> findByDoctorId(Long doctorId);

	Optional<PharmacyPrescription> findByConsultationId(Long consultationId);
	
	@Query("SELECT p FROM PharmacyPrescription p WHERE p.prescriptionId = :prescriptionId and p.status <> 'COMPLETED' and p.paymentStatus <> '21' ")
	Optional<PharmacyPrescription> findByActivePrescriptionId(Long prescriptionId);
	
	
}
