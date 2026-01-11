package com.example.student.service;

import com.example.student.dto.StudentRequest;
import com.example.student.dto.StudentResponse;
import com.example.student.entity.Student;
import com.example.student.exception.DuplicateStudentException;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentResponse create(StudentRequest request) {

        repository.findByStudentId(request.getStudentId())
            .ifPresent(s -> {
                throw new DuplicateStudentException(request.getStudentId());
            });

        Student student = new Student();
        Student studentEntity = null;
        student.setStudentId(request.getStudentId());
        student.setStudentName(request.getStudentName());
        student.setGrade(request.getGrade());
        student.setMobileNumber(request.getMobileNumber());
        student.setSchoolName(request.getSchoolName());

        return map(repository.save(student));
    }

    public StudentResponse getByStudentId(String studentId) {
        Student student = repository.findByStudentId(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
        return map(student);
    }

    public List<StudentResponse> getAll() {
        return repository.findAll().stream().map(this::map).toList();
    }

    private StudentResponse map(Student student) {
        StudentResponse response = new StudentResponse();
        response.setStudentId(student.getStudentId());
        response.setStudentName(student.getStudentName());
        response.setGrade(student.getGrade());
        response.setMobileNumber(student.getMobileNumber());
        response.setSchoolName(student.getSchoolName());
        return response;
    }
}
