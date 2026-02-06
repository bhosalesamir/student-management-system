package com.samir.studentmanagement.service;

import java.util.List;
import com.samir.studentmanagement.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    Student getStudentById(Long id);

    List<Student> getAllStudents();

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);
}
