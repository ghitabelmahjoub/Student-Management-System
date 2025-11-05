package com.example.demo.mapper;

import com.example.demo.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    
    // You can add mapping methods here if needed
    // For example: convert between different data formats
    
    public Student mapToEntity(String studentId, String name, String email, String phone, String className) {
        Student student = new Student();
        student.setStudentId(studentId);
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setClassName(className);
        return student;
    }
}