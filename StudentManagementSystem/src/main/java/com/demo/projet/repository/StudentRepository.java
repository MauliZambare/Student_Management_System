package com.demo.projet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.projet.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	

}
