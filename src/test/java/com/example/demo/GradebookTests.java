package com.example.demo;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class GradebookTests {

    private final Gradebook gradebook = new Gradebook();

    @BeforeAll
    static void setup() {
        Gradebook.loadStudentRoster();
        System.out.println("--- @BeforeAll: Setup complete ---");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("--- @BeforeEach: complete ---");
        gradebook.resetGrades();
    }

    @Test
    @DisplayName("Test 1: Adding a single grade")
    void shouldBeAbleToAddGrade() {
        gradebook.addGrade("Alice", 90);
        assertEquals(1, gradebook.getNumberOfStudentsWithGrades(),
                "Gradebook should have 1 student");
        assertEquals(90, gradebook.getGrade("Alice"),
                "Alice's grade should be 90");
    }

    @Test
    @DisplayName("Test 2: Get enrolled students")
    void shouldReturnTrueIfStudentIsEnrolled() {
        assertEquals(0, gradebook.getNumberOfStudentsWithGrades(),
                "New gradebook should be empty");
    }

    @Test
    @DisplayName("Test 3: Checking the static roster")
    void shouldBeAbleToIdentifyEnrolledStudents() {
        assertTrue(gradebook.isStudentEnrolled("Alice"),
                "Alice should be enrolled");
        assertFalse(gradebook.isStudentEnrolled("Time"),
                "Time should not be enrolled");
    }

    @Test
    @DisplayName("Test 4: Adding multiple grades")
    void testAddingMultipleGrades() {
        gradebook.addGrade("Alice", 90);
        gradebook.addGrade("Bob", 80);

        assertEquals(2, gradebook.getNumberOfStudentsWithGrades(),
                "Gradebook should have 2 students");
    }

    @Test
    @DisplayName("Test 5: Fails to add non-enrolled student")
    void testAddingNonEnrolledStudent() {
        assertThrows(IllegalArgumentException.class, () -> {
            gradebook.addGrade("Eve", 50);
        });
    }

    @Nested
    class AverageGradeTests {

        private static Stream<Arguments> testCases() {
            return Stream.of(
                    Arguments.of("Alice", 90),
                    Arguments.of("Bob", 100)
            );
        }

        @ParameterizedTest
        @MethodSource("testCases")
        void shouldCalculateAverageGrade(String name, int grade) {
            gradebook.addGrade(name, grade);
            assertEquals(grade, gradebook.getAverageGrade());
        }

        @Test
        void shouldCalculateAverageGradeWithTwoPerson() {
            gradebook.addGrade("Alice", 90);
            gradebook.addGrade("Bob", 100);
            assertEquals(95, gradebook.getAverageGrade());
        }
    }

    @AfterAll
    static void teardownDatabase() {
        Gradebook.removeStudentRoster();
    }
}