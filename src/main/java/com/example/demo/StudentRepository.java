package com.example.demo;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public interface StudentRepository {

    Map<Integer, String> getStudents();
}
