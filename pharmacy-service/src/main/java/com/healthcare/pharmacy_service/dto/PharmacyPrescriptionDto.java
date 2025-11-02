package com.healthcare.pharmacy_service.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PharmacyPrescriptionDto {
	
	@NotNull
	private Long patientId;
	@NotNull
	private Long doctorId;
	@NotNull
	private Long consultationId;
    private BigDecimal totalPrice;
    private String status;
    private String responseId;
    private String referenceId;
	
	List<PharmacyDispenseItemDto> items = new ArrayList<>();
    
}
