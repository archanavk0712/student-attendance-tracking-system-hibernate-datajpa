package com.dyashin.attendancesystem.service;

import java.time.LocalDate;

public interface AttendanceService {

	void markAttendance(int studentId, LocalDate date, boolean present);

	double getAttendancePercentage(int studentId);
}
