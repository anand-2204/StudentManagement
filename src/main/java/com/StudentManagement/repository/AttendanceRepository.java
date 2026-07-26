package com.StudentManagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StudentManagement.entity.Attendance;
import com.StudentManagement.entity.Enrollments;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByEnrollmentAndDate(Enrollments enrollment, LocalDate date);
    List<Attendance> findByEnrollmentId(Long enrollmentId);
    List<Attendance> findByDate(LocalDate date);
}
