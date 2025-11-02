package com.healthcare.doctor_service.model;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.healthcare.doctor_service.enums.Location;
import com.healthcare.doctor_service.enums.Speciality;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "doctor")
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long doctorId;
	
	@Column(nullable = false)
	private Long userId;
	
	@Column(length = 50, nullable = false)
	private String name;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Speciality speciality;
	
	@Column(length = 20, nullable = false)
	private String contact;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Location location;
	
	@Column(nullable = false)
	private Boolean available;
	
	@Column(length = 50, nullable = false)
	private String experience;
	
	@Column(nullable = false)
	private Integer duration;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updatedAt;
	
	@JsonManagedReference
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<DoctorSchedule> schedule;
	
}











