package com.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsad.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}