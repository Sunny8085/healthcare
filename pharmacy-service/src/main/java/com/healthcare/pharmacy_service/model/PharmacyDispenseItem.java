package com.healthcare.pharmacy_service.model;

import java.math.BigDecimal;

import com.healthcare.pharmacy_service.enums.ItemType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pharmacy_dispense")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class PharmacyDispenseItem extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dispenseItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private PharmacyPrescription prescription;

    @Column(nullable = false)
    private String itemCode;

    @Column(nullable = false)
    private String itemName;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemType itemType;

    private String dose; 

    @Column(nullable = false)
    private BigDecimal quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

	
}
