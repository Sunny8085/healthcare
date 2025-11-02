package com.healthcare.consultation_service.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.healthcare.consultation_service.model.Consultation;

@Repository
public interface ConsultationRepo extends JpaRepository<Consultation, Long>{

	Boolean existsByAppointmentSlotId(Long slotId);
	
	@Modifying
	@Query(value = "UPDATE consultation SET ended_at = :endTime, status = :status WHERE consultation_id = :consultationId", nativeQuery = true)
	Integer endConsult(@Param("consultationId") Long consultationId,
	                       @Param("endTime") LocalDateTime endTime,
	                       @Param("status") String status);

	Boolean existsByConsultationIdAndPatientIdAndDoctorId(Long consultationId, Long patientId, Long doctorId);


}
