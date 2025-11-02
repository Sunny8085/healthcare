package com.healthcare.medical_record_service.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultationDto {
	
	private Long consultationId;
    private Long appointmentSlotId;
    private Long patientId;
    private Long doctorId;
    private Long roomId;
    private String status;
    private String chiefComplaint;
    private String appointmentType;
    private LocalDateTime checkedInAt;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private LocalDateTime signedAt;
    private Long medicalRecordId;

    private List<ConsultNoteDto> notes = new ArrayList<>();
    private List<ConsultDiagnosisDto> diagnoses = new ArrayList<>();
    private List<PrescriptionDto> prescriptions = new ArrayList<>();
    private List<ConsultOrderDto> orders = new ArrayList<>();
    private List<ConsultAttachmentDto> attachments = new ArrayList<>();

    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ConsultNoteDto {
        private Long noteId;
        private Integer version;
        private String subjective;
        private String objective;
        private String assessment;
        private String plan;
        private Boolean locked;
    }
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ConsultDiagnosisDto {
        private Long diagnosisId;
        private String codeSystem;
        private String code;
        private String display;
        private Boolean primaryDiagnosis;
        private Integer rank;
    }
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PrescriptionDto {
        private Long prescriptionId;
        private String medicationCode;
        private String medicationName;
        private String dose;
        private String route;
        private String frequency;
        private Integer durationDays;
        private String quantity;
        private Integer refills;
        private String instructions;
        private String status;
    }
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ConsultOrderDto {
        private Long orderId;
        private String kind;
        private String codeSystem;
        private String code;
        private String display;
        private String instructions;
        private String status;
    }
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ConsultAttachmentDto {
        private Long attachmentId;
        private String kind;
        private String fileUrl;
        private String filename;
    }
	
}
