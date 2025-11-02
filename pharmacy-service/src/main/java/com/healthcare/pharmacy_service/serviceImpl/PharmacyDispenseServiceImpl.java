package com.healthcare.pharmacy_service.serviceImpl;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.pharmacy_service.dto.PharmacyDispenseItemDto;
import com.healthcare.pharmacy_service.enums.ItemType;
import com.healthcare.pharmacy_service.model.PharmacyDispenseItem;
import com.healthcare.pharmacy_service.model.PharmacyPrescription;
import com.healthcare.pharmacy_service.repository.PharmaPrescriptionRepo;
import com.healthcare.pharmacy_service.repository.PharmacyDispenseItemRepo;
import com.healthcare.pharmacy_service.service.PharmacyDispenseService;

import jakarta.ws.rs.NotFoundException;

@Service
public class PharmacyDispenseServiceImpl implements PharmacyDispenseService{
	
	@Autowired private PharmacyDispenseItemRepo dispenseRepo;
	@Autowired private PharmaPrescriptionRepo pharamRepo;
	
	@Override
	public PharmacyDispenseItem getDetails(Long dispenseItemId) {
		
		return dispenseRepo.findById(dispenseItemId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Dispense Item not found"));
	}

	@Override
	public PharmacyPrescription addDetails(Long prescriptionId, PharmacyDispenseItemDto dispense) {
		PharmacyPrescription pharma = pharamRepo.findByActivePrescriptionId(prescriptionId)
					.orElseThrow(() -> new NotFoundException("Pharmacy not found"));
		
		PharmacyDispenseItem newItem = new PharmacyDispenseItem();
		newItem.setItemCode(dispense.getItemCode());
		newItem.setItemName(dispense.getItemName());
		newItem.setItemType(ItemType.valueOf(dispense.getItemType()));
		newItem.setDose(dispense.getDose());
		newItem.setQuantity(dispense.getQuantity());
		newItem.setUnitPrice(dispense.getUnitPrice());
		newItem.setTotalPrice(dispense.getQuantity().multiply(dispense.getUnitPrice()));
		
		pharma.getDispenseItems().add(newItem);
		
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (PharmacyDispenseItem e :pharma.getDispenseItems()) {
		    totalAmount = totalAmount.add(e.getTotalPrice());
		}
		
		pharma.setTotalPrice(totalAmount);
		return pharamRepo.save(pharma);
	}

	@Override
	public PharmacyDispenseItem partialUpdate(Long dispenseItemId, Map<String, Object> dispense) {
		PharmacyDispenseItem item = dispenseRepo.findByActiveDispenseItemId(dispenseItemId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Dispense Item or transaction completed."));
		
		dispense.forEach((k, v)->{
			switch(k) {
				case "itemCode":
					item.setItemCode((String)v);
					break;
				case "itemName":
					item.setItemName((String)v);
					break;
				case "itemType":
					item.setItemType(ItemType.valueOf(v.toString().toUpperCase()));
					break;
				case "dose":
					item.setDose((String)v);
					break;
				default:
					throw new NotFoundException("Doctor Details not matched");
			}
		});
		
		return dispenseRepo.save(item);
	}

	@Override
	public String deleteDetails(Long dispenseItemId) {
		dispenseRepo.findByActiveDispenseItemId(dispenseItemId)
				.orElseThrow(() -> new NotFoundException("Pharmacy Dispense Item or transaction completed."));
		dispenseRepo.deleteById(dispenseItemId);
		return "Delete Completed";
	}

}











