package com.project.career.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.career.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}