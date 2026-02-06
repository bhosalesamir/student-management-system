package com.samir.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samir.studentmanagement.entity.Student;
import com.samir.studentmanagement.response.ApiResponse;
import com.samir.studentmanagement.service.StudentService;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public ApiResponse<Student> saveStudent(@Valid @RequestBody Student student) {
        return new ApiResponse<>("Student saved successfully", service.saveStudent(student));
    }


    @GetMapping("/{id}")
    public ApiResponse<Student> getStudent(@PathVariable Long id) {
        return new ApiResponse<>("Student fetched successfully", service.getStudentById(id));
    }

    @GetMapping
    public ApiResponse<List<Student>> getAllStudents() {
        return new ApiResponse<>("All students fetched", service.getAllStudents());
    }

    @PutMapping("/{id}")
    public ApiResponse<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        return new ApiResponse<>("Student updated successfully",
                service.updateStudent(id, student));
    }


    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return new ApiResponse<>("Student deleted successfully", "Deleted");
    }
}
