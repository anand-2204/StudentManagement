package com.StudentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentManagement.entity.Courses;
import com.StudentManagement.entity.Enrollments;
import com.StudentManagement.entity.Students;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollments, Long> {
    boolean existsByStudentAndCourse(Students student, Courses course);
}
