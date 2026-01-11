package com.example.student.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponse {

    private String studentId;
    private String studentName;
    private String grade;
    private String mobileNumber;
    private String schoolName;

    // getters & setters
}
