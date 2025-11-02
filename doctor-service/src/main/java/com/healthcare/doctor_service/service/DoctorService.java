package com.healthcare.doctor_service.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.healthcare.doctor_service.dto.DoctorDTO;
import com.healthcare.doctor_service.model.Doctor;

public interface DoctorService {

	Optional<Doctor> getDoctor(Long doctorId);

	Doctor addDoctorDetails(DoctorDTO doctordto);

	Doctor editDoctor(Doctor doctor);

	String deleteDocotr(Long doctorId);

	List<Doctor> getAllDoctors(String specialization, String location, Boolean available);

	Doctor partialUpdate(Long doctorId, Map<String, Object> updates);

	Boolean checkdoctor(Long doctorId);

}
