package com.StudentManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.entity.Courses;
import com.StudentManagement.entity.Users;
import com.StudentManagement.enums.Role;
import com.StudentManagement.repository.CoursesRepository;
import com.StudentManagement.repository.UsersRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CoursesService {

    private static final Logger logger = LoggerFactory.getLogger(CoursesService.class);

    @Autowired
    private CoursesRepository coursesRepository;

    @Autowired
    private UsersRepository usersRepository;

    // ✅ GET all courses
    public List<Courses> getAllCourses() {
        logger.info("Fetching all courses");
        return coursesRepository.findAll();
    }

    // ✅ CREATE course
    public Courses createCourse(Courses course) {
        logger.info("Creating course: {}", course.getName());

        if (course.getTeacher() != null) {
            Long teacherId = course.getTeacher().getId();

            Users teacher = usersRepository.findById(teacherId)
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));

            // ✅ validate role
            if (teacher.getRole() != Role.TEACHER) {
                throw new RuntimeException("User is not a TEACHER");
            }

            course.setTeacher(teacher);
        }

        return coursesRepository.save(course);
    }

    // ✅ UPDATE course
    public Courses updateCourse(Long id, Courses updatedCourse) {
        logger.info("Updating course ID: {}", id);

        Courses existing = coursesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existing.setCode(updatedCourse.getCode());
        existing.setName(updatedCourse.getName());
        existing.setDescription(updatedCourse.getDescription());
        existing.setCapacity(updatedCourse.getCapacity());
        existing.setActive(updatedCourse.getActive());

        // ✅ update teacher if present
        if (updatedCourse.getTeacher() != null) {

            Long teacherId = updatedCourse.getTeacher().getId();

            Users teacher = usersRepository.findById(teacherId)
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));

            if (teacher.getRole() != Role.TEACHER) {
                throw new RuntimeException("User is not a TEACHER");
            }

            existing.setTeacher(teacher);
        }

        return coursesRepository.save(existing);
    }
}