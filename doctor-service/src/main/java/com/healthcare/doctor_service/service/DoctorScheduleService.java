package com.healthcare.doctor_service.service;

import java.util.Map;

import com.healthcare.doctor_service.model.DoctorSchedule;

public interface DoctorScheduleService {

	String deleteSechdule(Long scheduleId);

	DoctorSchedule updateSchedule(Long scheduleId, Map<String, Object> updated);
	
}
