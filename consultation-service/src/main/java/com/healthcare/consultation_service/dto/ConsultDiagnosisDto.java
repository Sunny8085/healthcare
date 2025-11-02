package com.healthcare.consultation_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultDiagnosisDto {
	
	private String codeSystem;
    private String code;
    private String display;
    private Boolean primaryDiagnosis;
    private Integer rank;
	
}
