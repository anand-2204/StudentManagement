package com.StudentManagement.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "grades")
public class Grades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @OneToOne
    @JoinColumn(name = "enrollment_id")
    private Enrollments enrollment;


    @Column(name = "internal_marks", precision = 5, scale = 2)
    private BigDecimal internalMarks;

    @Column(name = "midterm_marks", precision = 5, scale = 2)
    private BigDecimal midtermMarks;

    @Column(name = "final_marks", precision = 5, scale = 2)
    private BigDecimal finalMarks;

    @Column(name = "total_marks", precision = 5, scale = 2)
    private BigDecimal totalMarks;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Enrollments getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(Enrollments enrollment) {
		this.enrollment = enrollment;
	}

	public BigDecimal getInternalMarks() {
		return internalMarks;
	}

	public void setInternalMarks(BigDecimal internalMarks) {
		this.internalMarks = internalMarks;
	}

	public BigDecimal getMidtermMarks() {
		return midtermMarks;
	}

	public void setMidtermMarks(BigDecimal midtermMarks) {
		this.midtermMarks = midtermMarks;
	}

	public BigDecimal getFinalMarks() {
		return finalMarks;
	}

	public void setFinalMarks(BigDecimal finalMarks) {
		this.finalMarks = finalMarks;
	}

	public BigDecimal getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(BigDecimal totalMarks) {
		this.totalMarks = totalMarks;
	}

	public String getGradeLetter() {
		return gradeLetter;
	}

	public void setGradeLetter(String gradeLetter) {
		this.gradeLetter = gradeLetter;
	}

	public BigDecimal getGpa() {
		return gpa;
	}

	public void setGpa(BigDecimal gpa) {
		this.gpa = gpa;
	}

	@Column(name = "grade_letter")
    private String gradeLetter;

    @Column(name = "gpa", precision = 3, scale = 2)
    private BigDecimal gpa;
}