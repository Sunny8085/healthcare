package com.healthcare.pharmacy_service.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.healthcare.pharmacy_service.enums.PrescriptionStatus;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pharmacy_prescriptions")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class PharmacyPrescription extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long prescriptionId;
	
	@Column(nullable = false)
	private Long patientId;
	
	@Column(nullable = false)
	private Long doctorId;
	
	@Column(nullable = false)
	private Long consultationId;
	
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	PrescriptionStatus status;
	
	private String responseId;
	
	private String referenceId;
	
	private String paymentStatus;
	
	@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PharmacyDispenseItem> dispenseItems = new ArrayList<>();
	
}
