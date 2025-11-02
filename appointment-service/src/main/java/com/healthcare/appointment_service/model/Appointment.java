package com.healthcare.appointment_service.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.healthcare.appointment_service.enums.SlotStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "appointment")
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long slotId;
	
	@Column(nullable = false)
	private Long scheduleId;
	
	@Column(nullable = false)
	private Long doctorId;
	
	private Long patientId;
	
	@Column(nullable = false)
	private LocalDate slotDate;
	
	@Column(nullable = false)
	private LocalTime slotTime;
	
	@Column(nullable = false)
	private Integer duration;
	
	@Column(nullable = false)
	private String day;
	
	@Enumerated(EnumType.STRING)
	private SlotStatus status = SlotStatus.AVAILABLE;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updatedAt;
	
}











