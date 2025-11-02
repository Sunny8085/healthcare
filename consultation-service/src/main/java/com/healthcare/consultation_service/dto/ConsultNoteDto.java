package com.healthcare.consultation_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultNoteDto {
	
	private Integer version;
    private String subjective;
    private String objective;
    private String assessment;
    private String plan;
    private Boolean locked;
	
}
