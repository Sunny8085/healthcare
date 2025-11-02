package com.healthcare.pharmacy_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.healthcare.pharmacy_service.model.PharmacyDispenseItem;

@Repository
public interface PharmacyDispenseItemRepo extends JpaRepository<PharmacyDispenseItem, Long>{
	
	@Query("SELECT d FROM PharmacyDispenseItem d join d.prescription p WHERE d.dispenseItemId = :dispenseItemId and p.status <> 'COMPLETED' and p.paymentStatus <> '21'")
	Optional<PharmacyDispenseItem> findByActiveDispenseItemId(@Param("dispenseItemId") Long dispenseItemId);
	
}
