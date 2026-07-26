package com.StudentManagement.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.StudentManagement.entity.Students;

public interface StudentsRepository extends JpaRepository<Students, Long> {

    @Query("SELECT s FROM Students s WHERE " +
           "LOWER(COALESCE(s.rollNumber, '')) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(COALESCE(s.phone, '')) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Students> searchStudents(@Param("search") String search, Pageable pageable);

	Optional<Students> findById(Students student);

}