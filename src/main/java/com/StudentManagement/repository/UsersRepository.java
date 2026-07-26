package com.StudentManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentManagement.entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer>{

	Users findByEmail(String email);

	Optional<Users> findById(Long teacherId);
	
}
