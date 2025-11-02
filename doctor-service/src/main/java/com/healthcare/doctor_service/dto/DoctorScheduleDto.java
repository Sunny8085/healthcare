package com.healthcare.doctor_service.dto;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.healthcare.doctor_service.enums.Day;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorScheduleDto {
	
	private Day day;
	
	@JsonFormat(pattern = "HH:mm:ss")
    private LocalTime startTime;
    
	@JsonFormat(pattern = "HH:mm:ss")
    private LocalTime endTime;
    
}
