package com.healthcare.consultation_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.healthcare.consultation_service.emuns.ConsultationStatus;
import com.healthcare.consultation_service.emuns.OrderKind;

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
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "consult_order")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class ConsultOrder extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderId;
	
	@JsonBackReference
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;
	
    @Enumerated(EnumType.STRING)
    private OrderKind kind;

    private String codeSystem; // LOINC/CPT/local
    private String code;
    private String display;

    @Column(columnDefinition = "text")
    private String instructions; // e.g., fasting, priority
    
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ConsultationStatus status = ConsultationStatus.ORDERED;

	
}
