package com.healthcare.consultation_service.service.Impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.consultation_service.dto.ConsultNoteDto;
import com.healthcare.consultation_service.model.ConsultNote;
import com.healthcare.consultation_service.model.Consultation;
import com.healthcare.consultation_service.repository.ConsultNoteRepo;
import com.healthcare.consultation_service.repository.ConsultationRepo;
import com.healthcare.consultation_service.service.ConsultNoteService;

import jakarta.ws.rs.NotFoundException;

@Service
public class ConsultNoteServiceImpl implements ConsultNoteService{
	
	@Autowired private ConsultNoteRepo noteRepo;
	@Autowired private ConsultationRepo consultRepo;
	private static final Logger logger = LogManager.getLogger(ConsultNoteServiceImpl.class);
	
	@Override
	public ConsultNote getNotes(Long noteId) {
		logger.info("Service - Checking ConsultNote details noteId: {}", noteId);
		return noteRepo.findById(noteId)
				.orElseThrow((() -> new NotFoundException("Notes not found by Id: " + noteId)));
	}

	@Override
	public ConsultNote addNotes(Long consultationId, ConsultNoteDto note) {
		logger.info("Service - Checking Consultation details consultationId: {}", consultationId);
		
		Consultation consult = consultRepo.findById(consultationId)
					.orElseThrow(() -> new NotFoundException("Consult not found By ID: " + consultationId));
		ConsultNote newNote = new ConsultNote();
		newNote.setVersion(note.getVersion());
		newNote.setSubjective(note.getSubjective());
		newNote.setAssessment(note.getAssessment());
		newNote.setPlan(note.getPlan());
		newNote.setLocked(note.getLocked());
		newNote.setObjective(note.getObjective());
		newNote.setConsultation(consult);
		
		logger.info("Service - Add new ConsultNote details note: {}", note);
		return noteRepo.save(newNote);
	}

	@Override
	public ConsultNote updateNotes(Long noteId, ConsultNoteDto note) {
		logger.info("Service - Checking ConsultNote details noteId: {}", noteId);
		
		ConsultNote consNote = noteRepo.findById(noteId)
				.orElseThrow(() -> new NotFoundException("Note not Found by Id : " + noteId));
		consNote.setVersion(note.getVersion());
		consNote.setSubjective(note.getSubjective());
		consNote.setAssessment(note.getAssessment());
		consNote.setPlan(note.getPlan());
		consNote.setLocked(note.getLocked());
		consNote.setObjective(note.getObjective());
		
		logger.info("Service - Add new ConsultNote details note: {}", note);
		return noteRepo.save(consNote);
	}

	@Override
	public String deleteNotes(Long noteId) {
		logger.info("Service - Checking ConsultNote details noteId: {}", noteId);
		
		noteRepo.findById(noteId)
			.orElseThrow(() -> new NotFoundException("Notes not found by Id : " + noteId));
		
		logger.info("Service - Delete ConsultNote details note: {}", noteId);
		noteRepo.deleteById(noteId);
		return "Notes deleted";
	}

}
