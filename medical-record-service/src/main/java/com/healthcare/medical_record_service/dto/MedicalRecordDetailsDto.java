package com.healthcare.medical_record_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRecordDetailsDto {
	
	private Long recordId;
	
	@NotBlank
	private String fieldName;
	
	@NotBlank
	private String fieldValue;
	
	private String notes;
	
}
