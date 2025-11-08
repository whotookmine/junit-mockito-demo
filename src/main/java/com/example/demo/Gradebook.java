package com.example.demo;

import java.util.HashMap;
import java.util.Map;

public class Gradebook {

    private static Map<String, Integer> studentRoster;
    private Map<String, Integer> grades;


    public static void loadStudentRoster() {
        studentRoster = new HashMap<>();
        studentRoster.put("Alice", 1001);
        studentRoster.put("Bob", 1002);
        studentRoster.put("Charlie", 1003);
    }

    public static void removeStudentRoster() {
        studentRoster = null;
    }

    public void resetGrades() {
        grades = new HashMap<>();
    }


    public Gradebook() {
        this.grades = new HashMap<>();
    }

    public boolean isStudentEnrolled(String studentName) {
        if (studentRoster == null) {
            throw new IllegalStateException("Database not connected");
        }
        return studentRoster.containsKey(studentName);
    }

    public void addGrade(String studentName, int grade) {
        if (!isStudentEnrolled(studentName)) {
            throw new IllegalArgumentException("Student is not enrolled in the course");
        }
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        grades.put(studentName, grade);
    }

    public int getGrade(String studentName) {
        return grades.get(studentName);
    }

    public int getNumberOfStudentsWithGrades() {
        return grades.size();
    }

    public int getAverageGrade() {
        int sum = 0;
        for (Integer grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }
}