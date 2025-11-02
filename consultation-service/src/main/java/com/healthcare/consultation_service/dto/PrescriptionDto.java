package com.healthcare.consultation_service.dto;

import com.healthcare.consultation_service.emuns.PrescriptionStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionDto {
	
	private String medicationCode;
    private String medicationName;
    private String dose;
    private String route;
    private String frequency;
    private Integer durationDays;
    private String quantity;
    private Integer refills;
    private String instructions;
    private PrescriptionStatus status;
	
}
