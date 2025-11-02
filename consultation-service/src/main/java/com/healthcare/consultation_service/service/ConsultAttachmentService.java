package com.healthcare.consultation_service.service;

import com.healthcare.consultation_service.dto.ConsultAttachmentDto;
import com.healthcare.consultation_service.model.ConsultAttachment;

public interface ConsultAttachmentService {

	ConsultAttachment getDetails(Long attachmentId);

	ConsultAttachment addDetails(Long consultationId, ConsultAttachmentDto attachment);

	ConsultAttachment updateDetails(Long attachmentId, ConsultAttachmentDto attachment);

	String deleteDetails(Long attachmentId);

}
