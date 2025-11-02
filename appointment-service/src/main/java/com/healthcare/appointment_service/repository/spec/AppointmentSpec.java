package com.healthcare.appointment_service.repository.spec;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.healthcare.appointment_service.model.Appointment;

public class AppointmentSpec {
	
	public static Specification<Appointment> hasPatientId(Long patientId) {
        return (root, query, builder) ->
        patientId == null ? null : builder.equal(root.get("patientId"), patientId);
    }
	
	public static Specification<Appointment> hasDoctorId(Long doctorId){
		return (root, query, builder) ->
		doctorId == null ? null : builder.equal(root.get("doctorId"), doctorId);
	}
	
	public static Specification<Appointment> hasDay(String day){
		return (root, query, builder) ->
		day == null ? null : builder.equal(root.get("day"), day);
	}
	
	public static Specification<Appointment> hasStatus(String status){
		return (root, query, builder) ->
		status == null ? null : builder.equal(root.get("status"), status);
	}
	
	public static Specification<Appointment> hasDateBetween(LocalDate startDate, LocalDate endDate) {
	    return (root, query, builder) -> {
	        if (startDate != null && endDate != null) {
	            return builder.between(root.get("slotDate"), startDate, endDate);
	        } else {
	            return null;
	        }
	    };
	}

	
}





