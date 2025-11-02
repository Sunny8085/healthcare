package com.healthcare.appointment_service.dto;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorUpdatedEvent {
	
	private Long doctorId;
	private Map<String, Object> updatedFields;
	
}
