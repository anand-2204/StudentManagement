package com.StudentManagement.service;

import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.entity.Grades;
import com.StudentManagement.repository.GradesRepository;

@Service
public class GradeService {

    @Autowired
    private GradesRepository gradeRepository;

    // Assign grade to an enrollment
    public Grades assignGrade(Grades grade) {
        BigDecimal total = grade.getInternalMarks()
            .add(grade.getMidtermMarks())
            .add(grade.getFinalMarks());
        grade.setTotalMarks(total);

        // Simple grading logic
        if (total.compareTo(BigDecimal.valueOf(90)) >= 0) {
            grade.setGradeLetter("A");
            grade.setGpa(BigDecimal.valueOf(4.0));
        } else if (total.compareTo(BigDecimal.valueOf(80)) >= 0) {
            grade.setGradeLetter("B");
            grade.setGpa(BigDecimal.valueOf(3.0));
        } else if (total.compareTo(BigDecimal.valueOf(70)) >= 0) {
            grade.setGradeLetter("C");
            grade.setGpa(BigDecimal.valueOf(2.0));
        } else if (total.compareTo(BigDecimal.valueOf(60)) >= 0) {
            grade.setGradeLetter("D");
            grade.setGpa(BigDecimal.valueOf(1.0));
        } else {
            grade.setGradeLetter("F");
            grade.setGpa(BigDecimal.valueOf(0.0));
        }

        return gradeRepository.save(grade);
    }

    // Fetch grade by ID
    public Grades getGradeById(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade not found with ID: " + id));
    }

    // Optional: update grade
    public Grades updateGrade(Long id, Grades updatedGrade) {
        Grades existing = getGradeById(id);

        existing.setInternalMarks(updatedGrade.getInternalMarks());
        existing.setMidtermMarks(updatedGrade.getMidtermMarks());
        existing.setFinalMarks(updatedGrade.getFinalMarks());

        // Recalculate totals and GPA
        return assignGrade(existing);
    }

    // Optional: delete grade
    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }
}
