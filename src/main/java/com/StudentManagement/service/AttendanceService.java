package com.StudentManagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.entity.Attendance;
import com.StudentManagement.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public Attendance markAttendance(Attendance attendance) {
        // Prevent duplicate attendance
        if (attendanceRepository.existsByEnrollmentAndDate(attendance.getEnrollment(), attendance.getDate())) {
            throw new RuntimeException("Attendance already marked for this student on " + attendance.getDate());
        }
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByEnrollment(Long enrollmentId) {
        return attendanceRepository.findByEnrollmentId(enrollmentId);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }
}
