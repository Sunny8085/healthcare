package com.healthcare.user_service.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.healthcare.user_service.enums.Roles;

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
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;
	
	@Column(nullable = false, length = 20)
	private String userName;
	
	@Column(nullable = false, length = 20)
	private String password;
	
	@Column(nullable = false, length = 20)
	private String email;
	
	@Enumerated(EnumType.STRING)
	private Roles role;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime created_at;
	
}








