package com.vinay.student_management_api.mapper;

import com.vinay.student_management_api.dto.StudentRequestDto;
import com.vinay.student_management_api.dto.StudentResponseDto;
import com.vinay.student_management_api.entity.Student;

public class StudentMapper {

    // Request DTO -> Entity
    public static Student toEntity(StudentRequestDto dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());

        return student;
    }

    // Entity -> Response DTO
    public static StudentResponseDto toResponseDto(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());

        return dto;
    }
}