package com.healthcare.consultation_service.service;

import com.healthcare.consultation_service.dto.ConsultDiagnosisDto;
import com.healthcare.consultation_service.model.ConsultDiagnosis;

public interface ConsultDiagnosisService {

	ConsultDiagnosis getDetails(Long diagnosisId);

	ConsultDiagnosis addDetails(Long diagnosisId, ConsultDiagnosisDto diagnosis);

	ConsultDiagnosis updateDetails(Long diagnosisId, ConsultDiagnosisDto diagnosis);

	String deleteDetails(Long diagnosisId);

}
