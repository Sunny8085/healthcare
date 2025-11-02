package com.healthcare.doctor_service.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import com.healthcare.doctor_service.model.Doctor;

public class DoctorSpecification {
	
	public static Specification<Doctor> hasSpecialization(String specialization) {
        return (root, query, builder) ->
            specialization == null ? null :
            	builder.equal(root.get("speciality"), specialization.toUpperCase());
    }
	
	public static Specification<Doctor> hasLocation(String location){
		return (root, query, builder) ->
			location == null ? null :
				builder.equal(root.get("location"), location.toUpperCase());
	}
	
	public static Specification<Doctor> isAvailable(Boolean available){
		return (root, query, builder) ->
			available == null ? null :
				builder.equal(root.get("available"), available);
	}
	
}
