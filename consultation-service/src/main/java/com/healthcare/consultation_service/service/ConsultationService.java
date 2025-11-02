package com.healthcare.consultation_service.service;

import java.util.Map;

import com.healthcare.consultation_service.dto.ConsultationDto;
import com.healthcare.consultation_service.model.Consultation;

public interface ConsultationService {

	Consultation approveConsult(Long slotId, Long roomId);
	
	Consultation getConsultationDetails(Long consultationId);

	Consultation updateConsultationDetails(Long consultationId, ConsultationDto consultation);

	Consultation partialUpdaet(Long consultationId, Map<String, Object> updates);

	String deleteConsultation(Long consultationId);

	Consultation endConsultationDetails(Long consultationId);

	Boolean checkConsult(Long consultationId, Long patientId, Long doctorId);


}
