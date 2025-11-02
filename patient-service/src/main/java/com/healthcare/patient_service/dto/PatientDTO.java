package com.healthcare.patient_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientDTO {
	
	@NotNull(message = "UserId is required")
	private Long userId;
	
	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message = "Gender is required")
	private String gender;
	
	@NotBlank(message = "DOB is required")
	private String dob;
	
	@NotBlank(message = "Mobile Number is required")
	private String mobileNo;
	
	@NotBlank(message = "Address is required")
	private String address;
	
	@NotBlank(message = "National health ID is required")
	private String nhId;
	
	@NotBlank(message = "Insurance number is required")
	private String insuranceNo;
	
	@NotBlank(message = "Aadhar no number is required")
	private String aadharNo;
	
}







