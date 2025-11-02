package com.healthcare.consultation_service.service.Impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.consultation_service.dto.ConsultAttachmentDto;
import com.healthcare.consultation_service.model.ConsultAttachment;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.repository.ConsultAttachmentRepo;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.service.ConsultAttachmentService;

import jakarta.ws.rs.NotFoundException;

@Service
public class ConsultAttachmentServiceImpl implements ConsultAttachmentService{
	
	@Autowired private ConsultAttachmentRepo attachRepo;
	@Autowired private ConsultationRepo consutRepo;
	private static final Logger logger = LogManager.getLogger(ConsultAttachmentServiceImpl.class);
	
	@Override
	public ConsultAttachment getDetails(Long attachmentId) {
		logger.info("Service - Checking ConsultAttachment details attachmentId: {}", attachmentId);
		return attachRepo.findById(attachmentId)
				.orElseThrow(()-> new NotFoundException("Consult Attachment not found by ID: " + attachmentId));
	}

	@Override
	public ConsultAttachment addDetails(Long consultationId, ConsultAttachmentDto attachment) {
		logger.info("Service - Checking consultation details consultation Id: {}", consultationId);
		Consultation consult = consutRepo.findById(consultationId)
				.orElseThrow(() -> new NotFoundException("Consult not found by ID: " + consultationId));
		
		ConsultAttachment attach = new ConsultAttachment();
		attach.setKind(attachment.getKind());
		attach.setFilename(attachment.getFilename());
		attach.setFileUrl(attachment.getFileUrl());
		attach.setConsultation(consult);
		
		logger.info("Service - Save new ConsultAttachment details consult: {}", attach);
		return attachRepo.save(attach);
	}

	@Override
	public ConsultAttachment updateDetails(Long attachmentId, ConsultAttachmentDto attachment) {
		logger.info("Service - Checking ConsultAttachment details attachmentId: {}", attachmentId);
		
		ConsultAttachment attach = attachRepo.findById(attachmentId)
				.orElseThrow(() -> new NotFoundException("Consult Attachment not found by ID:" + attachmentId));
		attach.setKind(attachment.getKind());
		attach.setFilename(attachment.getFilename());
		attach.setFileUrl(attachment.getFileUrl());
		
		logger.info("Service - Update ConsultAttachment details attach: {}", attach);
		return attachRepo.save(attach);
	}

	@Override
	public String deleteDetails(Long attachmentId) {
		logger.info("Service - Checking ConsultAttachment details attachmentId: {}", attachmentId);
		
		attachRepo.findById(attachmentId)
				.orElseThrow(()-> new NotFoundException("ConsultAttachment not found by ID: "+attachmentId));
		
		logger.info("Service - Delete ConsultAttachment details attachmentId: {}", attachmentId);
		attachRepo.deleteById(attachmentId);
		return "Consult Attachment deleted";
	}

}
