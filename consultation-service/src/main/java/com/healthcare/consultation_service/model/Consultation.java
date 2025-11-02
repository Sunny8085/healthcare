package com.healthcare.consultation_service.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.healthcare.consultation_service.emuns.AppointmentType;
import com.healthcare.consultation_service.emuns.ConsultationStatus;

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
import jakarta.persistence.UniqueConstraint;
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
@Table(name = "consultation", uniqueConstraints = {@UniqueConstraint(columnNames = {"appointment_slot_id"})})
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Consultation extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long consultationId;
	
	@Column(name = "appointment_slot_id", nullable = false)
    private Long appointmentSlotId; // appointment.slot_id

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false)
    private Long doctorId;

    private Long roomId;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ConsultationStatus status = ConsultationStatus.SCHEDULED;

    private String chiefComplaint;
    
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private AppointmentType appointmentType = AppointmentType.INITIAL_CONSULTATION;

    private LocalDateTime checkedInAt;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private LocalDateTime signedAt;

    // store the id here after writing.
    private Long medicalRecordId;
    
    @Builder.Default
    @JsonManagedReference
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ConsultNote> notes = new ArrayList<>();
    
    @Builder.Default
    @JsonManagedReference
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ConsultDiagnosis> diagnoses = new ArrayList<>();
    
    @Builder.Default
    @JsonManagedReference
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Prescription> prescriptions = new ArrayList<>();
    
    @Builder.Default
    @JsonManagedReference
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ConsultOrder> orders = new ArrayList<>();
    
    @Builder.Default
    @JsonManagedReference
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ConsultAttachment> attachments = new ArrayList<>();
	
}
