package com.healthcare.consultation_service.dto;

import com.healthcare.consultation_service.emuns.ConsultationStatus;
import com.healthcare.consultation_service.emuns.OrderKind;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultOrderDto {
	
	private OrderKind kind;
    private String codeSystem;
    private String code;
    private String display;
    private String instructions; // e.g., fasting, priority
    private ConsultationStatus status;
	
}
