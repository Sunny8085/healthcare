package com.healthcare.medical_record_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.healthcare.medical_record_service.enums.FieldName;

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
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "medical_record_detail")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class MedicalRecordDetail extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long detailId;
	
	@Enumerated(EnumType.STRING)
	private FieldName fieldName;
	
	@Column(nullable = false)
	private String fieldValue;
	
	@Column(columnDefinition = "text")
	private String notes;
	
	@JsonBackReference
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "recordId", referencedColumnName = "recordId", nullable = false)
	private MedicalRecord medicalRecord;
	
}









