package com.healthcare.consultation_service.service.Impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.consultation_service.dto.ConsultOrderDto;
import com.healthcare.consultation_service.emuns.ConsultationStatus;
import com.healthcare.consultation_service.model.ConsultOrder;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.repository.ConsultOrderRepo;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.service.ConsultOrderService;

import jakarta.ws.rs.NotFoundException;

@Service
public class ConsultOrderServiceImpl implements ConsultOrderService{
	
	@Autowired private ConsultOrderRepo orderRepo;
	@Autowired private ConsultationRepo consultRepo;
	private static final Logger logger = LogManager.getLogger(ConsultOrderServiceImpl.class);

	@Override
	public ConsultOrder getDetail(Long orderId) {
		logger.info("Service - Checking ConsultOrder details orderId: {}", orderId);
		return orderRepo.findById(orderId)
				.orElseThrow(() -> new NotFoundException("Consult Order not found by ID : " + orderId));
	}

	@Override
	public ConsultOrder addDetail(Long consultationId, ConsultOrderDto order) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation consult = consultRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("consultation not found by Id: "+ consultationId));
		ConsultOrder newOrder = new ConsultOrder();
		newOrder.setKind(order.getKind());
		newOrder.setCodeSystem(order.getCodeSystem());
		newOrder.setCode(order.getCode());
		newOrder.setDisplay(order.getDisplay());
		newOrder.setInstructions(order.getInstructions());
		newOrder.setConsultation(consult);
		
		logger.info("Service - Add new ConsultOrder details order: {}", newOrder);
		return orderRepo.save(newOrder);
	}

	@Override
	public ConsultOrder updateDetail(Long orderId, ConsultOrderDto order) {
		logger.info("Service - Checking ConsultOrder details consultationId: {}", orderId);
		
		ConsultOrder consOrder = orderRepo.findById(orderId)
		.orElseThrow(() -> new NotFoundException("Consult Order not found by ID : " + orderId));
		
		consOrder.setKind(order.getKind());
		consOrder.setCodeSystem(order.getCodeSystem());
		consOrder.setCode(order.getCode());
		consOrder.setDisplay(order.getDisplay());
		consOrder.setInstructions(order.getInstructions());
		consOrder.setStatus(ConsultationStatus.valueOf(order.getStatus().toString()));
		logger.info("Service - Update ConsultOrder details order: {}", consOrder);
		
		return orderRepo.save(consOrder);
	}

	@Override
	public String deleteDetail(Long orderId) {
		logger.info("Service - Checking ConsultOrder details orderId: {}", orderId);
		
		orderRepo.findById(orderId)
		.orElseThrow(() -> new NotFoundException("Consult Order not found by ID : " + orderId));
		
		logger.info("Service - Delete ConsultOrder details orderId: {}", orderId);
		orderRepo.deleteById(orderId);
		return "Consult Order deleted";
	}

}





