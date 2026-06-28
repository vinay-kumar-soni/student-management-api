package com.vinay.student_management_api.repository;

import com.vinay.student_management_api.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}