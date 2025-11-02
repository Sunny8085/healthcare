package com.healthcare.appointment_service.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;

import com.healthcare.appointment_service.dto.DoctorDto;
import com.healthcare.appointment_service.dto.DoctorUpdatedEvent;
import com.healthcare.appointment_service.model.Appointment;

public interface AppointmentService {

	void generateAndStoreSlots(DoctorDto appointment);

	void deleteStoredSlots(String eventId);

	Boolean checkAppointmentByDoctorId(Long doctorId);

	Appointment getAppointment(Long slotId);

	Page<Appointment> filterAppointment(Long patientId, Long doctorId, String day, String status, LocalDate startDate,
			LocalDate endDate, Integer page, Integer size, String sortDir);

	void editStoredSlots(DoctorUpdatedEvent doctor);

	void editStoredSchedulSlots(DoctorUpdatedEvent event );

	void deleteStoredSchedulSlots(Long scheduleId);

	Appointment bookSlot(Long slotId, Long doctorId, Long patientId);

	Appointment updateSlot(Long slotId, String status);


}
