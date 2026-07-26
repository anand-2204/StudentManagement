package com.StudentManagement.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.entity.Enrollments;
import com.StudentManagement.entity.Grades;
import com.StudentManagement.entity.Students;
import com.StudentManagement.repository.EnrollmentRepository;
import com.StudentManagement.repository.GradesRepository;
import com.StudentManagement.repository.StudentsRepository;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentsSevice {

    private static final Logger logger = LoggerFactory.getLogger(StudentsSevice.class);

    @Autowired
    private StudentsRepository studentsRepository;
    
    @Autowired
    private EnrollmentRepository  enrollmentRepository;
    

	@Autowired
	private GradesRepository gradesRepository;


    // GET all students (paginated + search)
    public Page<Students> getAllStudents(String search, Pageable pageable) {
        try {
            logger.info("Fetching students. Search: {}", search);

            if (search != null && !search.isEmpty()) {
                return studentsRepository.searchStudents(search, pageable);
            }
            return studentsRepository.findAll(pageable);

        } catch (Exception e) {
            logger.error("Error while fetching students", e);
            throw new RuntimeException("Failed to fetch students");
        }
    }

    // GET student by ID
    public Students getStudentById(Long id) {
        try {
            logger.info("Fetching student with ID: {}", id);

            return studentsRepository.findById(id)
                    .orElseThrow(() -> {
                        logger.warn("Student not found with ID: {}", id);
                        return new RuntimeException("Student not found with ID: " + id);
                    });

        } catch (Exception e) {
            logger.error("Error fetching student with ID: {}", id, e);
            throw new RuntimeException("Failed to fetch student");
        }
    }

    // CREATE student
    public Students createStudent(Students student) {
        try {
            logger.info("Creating new student with roll number: {}", student.getRollNumber());

            return studentsRepository.save(student);

        } catch (Exception e) {
            logger.error("Error creating student", e);
            throw new RuntimeException("Failed to create student");
        }
    }

    // UPDATE student
    public Students updateStudent(Long id, Students updatedStudent) {
        try {
            logger.info("Updating student with ID: {}", id);

            Students existing = getStudentById(id);

            existing.setUserId(updatedStudent.getUserId());
            existing.setRollNumber(updatedStudent.getRollNumber());
            existing.setDateOfBirth(updatedStudent.getDateOfBirth());
            existing.setPhone(updatedStudent.getPhone());
            existing.setAddress(updatedStudent.getAddress());
            existing.setPhotoUrl(updatedStudent.getPhotoUrl());
            existing.setEnrollmentDate(updatedStudent.getEnrollmentDate());
            existing.setActive(updatedStudent.getActive());

            return studentsRepository.save(existing);

        } catch (Exception e) {
            logger.error("Error updating student with ID: {}", id, e);
            throw new RuntimeException("Failed to update student");
        }
    }

    // SOFT DELETE
    public void deleteStudent(Long id) {
        try {
            logger.info("Deleting (soft) student with ID: {}", id);

            Students student = getStudentById(id);
            student.setActive(false);

            studentsRepository.save(student);

        } catch (Exception e) {
            logger.error("Error deleting student with ID: {}", id, e);
            throw new RuntimeException("Failed to delete student");
        }
    }

	
    
    public Optional<Enrollments> getStudentCourses(Long studentId) {
        logger.info("Fetching courses for student ID: {}", studentId);

        getStudentById(studentId); 

        return enrollmentRepository.findById(studentId);
    }

    public List<Grades> getStudentGrades(Long studentId) {
        logger.info("Fetching grades for student ID: {}", studentId);

        getStudentById(studentId); 

        return gradesRepository.findByEnrollment_Student_Id(studentId);
    }
	
    
    
    
    
}
