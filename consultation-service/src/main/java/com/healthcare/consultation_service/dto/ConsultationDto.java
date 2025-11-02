package com.healthcare.consultation_service.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.healthcare.consultation_service.emuns.AppointmentType;
import com.healthcare.consultation_service.emuns.ConsultationStatus;
import com.healthcare.consultation_service.model.ConsultAttachment;
import com.healthcare.consultation_service.model.ConsultDiagnosis;
import com.healthcare.consultation_service.model.ConsultNote;
import com.healthcare.consultation_service.model.ConsultOrder;
import com.healthcare.consultation_service.model.Prescription;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultationDto {
	
	private Long appointmentSlotId;
    private Long patientId;
    private Long doctorId;
    private Long roomId;
    private ConsultationStatus status;
    private String chiefComplaint;
    private AppointmentType appointmentType;
    private LocalDateTime checkedInAt;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private LocalDateTime signedAt;
	
    private List<ConsultNote> notes = new ArrayList<>();
    private List<ConsultDiagnosis> diagnoses = new ArrayList<>();
    private List<Prescription> prescriptions = new ArrayList<>();
    private List<ConsultOrder> orders = new ArrayList<>();
    private List<ConsultAttachment> attachments = new ArrayList<>();
    
}
