package com.healthcare.consultation_service.service;

import com.healthcare.consultation_service.dto.ConsultNoteDto;
import com.healthcare.consultation_service.model.ConsultNote;

public interface ConsultNoteService {

	ConsultNote getNotes(Long noteId);

	ConsultNote addNotes(Long consultationId, ConsultNoteDto note);

	ConsultNote updateNotes(Long noteId, ConsultNoteDto note);

	String deleteNotes(Long noteId);

}
