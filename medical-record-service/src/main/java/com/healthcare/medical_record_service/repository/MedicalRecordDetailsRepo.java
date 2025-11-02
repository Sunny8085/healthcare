package com.healthcare.medical_record_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.medical_record_service.model.MedicalRecordDetail;

@Repository
public interface MedicalRecordDetailsRepo extends JpaRepository<MedicalRecordDetail, Long>{

}
