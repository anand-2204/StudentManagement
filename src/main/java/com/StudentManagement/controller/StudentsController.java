package com.StudentManagement.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.StudentManagement.entity.Enrollments;
import com.StudentManagement.entity.Grades;
import com.StudentManagement.entity.Students;
import com.StudentManagement.service.StudentsSevice;

@RestController
@RequestMapping("/api/students")
public class StudentsController {

    @Autowired
    private StudentsSevice studentsService;

    //  GET all students (pagination + search)
    @GetMapping
    public Page<Students> getAll(
            @RequestParam(required = false) String search,
            Pageable pageable) {
        return studentsService.getAllStudents(search, pageable);
    }

    //  GET by ID
    @GetMapping("/{id}")
    public Students getById(@PathVariable Long id) {
        return studentsService.getStudentById(id);
    }

    //  CREATE
    @PostMapping
    public Students create(@RequestBody Students student) {
        return studentsService.createStudent(student);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Students update(@PathVariable Long id, @RequestBody Students student) {
        return studentsService.updateStudent(id, student);
    }

    // DELETE (soft delete)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentsService.deleteStudent(id);
    }

    //  Get student courses
    @GetMapping("/{id}/courses")
    public Optional<Enrollments> getCourses(@PathVariable Long id) {
        return studentsService.getStudentCourses(id);
    }

    //  Get student grades
    @GetMapping("/{id}/grades")
    public List<Grades> getGrades(@PathVariable Long id) {
        return studentsService.getStudentGrades(id);
    }
}

