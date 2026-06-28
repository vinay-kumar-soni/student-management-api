package com.vinay.student_management_api.controller;

import com.vinay.student_management_api.dto.StudentRequestDto;
import com.vinay.student_management_api.dto.StudentResponseDto;
import com.vinay.student_management_api.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create Student
    @PostMapping
    public StudentResponseDto addStudent(@Valid @RequestBody StudentRequestDto dto) {
        return studentService.addStudent(dto);
    }

    // Get All Students
    @GetMapping
    public List<StudentResponseDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Update Student
    @PutMapping("/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long id,
                                            @Valid @RequestBody StudentRequestDto dto) {
        return studentService.updateStudent(id, dto);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}