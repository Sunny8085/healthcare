package com.healthcare.medical_record_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.medical_record_service.model.MedicalRecord;

@Repository
public interface MedicalRecordRepo extends JpaRepository<MedicalRecord, Long>{

}
