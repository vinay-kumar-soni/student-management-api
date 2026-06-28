package com.vinay.student_management_api.service;

import com.vinay.student_management_api.dto.StudentRequestDto;
import com.vinay.student_management_api.dto.StudentResponseDto;
import com.vinay.student_management_api.entity.Student;
import com.vinay.student_management_api.exception.StudentNotFoundException;
import com.vinay.student_management_api.mapper.StudentMapper;
import com.vinay.student_management_api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create Student
    public StudentResponseDto addStudent(StudentRequestDto dto) {

        Student student = StudentMapper.toEntity(dto);

        Student savedStudent = studentRepository.save(student);

        return StudentMapper.toResponseDto(savedStudent);
    }

    // Get All Students
    public List<StudentResponseDto> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toResponseDto)
                .toList();
    }

    // Get Student By ID
    public StudentResponseDto getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        return StudentMapper.toResponseDto(student);
    }

    // Update Student
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.toResponseDto(updatedStudent);
    }

    // Delete Student
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        studentRepository.delete(student);
    }
}