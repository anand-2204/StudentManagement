package com.StudentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.StudentManagement.entity.Enrollments;
import com.StudentManagement.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    
    @PostMapping
    public Enrollments enrollStudent(@RequestBody Enrollments enrollment) {
        return enrollmentService.enrollStudent(enrollment);
    }
}