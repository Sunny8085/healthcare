package com.healthcare.medical_record_service.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.healthcare.medical_record_service.enums.RecordType;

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
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "medical_record")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class MedicalRecord extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long recordId;
	
	@Column(nullable = false)
	private Long patientId;
	
	private Long doctorId;
	
	@Enumerated(EnumType.STRING)
	private RecordType recordType;
	
	private String fileURL;
	
	@JsonManagedReference
	@OneToMany(fetch = FetchType.LAZY,  mappedBy = "medicalRecord", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<MedicalRecordDetail> medicalRecordDetail;
	
}









