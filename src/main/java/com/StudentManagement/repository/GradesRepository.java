package com.StudentManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentManagement.entity.Grades;

@Repository
public interface GradesRepository extends JpaRepository<Grades, Long> {

    List<Grades> findByEnrollmentStudentId(Long studentId);

	List<Grades> findByEnrollment_Student_Id(Long studentId);

}
