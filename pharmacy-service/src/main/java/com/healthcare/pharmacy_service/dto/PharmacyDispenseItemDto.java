package com.healthcare.pharmacy_service.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PharmacyDispenseItemDto {
	
	private String itemCode;
    private String itemName;
    private String itemType;
    private String dose; 
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
	
}
