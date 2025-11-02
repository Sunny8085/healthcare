package com.healthcare.appointment_service.dto;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorScheduleDto {
	
	private Long scheduleId;
	private String day;
	private LocalTime startTime;
	private LocalTime endTime;
	
}
