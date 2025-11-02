package com.healthcare.medical_record_service.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRecordDto {
	
	@NotNull
	private Long patientId;
	
	@NotBlank
	private String recordType;
	
	private String fileURL;
	
	List<MedicalRecordDetailsDto> medicalRecordDetails = new ArrayList<>();
	
}
