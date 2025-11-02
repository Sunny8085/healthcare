package com.healthcare.appointment_service.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.healthcare.appointment_service.enums.SlotStatus;
import com.healthcare.appointment_service.model.Appointment;

import jakarta.persistence.LockModeType;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Long>, JpaSpecificationExecutor<Appointment>{

	List<Appointment> findByDoctorId(Long eventId);
	
	Boolean existsByDoctorId(Long doctorId);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT a FROM Appointment a WHERE a.doctorId = :doctorId AND a.createdAt >= :date")
	List<Appointment> findByDoctorIdAndCreatedAt(@Param("doctorId") Long doctorId, @Param("date") LocalDateTime date);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT a FROM Appointment a WHERE a.scheduleId = :scheduleId AND a.createdAt >= :date")
	List<Appointment> findByScheduleIdAndCreatedAt(@Param("scheduleId") Long doctorId, @Param("date") LocalDateTime date);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT a FROM Appointment a WHERE a.slotId = :slotId AND a.status IN :statuses")
	Optional<Appointment> findByIdAndSlot(@Param("slotId") Long slotId, @Param("statuses") List<SlotStatus> statuses);

}
