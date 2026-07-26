package com.StudentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.StudentManagement.entity.Grades;
import com.StudentManagement.service.GradeService;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    // Assign grade
    @PostMapping
    public Grades assignGrade(@RequestBody Grades grade) {
        return gradeService.assignGrade(grade);
    }

    // Get grade by ID
    @GetMapping("/{id}")
    public Grades getGrade(@PathVariable Long id) {
        return gradeService.getGradeById(id);
    }

    // Update grade
    @PutMapping("/{id}")
    public Grades updateGrade(@PathVariable Long id, @RequestBody Grades grade) {
        return gradeService.updateGrade(id, grade);
    }

    // Delete grade
    @DeleteMapping("/{id}")
    public void deleteGrade(@PathVariable Long id) {
        gradeService.deleteGrade(id);
    }
}
