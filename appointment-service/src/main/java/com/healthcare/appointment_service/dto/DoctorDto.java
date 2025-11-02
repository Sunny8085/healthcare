package com.healthcare.appointment_service.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDto {
	
	private Long doctorId;
	private Long userId;
	private String name;
	private String speciality;
	private String contact;
	private String location;
	private Boolean available;
	private String experience;
	private Integer duration;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private List<DoctorScheduleDto> schedule;
	
}
