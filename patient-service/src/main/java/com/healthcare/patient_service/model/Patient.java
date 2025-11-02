package com.healthcare.patient_service.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "patient")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId;
	
	@Column(nullable = false, length = 50)
	private Long userId;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(nullable = false, length = 50)
	private String gender;
	
	@Column(nullable = false, length = 50)
	private String dob;
	
	@Column(nullable = false, length = 50)
	private String mobileNo;
	
	@Column(nullable = false, length = 100)
	private String address;
	
	@Column(nullable = false, length = 50, unique = true)
	private String nhId;
	
	@Column(nullable = false, length = 50)
	private String insuranceNo;
	
	@Column(nullable = false, length =  50, unique = true)
	private String aadharNo;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updatedAt;
	
}








