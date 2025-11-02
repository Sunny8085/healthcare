package com.healthcare.appointment_service.serviceImpl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import com.healthcare.appointment_service.client.DoctorClient;
import com.healthcare.appointment_service.client.PatientClient;
import com.healthcare.appointment_service.dto.ApiResponse;
import com.healthcare.appointment_service.dto.DoctorDto;
import com.healthcare.appointment_service.dto.DoctorUpdatedEvent;
import com.healthcare.appointment_service.enums.SlotStatus;
import com.healthcare.appointment_service.exception.FeignExceptionError;
import com.healthcare.appointment_service.exception.NotFoundException;
import com.healthcare.appointment_service.model.Appointment;
import com.healthcare.appointment_service.repository.AppointmentRepo;
import com.healthcare.appointment_service.repository.spec.AppointmentSpec;
import com.healthcare.appointment_service.service.AppointmentService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;

@Service
public class AppointmentServiceImpl implements AppointmentService{
	
	@Autowired private PatientClient patientClient;
	@Autowired private DoctorClient doctorClint;
	@Autowired private AppointmentRepo apptRepo;
	private static final Logger logger = LogManager.getLogger(AppointmentServiceImpl.class);
	
	@Override
	@Transactional(rollbackOn = Exception.class)
	public void generateAndStoreSlots(DoctorDto appointment) {
		logger.info("Service - Creating appointment details {}", appointment);
		
		List<Appointment> newAppointment = genreateAppoinment(appointment);
		logger.info("Service - Save appointment details {}", newAppointment);
		apptRepo.saveAll(newAppointment);
	}
	
	@Override
	@Transactional(rollbackOn = Exception.class)
	public void deleteStoredSlots(String doctorId) {
		logger.info("Service - Checking appointment details {}", doctorId);
		List<Appointment> appointments = apptRepo.findByDoctorIdAndCreatedAt(Long.parseLong(doctorId), LocalDate.now().atStartOfDay());
		List<Long> ids = appointments.stream().map(e -> e.getSlotId()).collect(Collectors.toList());
		logger.info("Service - Deleting Appointment details by doctor Id: {} | {}", doctorId, ids);
		apptRepo.deleteAllById(ids);
	}
	
	@Override
	@Transactional(rollbackOn = Exception.class)
	@CircuitBreaker(name = "doctorPatientService", fallbackMethod = "doctorPatientServiceFallback")
	public void editStoredSlots(DoctorUpdatedEvent doctor) {
		logger.info("Service - called with DoctorUpdatedEvent: {} {}", doctor);
		List<Appointment> appt = apptRepo.findByDoctorIdAndCreatedAt(doctor.getDoctorId(), LocalDate.now().atStartOfDay());
		logger.info("Service - Found appointments for doctorId {} on date {}", appt.size(), doctor.getDoctorId(), LocalDate.now());
		
		if(doctor.getUpdatedFields().containsKey("available")) {
			appt.stream().forEach(a -> {
				if((Boolean) doctor.getUpdatedFields().get("available")) {
					a.setStatus(SlotStatus.AVAILABLE);
					apptRepo.saveAll(appt);
				}
				else {
					a.setStatus(SlotStatus.CANCELLED);
					apptRepo.saveAll(appt);
				}	
			});
			
		logger.info("Service - Updated appointment statuses to {}", doctor);
		}
		if(doctor.getUpdatedFields().containsKey("duration")) {
			logger.info("Service - Deleting appointment details: {}", appt);
			apptRepo.deleteAllById(appt.stream().map(a -> a.getSlotId()).collect(Collectors.toList()));
			ApiResponse<DoctorDto> doctorDetails = doctorClint.getDoctorByDoctorId(doctor.getDoctorId());
			List<Appointment> newAppointment = genreateAppoinment(doctorDetails.getData());
			
			logger.info("Service - Save New appointment details: {}", appt);
			apptRepo.saveAll(newAppointment);
		}
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	@CircuitBreaker(name = "doctorPatientService", fallbackMethod = "doctorPatientServiceFallback")
	public void editStoredSchedulSlots(DoctorUpdatedEvent doctor) {
		List<Appointment> appt = apptRepo.findByDoctorIdAndCreatedAt(doctor.getDoctorId(), LocalDate.now().atStartOfDay());
		
		if(doctor.getUpdatedFields().containsKey("day") || 
				doctor.getUpdatedFields().containsKey("startTime") || 
				doctor.getUpdatedFields().containsKey("endTime")) {
			
			logger.info("Service - Appointment by Id: {}", appt);
			apptRepo.deleteAllById(appt.stream().map(a -> a.getSlotId()).collect(Collectors.toList()));
			ApiResponse<DoctorDto> doctorDetails = doctorClint.getDoctorByDoctorId(doctor.getDoctorId());
			List<Appointment> newAppointment = genreateAppoinment(doctorDetails.getData());
			
			logger.info("Service - Save new appointment details: {}", newAppointment);
			apptRepo.saveAll(newAppointment);
		}
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public void deleteStoredSchedulSlots(Long scheduleId) {
		List<Appointment> appt = apptRepo.findByScheduleIdAndCreatedAt(scheduleId, LocalDate.now().atStartOfDay());
		List<Long> slotIds = appt.stream().map(a -> a.getSlotId()).collect(Collectors.toList());
		
		logger.info("Service - Delete appointment details by Slot Id: {}", slotIds);
		apptRepo.deleteAllById(slotIds);
	}
	
	//common method for generation appointment
	private List<Appointment> genreateAppoinment(DoctorDto appointment){
		List<Appointment> newAppointment = new ArrayList<>();
		if(appointment.getAvailable() == true) {
			appointment.getSchedule().stream().forEach(
				a -> {
					LocalTime currentTime = a.getStartTime().plusMinutes(appointment.getDuration());
					while(currentTime.isBefore(a.getEndTime()) || currentTime.equals(a.getEndTime())) {
						Appointment appt = new Appointment();
						appt.setDoctorId(appointment.getDoctorId());
						for(int i = 0; i < appointment.getSchedule().size(); i++) {
							if(LocalDate.now().plusDays(i).getDayOfWeek().toString() == a.getDay()) {
								appt.setSlotDate(LocalDate.now().plusDays(i));
								break;
							}
						}
						appt.setScheduleId(a.getScheduleId());
						appt.setSlotTime(currentTime);
						appt.setDuration(appointment.getDuration());
						appt.setDay(a.getDay());
						currentTime = currentTime.plusMinutes(appointment.getDuration());
						for(int i = 0; i < 7; i++) {
							if(LocalDate.now().plusDays(i).getDayOfWeek().toString().equals(a.getDay())) {
								appt.setSlotDate(LocalDate.now().plusDays(i));
								break;
							}	
						}
						
						logger.info("Service - Adding appointment detail to list {}", appt);
						newAppointment.add(appt);
					}
				}
			);
		}
		return newAppointment;
	}
	
	@Override
	public Boolean checkAppointmentByDoctorId(Long doctorId) {
		logger.info("Service - Checking doctor appointment details by Doctor Id: {}", doctorId);
		return apptRepo.existsByDoctorId(doctorId);
	}

	@Override
	public Appointment getAppointment(Long slotId) {
		logger.info("Service - Geting appointment details by Slot Id: {}", slotId);
		return apptRepo.findById(slotId)
				.orElseThrow(() -> new NotFoundException("Invalid input"));
	}

	@Override
	public Page<Appointment> filterAppointment(Long patientId, Long doctorId, String day, String status,
			LocalDate startDate, LocalDate endDate, Integer page, Integer size, String sortDir) {
		
		logger.info("Service - Apply Filter appointment details by patientId, doctorId, day, status, startDate, endDate: {} | {} | {} | {} | {} | {}",
				patientId, doctorId, day, status, startDate, endDate);
		Specification<Appointment> appointment = AppointmentSpec.hasPatientId(patientId)
				.and(AppointmentSpec.hasDoctorId(doctorId))
				.and(AppointmentSpec.hasDay(day))
				.and(AppointmentSpec.hasStatus(status))
				.and(AppointmentSpec.hasDateBetween(startDate, endDate));
		
		Sort sort = Sort.by(Sort.Order.asc("day"), Sort.Order.desc("slotDate"));
	    Pageable pageable = PageRequest.of(page, size, sort);
		
	    logger.info("Service - Apply Filter appointment details by: {}", appointment);
		return apptRepo.findAll(appointment, pageable);
	}

	@Override
	@Retryable(
			retryFor = { PessimisticLockingFailureException.class, OptimisticLockingFailureException.class },
		    maxAttempts = 10, backoff = @Backoff(delay = 1000))
	@Transactional(rollbackOn = Exception.class)
	@CircuitBreaker(name = "doctorPatientService", fallbackMethod = "doctorPatientServiceFallback")
	public Appointment bookSlot(Long slotId, Long doctorId, Long patientId) {
		
		logger.info("Service - Checking Sloat availity By Sloat ID: {}", slotId);
		Appointment app = apptRepo.findByIdAndSlot(slotId, List.of(SlotStatus.CANCELLED, SlotStatus.AVAILABLE))
				.orElseThrow(() -> new NotFoundException("Slot not found."));
		
		if(doctorClint.checkDoctorByDoctorId(doctorId).getData() && 
				patientClient.checkPatientByPatientId(patientId).getData()) {
			app.setDoctorId(doctorId);
			app.setPatientId(patientId);
			app.setStatus(SlotStatus.BOOKED);
			
			logger.info("Service - Booking Sloat By Sloat ID: {}", app);
			return apptRepo.save(app);
		}else {
			logger.error("Service - Some Doctor deatils and patient details are wrong :doctorId {} | patientId {}", doctorId, patientId);
			throw new NotFoundException("Doctor id and Patient id are invalid");
		}
	}

	@Override
	public Appointment updateSlot(Long slotId, String status) {
		logger.info("Service - Checking Sloat detail by Id: {}", slotId);
		
		Appointment app = apptRepo.findById(slotId)
				.orElseThrow(() -> new NotFoundException("Slot not found"));
		SlotStatus slotStatus;
	    try {
	        slotStatus = SlotStatus.valueOf(status.toUpperCase());
	    } catch (IllegalArgumentException e) {
	    	logger.error("Unrelated status code : {}",status );
	        throw new NotFoundException("Invalid slot status: " + status);
	    }
	    app.setStatus(slotStatus);
	    logger.info("Service - Update Sloat By Sloat ID: {}", slotStatus);
		return apptRepo.save(app);
	}

	////fall back method
	public Appointment doctorPatientServiceFallback(Long slotId, Long doctorId, Long patientId, Throwable t) {
		logger.warn("Fallback triggered for Doctor Patient due to: {}", t.getMessage());
	    throw new FeignExceptionError("Doctor Patient Service is unavailable. Please try again later.");
	}
	
	public Appointment doctorPatientServiceFallback(DoctorUpdatedEvent doctor, Throwable t) {
		logger.warn("Fallback triggered for Doctor Patient due to: {}", t.getMessage());
		throw new FeignExceptionError("Doctor Patient Service is unavailable. Please try again later.");
	}
	
}









