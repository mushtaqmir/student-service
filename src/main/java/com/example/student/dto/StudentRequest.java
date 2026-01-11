package com.example.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequest {

    @NotBlank
    private String studentId;

    @NotBlank
    private String studentName;

    @NotBlank
    private String grade;

    @NotBlank
    private String mobileNumber;

    @NotBlank
    private String schoolName;

    // getters & setters
}
