package com.healthcare.consultation_service.service.Impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.consultation_service.dto.ConsultDiagnosisDto;
import com.healthcare.consultation_service.model.ConsultDiagnosis;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.repository.ConsultDiagnosisRepo;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.service.ConsultDiagnosisService;

import jakarta.ws.rs.NotFoundException;

@Service
public class ConsultDiagnosisServiceImpl implements ConsultDiagnosisService{
	
	@Autowired private ConsultDiagnosisRepo diagnoRepo;
	@Autowired private ConsultationRepo consultRepo;
	private static final Logger logger = LogManager.getLogger(ConsultDiagnosisServiceImpl.class);
	
	@Override
	public ConsultDiagnosis getDetails(Long diagnosisId) {
		logger.info("Service - Checking ConsultDiagnosis details diagnosisId: {}", diagnosisId);
		return diagnoRepo.findById(diagnosisId)
				.orElseThrow(() -> new NotFoundException("Diagnosis details not found by Id: " + diagnosisId));
	}

	@Override
	public ConsultDiagnosis addDetails(Long consultationId, ConsultDiagnosisDto diagnosis) {
		logger.info("Service - Checking Consult details consultationId: {}", consultationId);
		
		Consultation consult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consultation details not foind by Id: " + consultationId));
		ConsultDiagnosis dio = new ConsultDiagnosis();
		dio.setConsultation(consult);
		dio.setCodeSystem(diagnosis.getCodeSystem());
		dio.setCode(diagnosis.getCode());
		dio.setDisplay(diagnosis.getDisplay());
		dio.setPrimaryDiagnosis(diagnosis.getPrimaryDiagnosis());
		dio.setRank(diagnosis.getRank());
		
		logger.info("Service - Add new ConsultDiagnosis details diagnosis: {}", dio);
		return diagnoRepo.save(dio);
	}

	@Override
	public ConsultDiagnosis updateDetails(Long diagnosisId, ConsultDiagnosisDto diagnosis) {
		logger.info("Service - Checking ConsultDiagnosis details diagnosisId: {}", diagnosisId);
		
		ConsultDiagnosis dio = diagnoRepo.findById(diagnosisId)
				.orElseThrow(() -> new NotFoundException("Consult Diagnosis not found by ID: " + diagnosisId));
		dio.setCodeSystem(diagnosis.getCodeSystem());
		dio.setCode(diagnosis.getCode());
		dio.setDisplay(diagnosis.getDisplay());
		dio.setPrimaryDiagnosis(diagnosis.getPrimaryDiagnosis());
		
		logger.info("Service - Update ConsultDiagnosis details diagnosis: {}", diagnosis);
		return diagnoRepo.save(dio);
	}

	@Override
	public String deleteDetails(Long diagnosisId) {
		logger.info("Service - Checking ConsultDiagnosis details diagnosisId: {}", diagnosisId);
		
		diagnoRepo.findById(diagnosisId)
			.orElseThrow(() -> new NotFoundException("Diagnosis details not found by Id: " + diagnosisId));
		
		logger.info("Service - Delete ConsultDiagnosis details diagnosisId: {}", diagnosisId);
		diagnoRepo.deleteById(diagnosisId);
		return "Diagnosis detail deleted";
	}

}
