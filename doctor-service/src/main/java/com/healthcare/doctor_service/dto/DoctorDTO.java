package com.healthcare.doctor_service.dto;

import java.util.List;

import com.healthcare.doctor_service.enums.Location;
import com.healthcare.doctor_service.enums.Speciality;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDTO {
	
	@NotBlank(message = "Name is required")
    private String name;
    
	private Long userId;
	
    @NotNull(message = "Speciality is required")
    private Speciality speciality;
    
    @Pattern(regexp = "\\d{10}", message = "Contact must be a 10-digit number")
    private String contact;
    
    @NotBlank(message = "Experience is required")
    @Pattern(regexp = "\\d+", message = "Experience must be a numeric value")
    private String experience;
    
    @NotNull(message = "Location is required")
    private Location location;
	
    @NotNull(message = "Available is required")
	private Boolean available;
    
    @NotNull(message = "Duration is required")
    private Integer duration;
    
    @NotEmpty(message = "Schedule must not be empty")
    private List<DoctorScheduleDto> schedule;
	
}
