package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTests {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void getStudentsCounts() {
        //given
        when(studentRepository.getStudents()).thenReturn(Map.of(1,"Bob", 2, "Alice"));

        //when
        int result = studentService.getStudentsCounts();

        //then
        assertEquals(2, result, "getStudentsCounts() should return 2 students");
    }
}
