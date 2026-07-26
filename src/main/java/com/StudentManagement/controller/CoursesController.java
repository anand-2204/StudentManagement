package com.StudentManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.StudentManagement.entity.Courses;
import com.StudentManagement.service.CoursesService;

@RestController
@RequestMapping("/api/courses")
public class CoursesController {

    @Autowired
    private CoursesService coursesService;

    //  GET /api/courses
    @GetMapping
    public List<Courses> getAllCourses() {
        return coursesService.getAllCourses();
    }

    //  POST /api/courses
    @PostMapping
    public Courses createCourse(@RequestBody Courses course) {
        return coursesService.createCourse(course);
    }

    //  PUT /api/courses/{id}
    @PutMapping("/{id}")
    public Courses updateCourse(@PathVariable Long id, @RequestBody Courses course) {
        return coursesService.updateCourse(id, course);
    }
}