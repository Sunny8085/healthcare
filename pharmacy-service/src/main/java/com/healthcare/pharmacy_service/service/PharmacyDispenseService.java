package com.healthcare.pharmacy_service.service;

import java.util.Map;

import com.healthcare.pharmacy_service.dto.PharmacyDispenseItemDto;
import com.healthcare.pharmacy_service.model.PharmacyDispenseItem;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;

public interface PharmacyDispenseService {

	PharmacyDispenseItem getDetails(Long dispenseItemId);

	PharmacyPrescription addDetails(Long prescriptionId, PharmacyDispenseItemDto dispense);

	PharmacyDispenseItem partialUpdate(Long dispenseItemId, Map<String, Object> dispense);

	String deleteDetails(Long dispenseItemId);

}
