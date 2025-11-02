package com.healthcare.consultation_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.healthcare.consultation_service.emuns.PrescriptionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "prescriptions")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Prescription extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long prescriptionId;
	
	@JsonBackReference
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;
	
    private String medicationCode;
    
    @Column(nullable = false)
    private String medicationName;
    
    @Column(nullable = false)
    private String dose;
    
    @Column(nullable = false)
    private String route;
    
    @Column(nullable = false)
    private String frequency;
    
    @Column(nullable = false)
    private Integer durationDays;
    
    private String quantity;
    
    private Integer refills;
    
    @Column(columnDefinition = "text")
    private String instructions;
    
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private PrescriptionStatus status = PrescriptionStatus.DRAFT;

}






