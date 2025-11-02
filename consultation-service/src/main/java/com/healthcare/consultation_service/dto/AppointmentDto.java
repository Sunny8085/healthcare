package com.healthcare.consultation_service.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.healthcare.consultation_service.emuns.SlotStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDto {
	
	private Long slotId;
	private Long scheduleId;
	private Long doctorId;
	private Long patientId;
	
	private LocalDate slotDate;
	private LocalTime slotTime;
	
	private Integer duration;
	
	private String day;
	
	private SlotStatus status;
	
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
}


