package com.example.student_app_basic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student_app_basic.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}