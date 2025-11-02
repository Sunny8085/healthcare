package com.healthcare.consultation_service.service;

import com.healthcare.consultation_service.dto.ConsultOrderDto;
import com.healthcare.consultation_service.model.ConsultOrder;

public interface ConsultOrderService {

	ConsultOrder getDetail(Long orderId);

	ConsultOrder addDetail(Long consultationId, ConsultOrderDto order);

	ConsultOrder updateDetail(Long orderId,ConsultOrderDto order);

	String deleteDetail(Long orderId);

}
