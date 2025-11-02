package com.healthcare.consultation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.consultation_service.model.ConsultDiagnosis;

@Repository
public interface ConsultDiagnosisRepo extends JpaRepository<ConsultDiagnosis, Long>{

}
