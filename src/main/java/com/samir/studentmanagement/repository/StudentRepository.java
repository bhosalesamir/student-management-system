package com.samir.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samir.studentmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
