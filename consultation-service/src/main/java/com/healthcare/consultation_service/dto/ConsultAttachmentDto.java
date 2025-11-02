package com.healthcare.consultation_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultAttachmentDto {
	
	private String kind;
    private String fileUrl;
    private String filename;
	
}
