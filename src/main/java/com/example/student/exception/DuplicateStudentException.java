package com.example.student.exception;

public class DuplicateStudentException extends RuntimeException {

    public DuplicateStudentException(String studentId) {
        super("Student already exists with studentId: " + studentId);
    }
}
