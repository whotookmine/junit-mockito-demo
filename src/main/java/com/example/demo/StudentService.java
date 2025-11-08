package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public int getStudentsCounts() {
        Map<Integer, String> students = studentRepository.getStudents();
        return students.size();
    }
}
