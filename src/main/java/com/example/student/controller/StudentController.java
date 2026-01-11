package com.example.student.controller;

import com.example.student.dto.StudentRequest;
import com.example.student.dto.StudentResponse;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Add a new student")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Get student by studentId")
    @GetMapping("/{studentId}")
    public StudentResponse getByStudentId(@PathVariable("studentId") String studentId) {
        return service.getByStudentId(studentId);
    }

    @Operation(summary = "Get all students")
    @GetMapping
    public List<StudentResponse> getAll() {
        return service.getAll();
    }
}
